const urls = document.querySelector(".stats").dataset;
const dialog = document.querySelector("dialog");
const error = document.getElementById("error");
const clearButton = document.getElementById("clear");

async function loadMetrics(){
    error.textContent = "";

    try {
        const response = await fetch(urls.metrics, {
            cache: "no-store"
        });

        if (!response.ok){
            throw new Error();
        }

        const metrics = await response.json();

        for (const metric of metrics){
            const cell = document.getElementById(metric.metricKey);

            if (!cell || cell.tagName !== "TD"){
                continue;
            }

            if (metric.metricKey === "last_clear_timestamp"){
                cell.textContent = metric.metricVal
                    ? new Date(metric.metricVal).toLocaleString("ru-RU")
                    : "—";
            } else {
                cell.textContent = metric.metricVal;
            }
        }

    } catch {
        error.textContent = "Не удалось загрузить статистику";
    }
}

clearButton.onclick = () => dialog.showModal();

document.getElementById("cancel").onclick = () => dialog.close();

document.getElementById("confirm").onclick = async function(){
    dialog.close();
    clearButton.disabled = true;

    try {
        const response = await fetch(urls.points, {
            method: "DELETE"
        });

        if (!response.ok){
            throw new Error();
        }

        await loadMetrics();

    } catch {
        error.textContent = "Не удалось очистить таблицу";
    } finally {
        clearButton.disabled = false;
    }
};

window.addEventListener("pageshow", loadMetrics);