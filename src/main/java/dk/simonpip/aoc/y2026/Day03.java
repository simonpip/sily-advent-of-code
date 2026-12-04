package dk.simonpip.aoc.y2026;

import dk.simonpip.aoc.util.Grid;

public class Day03 {
    private Day03() {}

    public static int solveFirst(Grid<Boolean> grid) {
        int squares = 0;
        for (int y1 = 0; y1 < grid.getHeight() - 1; y1++) {
            for (int x1 = 0; x1 < grid.getWidth() - 1; x1++) {
                if (!grid.get(x1, y1)) continue;

                for (int x2 = x1 + 1; x2 < grid.getWidth(); x2++) {
                    int y2 = y1 + (x2 - x1);
                    if (y2 >= grid.getHeight()) continue;

                    if (grid.get(x2, y1) && grid.get(x1, y2) && grid.get(x2, y2)) {
                        squares++;
                    }
                }
            }
        }

        return squares;
    }

    public static int solveSecond(Grid<Boolean> grid) {
        int squares = 0;
        for (int y1 = 0; y1 < grid.getHeight() - 1; y1++) {
            for (int x1 = 0; x1 < grid.getWidth() - 1; x1++) {
                if (!grid.get(x1, y1)) continue;

                for (int y2 = y1; y2 < grid.getHeight(); y2++) {
                    for (int x2 = x1 + 1; x2 < grid.getWidth(); x2++) {
                        if (!grid.get(x2, y2)) continue;

                        int x3 = x1 + y1 - y2;
                        int y3 = y1 + x2 - x1;
                        int x4 = x3 + x2 - x1;
                        int y4 = y3 + y2 - y1;
                        if (x3 < 0 || y4 >= grid.getHeight()) continue;

                        if (grid.get(x3, y3) && grid.get(x4, y4)) {
                            squares++;
                        }
                    }
                }
            }
        }

        return squares;
    }
}
