package aoc.day02;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day02Test {
  private final Day02 day = new Day02();

  @Test
  public void part1Examples() {
    assertEquals("16", day.part1("obbvb"));
    assertEquals("11", day.part1("roygbv"));
    assertEquals("30", day.part1("vbgyor"));
    assertEquals("35", day.part1("vvvvvv"));
  }

  @Test
  public void part2Examples() {
    assertEquals("32", day.part2("rybryb"));
    assertEquals("33", day.part2("vrvbvg"));
    assertEquals("55", day.part2("groovyyoyo"));
    assertEquals("103", day.part2("roygbvroygbvroygbv"));
    assertEquals("16", day.part2("vbb"));
  }
}
