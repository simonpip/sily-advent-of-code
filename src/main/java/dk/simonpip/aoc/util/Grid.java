package dk.simonpip.aoc.util;

import java.util.List;
import java.util.function.Function;

public class Grid<T> {
    private final int width;
    private final int height;
    private final Object[][] grid;

    public Grid(List<String> strings, Function<Character, T> convert) {
        width = strings.size();
        height = strings.get(0).length();
        grid = new Object[width][height];

        for (int x = 0; x < strings.size(); x++) {
            String string = strings.get(x);

            for (int y = 0; y < string.length(); y++) {
                char letter = string.charAt(y);

                set(x, y, convert.apply(letter));
            }
        }
    }

    public Grid(Grid<T> original) {
        this.width = original.width;
        this.height = original.height;
        this.grid = new Object[width][height];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                set(x, y, original.get(x, y));
            }
        }
    }

    public Grid(int width, int height, T defaultValue) {
        this.width = width;
        this.height = height;
        this.grid = new Object[width][height];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                set(x, y, defaultValue);
            }
        }
    }

    public static Grid<Boolean> booleanGrid(List<String> lines, Character trueChar) {
        return new Grid<>(lines, c -> c == trueChar);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public T get(int x, int y) {
        return (T) grid[x][y];
    }

    public void set(int x, int y, T value) {
        grid[x][y] = value;
    }

    protected String stringValue(Function<T, String> stringFunction) {
        StringBuilder stringBuilder = new StringBuilder(height * width);
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                stringBuilder.append(stringFunction.apply(get(x, y)));
            }
            stringBuilder.append('\n');
        }
        return stringBuilder.toString();
    }
}
