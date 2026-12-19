const canvas = document.getElementById("canvas");
const context = canvas.getContext("2d");

const form = document.getElementById("search");
const inputY = document.getElementById("Y");
const selectR = document.getElementById("selectR");
const buttons = document.querySelectorAll(".x-btn");

const error = document.getElementById("error");
const pageInput = document.getElementById("page-input");
const check = document.getElementById("check");

const xc = 200;
const yc = 200;
const R = 70;
const rowsPerPage = 8;

let x = null;
let points = [];
let pagePoints = [];
let currentPage = 1;
let totalPages = 1;
let order = 1;
let requestId = 0;

function drawGraph(){
    context.clearRect(0, 0, canvas.width, canvas.height);

    context.fillStyle = "rgba(0, 0, 255, 0.45)";

    context.beginPath();
    context.moveTo(xc, yc);
    context.arc(xc, yc, R, -Math.PI / 2, 0);
    context.lineTo(xc, yc);
    context.fill();

    context.fillRect(xc, yc, R / 2, R);

    context.beginPath();
    context.moveTo(xc - R, yc);
    context.lineTo(xc, yc);
    context.lineTo(xc, yc + R / 2);
    context.fill();

    context.fillStyle = "black";

    context.beginPath();
    context.moveTo(0, yc);
    context.lineTo(400, yc);

    context.moveTo(xc, 400);
    context.lineTo(xc, 0);

    context.moveTo(390, 195);
    context.lineTo(400, 200);
    context.lineTo(390, 205);

    context.moveTo(195, 10);
    context.lineTo(200, 0);
    context.lineTo(205, 10);

    context.fillText("x", 390, 190);
    context.fillText("y", 210, 10);

    for (const i of [-1, -0.5, 0.5, 1]){
        const label = (i < 0 ? "-" : "") +
            (Math.abs(i) === 1 ? "R" : "R/2");

        context.moveTo(xc + i * R, yc - 3);
        context.lineTo(xc + i * R, yc + 3);

        context.moveTo(xc - 3, yc - i * R);
        context.lineTo(xc + 3, yc - i * R);

        context.fillText(label, xc + i * R - 6, yc - 6);
        context.fillText(label, xc + 6, yc - i * R + 4);
    }

    context.stroke();

    for (const point of points){
        const scale = R / point.r;

        context.beginPath();

        context.arc(
            xc + point.x * scale,
            yc - point.y * scale,
            3,
            0,
            2 * Math.PI
        );

        context.fillStyle = point.hit ? "green" : "red";
        context.fill();
    }
}

function selectX(value){
    x = value;

    buttons.forEach(button => {
        button.classList.toggle("active", Number(button.value) === x);
    });
}

buttons.forEach(button => {
    button.onclick = () => selectX(Number(button.value));
});

canvas.onclick = function(event){
    if (check.disabled){
        return;
    }

    if (x === null){
        error.textContent = "Сначала выберите X";
        return;
    }

    const r = Number(selectR.value);

    if (!r){
        error.textContent = "Сначала выберите R";
        return;
    }

    const rect = canvas.getBoundingClientRect();

    const clickY = (event.clientY - rect.top) * canvas.height / rect.height;

    inputY.value = ((yc - clickY) * r / R).toFixed(2);

    form.requestSubmit();
};

form.onsubmit = async function(event){
    event.preventDefault();

    if (check.disabled){
        return;
    }

    const value = inputY.value.trim().replace(",", ".");
    const y = Number(value);
    const r = Number(selectR.value);

    if (!Number.isInteger(x) || x < -5 || x > 3){
        error.textContent = "Выберите X от -5 до 3";
        return;
    }

    if (!/^[+-]?(?:\d+\.?\d*|\.\d+)$/.test(value) || y <= -3 || y >= 3){
        error.textContent = "Введите Y строго между -3 и 3";
        return;
    }

    if (![1, 2, 3, 4, 5].includes(r)){
        error.textContent = "Выберите R";
        return;
    }

    check.disabled = true;
    error.textContent = "";

    try {
        const response = await fetch(form.action, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({x, y, r})
        });

        if (!response.ok){
            const problem = await response.json().catch(() => ({}));

            error.textContent = problem.detail || "Не удалось проверить точку";
            return;
        }

        const point = await response.json();

        points.push(point);

        drawGraph();

        await loadPage(Math.ceil(points.length / rowsPerPage));

    } catch {
        error.textContent = "Не удалось получить ответ сервера";
    } finally {
        check.disabled = false;
    }
};

async function getPoints(page, size){
    const url = form.action + "?pageNumber=" + page + "&pageSize=" + size;

    const response = await fetch(url, {
        cache: "no-store"
    });

    if (!response.ok){
        throw new Error();
    }

    return response.json();
}

function updateUI(){
    const table = document.querySelector("#tableOfResults tbody");

    table.replaceChildren();

    pagePoints.sort((a, b) =>
        order * (Date.parse(a.createdAt) - Date.parse(b.createdAt) || a.id - b.id)
    );

    for (const point of pagePoints){
        const row = table.insertRow();
        const time = new Date(point.createdAt).toLocaleString("ru-RU");

        for (const value of [
            point.x,
            point.y,
            point.r,
            point.hit ? "Попадание" : "Промах",
            time
        ]){
            row.insertCell().textContent = value;
        }
    }

    document.getElementById("page-info").textContent =
        "Страница " + currentPage + " из " + totalPages;

    document.getElementById("prev").disabled = currentPage === 1;
    document.getElementById("next").disabled = currentPage === totalPages;

    pageInput.max = totalPages;
    pageInput.value = currentPage;
}

async function loadPage(page){
    const id = ++requestId;

    error.textContent = "";

    try {
        const data = await getPoints(page, rowsPerPage);

        if (id !== requestId){
            return;
        }

        totalPages = Math.max(1, data.totalPages);

        if (page > totalPages){
            return loadPage(totalPages);
        }

        currentPage = page;
        pagePoints = data.content;

        updateUI();

    } catch {
        if (id === requestId){
            error.textContent = "Не удалось загрузить страницу";
        }
    }
}

function validatePageNumber(page){
    return Number.isInteger(page) && page >= 1 && page <= totalPages;
}

function goToInputPage(){
    const page = Number(pageInput.value);

    if (!validatePageNumber(page)){
        error.textContent = "Введите номер страницы от 1 до " + totalPages;
        return;
    }

    loadPage(page);
}

document.getElementById("prev").onclick = () => {
    loadPage(currentPage - 1);
};

document.getElementById("next").onclick = () => {
    loadPage(currentPage + 1);
};

document.getElementById("go-to-page").onclick = goToInputPage;

pageInput.onkeydown = event => {
    if (event.key === "Enter"){
        goToInputPage();
    }
};

document.getElementById("asc").onclick = () => {
    order = 1;
    updateUI();
};

document.getElementById("desc").onclick = () => {
    order = -1;
    updateUI();
};

async function drawSavedPoints(page){
    points = [];

    let data;

    do {
        data = await getPoints(page, 100);

        points.push(...data.content);

        page++;

    } while (page <= data.totalPages);

    drawGraph();
}

async function initializeTable(){
    check.disabled = true;

    try {
        await Promise.all([
            loadPage(1),
            drawSavedPoints(1)
        ]);

    } catch {
        error.textContent = "Не удалось загрузить точки для графика";
    } finally {
        check.disabled = false;
    }
}

drawGraph();

window.addEventListener("pageshow", initializeTable);