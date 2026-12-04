package dk.simonpip.aoc.y2026;

import dk.simonpip.aoc.util.FileUtil;
import dk.simonpip.aoc.util.Grid;
import junit.framework.TestCase;

import java.io.IOException;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day03Test extends TestCase {
    private static final char TREE = '#';

    public void testFirst_Example1() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_1_example1.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveFirst(grid);

        assertThat(actual, equalTo(5));
    }
    public void testFirst_Example2() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_1_example2.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveFirst(grid);

        assertThat(actual, equalTo(30));
    }
    public void testFirst() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveFirst(grid);

        assertThat(actual, equalTo(392));
    }

    public void testSecond_Example1() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example1.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(1));
    }
    public void testSecond_Example2() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example2.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(1));
    }
    public void testSecond_Example3() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example3.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(1));
    }
    public void testSecond_Example4() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example4.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(1));
    }
    public void testSecond_Example5() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example5.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(6));
    }
    public void testSecond_Example6() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example6.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(6));
    }
    public void testSecond_Example7() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example7.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(5));
    }
    public void testSecond_Example8() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03_2_example8.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(196));
    }
    public void testSecond() throws IOException {
        Grid<Boolean> grid = FileUtil.readFile(
                "y2026/day03.txt", lines -> Grid.booleanGrid(lines, TREE));

        int actual = Day03.solveSecond(grid);

        assertThat(actual, equalTo(1976));
    }
}
