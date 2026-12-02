package dk.simonpip.aoc.y2026;

import java.util.Arrays;
import java.util.Map;

public class Day02 {
    private static final Map<String, Integer> CONVERSION_MAP_FIRST = Map.of(
            "r", 0,
            "o", 1,
            "y", 2,
            "g", 3,
            "b", 4,
            "v", 5
    );
    private static final Map<String, Integer> CONVERSION_MAP_SECOND = Map.of(
            "a", 0,
            "f", 1,
            "e", 2,
            "d", 3,
            "c", 4,
            "b", 5
    );
    private static final Map<String, String> REPLACEMENT_MAP = Map.of(
            "r", "a",
            "o", "f",
            "y", "e",
            "g", "d",
            "b", "c",
            "v", "b"
    );

    private Day02() {}

    public static int solveFirst(String instructionString) {
        int[] instructions = convertFirst(instructionString);

        return calculateDistance(instructions);
    }

    public static int solveSecond(String instructionString) {
        int[] instructions = convertSecond(instructionString);

        return calculateDistance(instructions);
    }

    private static int[] convertFirst(String instructions) {
        return Arrays.stream(instructions.split(""))
                .mapToInt(CONVERSION_MAP_FIRST::get)
                .toArray();
    }
    private static int[] convertSecond(String instructions) {
        instructions = instructions
                .replaceAll("v", REPLACEMENT_MAP.get("v"))
                .replaceAll("b", REPLACEMENT_MAP.get("b"))
                .replaceAll("g", REPLACEMENT_MAP.get("g"))
                .replaceAll("y", REPLACEMENT_MAP.get("y"))
                .replaceAll("o", REPLACEMENT_MAP.get("o"))
                .replaceAll("r", REPLACEMENT_MAP.get("r"));

        return Arrays.stream(instructions.split(""))
                .sorted()
                .mapToInt(CONVERSION_MAP_SECOND::get)
                .toArray();
    }

    private static int calculateDistance(int[] instructions) {
        int previousStep = 0;
        int distance = 0;
        for (int nextStep : instructions) {
            if (nextStep <= previousStep) distance += 6 - (previousStep - nextStep);
            else distance += nextStep - previousStep;

            previousStep = nextStep;
        }

        return distance;
    }
}
