package aoc.day01;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day01Test {
  private static final String SAMPLE_INPUT =
      """
      57
      57
      55
      57
      76
      78
      57
      45
      43
      78
      43
      76
      43
      78
      57
      45
      57
      76
      43
      43
      76
      """;

  private final Day01 day = new Day01();

  @Test
  public void part1Sample() {
    assertEquals("186276", day.part1(SAMPLE_INPUT));
  }

  @Test
  public void part2Sample() {
    assertEquals("193050", day.part2(SAMPLE_INPUT));
  }
}
