package dk.simonpip.aoc.util;

import java.util.Map;

public class MapUtil {
    private MapUtil() {}

    public static <K> void increment(Map<K, Long> map, K key) {
        map.put(key, map.computeIfAbsent(key, k -> 0L) + 1);
    }
}
