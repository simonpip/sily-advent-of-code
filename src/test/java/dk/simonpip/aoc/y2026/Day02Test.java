package dk.simonpip.aoc.y2026;

import dk.simonpip.aoc.util.FileUtil;
import junit.framework.TestCase;

import java.io.IOException;
import java.util.function.Function;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class Day02Test extends TestCase {
    public void testSolveFirst_Example1() {
        int actual = Day02.solveFirst("roygbv");

        assertThat(actual, equalTo(11));
    }
    public void testSolveFirst_Example2() {
        int actual = Day02.solveFirst("vbgyor");

        assertThat(actual, equalTo(30));
    }
    public void testSolveFirst_Example3() {
        int actual = Day02.solveFirst("vvvvvv");

        assertThat(actual, equalTo(35));
    }
    public void testSolveFirst() throws IOException {
        String instructionString = FileUtil.readFile("y2026/day02.txt", Function.identity()).get(0);

        int actual = Day02.solveFirst(instructionString);

        assertThat(actual, equalTo(3701));
    }

    public void testSolveSecond_Example1() {
        int actual = Day02.solveSecond("vrvbvg");

        assertThat(actual, equalTo(33));
    }
    public void testSolveSecond_Example2() {
        int actual = Day02.solveSecond("groovyyoyo");

        assertThat(actual, equalTo(55));
    }
    public void testSolveSecond_Example3() {
        int actual = Day02.solveSecond("roygbvroygbvroygbv");

        assertThat(actual, equalTo(103));
    }
    public void testSolveSecond() throws IOException {
        String instructionString = FileUtil.readFile("y2026/day02.txt", Function.identity()).get(0);

        int actual = Day02.solveSecond(instructionString);

        assertThat(actual, equalTo(6091));
    }
}
