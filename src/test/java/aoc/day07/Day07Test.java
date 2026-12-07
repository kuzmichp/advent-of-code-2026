package aoc.day07;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day07Test {
  private static final String SAMPLE_INPUT =
      """
      A is at 10606,13707
      B is +17,-161 from A
      C is -91,+60 from D
      E is at 10379,13888
      G is +0,-0 from H
      SHOVEL is between F and C
      F is at 9960,13817
      D is between E and B
      """;

  private final Day07 day = new Day07();

  @Test
  public void part1Sample() {
    assertEquals("10185,13797", day.part1(SAMPLE_INPUT));
  }

  @Test
  public void part2ResolvesX() {
    String input = SAMPLE_INPUT + "X is +5,-7 from SHOVEL\n";
    assertEquals("10190,13790", day.part2(input));
  }
}
