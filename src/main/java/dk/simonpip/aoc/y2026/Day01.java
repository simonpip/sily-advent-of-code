package dk.simonpip.aoc.y2026;

import dk.simonpip.aoc.util.MapUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day01 {
    public static long solveFirst(List<Long> values, int numCandidates) {
        List<Long> sortedEntries = sortListByCount(values);

        List<Long> candidates = sortedEntries.subList(sortedEntries.size() - numCandidates, sortedEntries.size());

        return multiplyAll(candidates);
    }

    public static long solveSecond(List<Long> values, int numCandidates) {
        List<Long> sortedEntries = sortListByCount(values);

        List<Long> candidates = sortedEntries.subList(0, numCandidates);

        return multiplyAll(candidates);
    }

    private static List<Long> sortListByCount(List<Long> values) {
        Map<Long, Long> countMap = new HashMap<>();
        for (Long value : values) {
            MapUtil.increment(countMap, value);
        }

        return countMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private static long multiplyAll(List<Long> candidates) {
        return candidates.stream()
                .mapToLong(l -> l)
                .reduce(1, (a, b) -> a * b);
    }
}
