package dk.simonpip.aoc.y2026;

import dk.simonpip.aoc.util.FileUtil;
import junit.framework.TestCase;

import java.io.IOException;
import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day01Test extends TestCase {
    public void testFirst_Example() throws IOException {
        List<Long> candidates = FileUtil.readLines("y2026/day01_example.txt", Long::valueOf);

        long actual = Day01.solveFirst(candidates, 3);

        assertThat(actual, equalTo(186276L));
    }
    public void testFirst() throws IOException {
        List<Long> candidates = FileUtil.readLines("y2026/day01.txt", Long::valueOf);

        long actual = Day01.solveFirst(candidates, 3);

        assertThat(actual, equalTo(57062816L));
    }

    public void testSecond_Example() throws IOException {
        List<Long> candidates = FileUtil.readLines("y2026/day01_example.txt", Long::valueOf);

        long actual = Day01.solveSecond(candidates, 3);

        assertThat(actual, equalTo(193050L));
    }
    public void testSecond() throws IOException {
        List<Long> candidates = FileUtil.readLines("y2026/day01.txt", Long::valueOf);

        long actual = Day01.solveSecond(candidates, 3);

        assertThat(actual, equalTo(163021374L));
    }
}
