package aoc.day01;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day01Test {
  private static final String SAMPLE_INPUT =
      """
      sample line 1
      sample line 2
      """;

  private final Day01 day = new Day01();

  @Test
  public void part1Sample() {
    assertEquals("2", day.part1(SAMPLE_INPUT));
  }

  @Test
  public void part2Sample() {
    assertEquals("", day.part2(SAMPLE_INPUT));
  }
}
