package aoc.day06;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day06Test {
  private static final String SAMPLE_3X3 =
      """
      7-8
      6-9,8
      1-4,6
      5-7,6,2
      9-2,4
      3-1
      8-3
      """;

  private final Day06 day = new Day06();

  @Test
  public void part1Sample3x3() {
    assertEquals("6", day.part1(SAMPLE_3X3));
  }

  @Test
  public void part1Grid5x5() {
    StringBuilder input = new StringBuilder();
    int size = 5;
    for (int r = 0; r < size; r++) {
      for (int c = 0; c < size; c++) {
        int id = r * size + c + 1;
        if (c + 1 < size) {
          input.append(id).append('-').append(id + 1).append('\n');
        }
        if (r + 1 < size) {
          input.append(id).append('-').append(id + size).append('\n');
        }
      }
    }
    assertEquals("13", day.part1(input.toString()));
  }
}
