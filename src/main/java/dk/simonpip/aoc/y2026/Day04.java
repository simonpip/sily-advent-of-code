package dk.simonpip.aoc.y2026;

import java.util.List;

public class Day04 {
    private Day04() {}

    public static int solveFirst(List<String> barcodes) {
        return barcodes.stream().mapToInt(Day04::solveSingle).sum();
    }

    public static int solveSecond(List<String> barcodes) {
        String totalString = String.join("", barcodes);

        return solveSingle(totalString);
    }

    private static int solveSingle(String string) {
        for (int length = 1; length < string.length(); length++) {
            String instructions = string.substring(0, length);
            boolean match = true;
            for (int startIndex = length; startIndex < string.length(); startIndex += length) {
                for (int index = 0; index < length; index++) {
                    if (startIndex + index >= string.length()) break;

                    char lhs = instructions.charAt(index);
                    char rhs = string.charAt(startIndex + index);

                    if (lhs == '?') {
                        if (rhs != '?') {
                            instructions = instructions.substring(0, index) + rhs + instructions.substring(index + 1, length);
                        }
                    } else if (lhs != rhs && rhs != '?') {
                        match = false;
                        break;
                    }
                }
                if (!match) break;
            }
            if (match) return length;
        }
        return string.length();
    }
}
