package dk.simonpip.aoc.y2026;

import dk.simonpip.aoc.util.FileUtil;
import junit.framework.TestCase;

import java.io.IOException;
import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day04Test extends TestCase {
    public void testFirst_Example() throws IOException {
        List<String> barcodes = FileUtil.readLines("y2026/day04_example1.txt");

        int actual = Day04.solveFirst(barcodes);

        assertThat(actual, equalTo(16));
    }
    public void testFirst() throws IOException {
        List<String> barcodes = FileUtil.readLines("y2026/day04.txt");

        int actual = Day04.solveFirst(barcodes);

        assertThat(actual, equalTo(7979));
    }

    public void testSecond_Example() throws IOException {
        List<String> barcodes = FileUtil.readLines("y2026/day04_example2.txt");

        int actual = Day04.solveSecond(barcodes);

        assertThat(actual, equalTo(16));
    }
    public void testSecond() throws IOException {
        List<String> barcodes = FileUtil.readLines("y2026/day04.txt");

        int actual = Day04.solveSecond(barcodes);

        assertThat(actual, equalTo(1724));
    }
}
