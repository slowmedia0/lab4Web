package enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MetricKey {
    COUNT_POINTS("count_points"),
    HIT_COUNTS("hit_counts"),
    MISS_COUNTS("miss_counts"),
    LAST_CLEAR_TIMESTAMP("last_clear_timestamp");

    private final String key;
}