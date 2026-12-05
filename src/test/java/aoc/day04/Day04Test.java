package aoc.day04;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day04Test {
  private static final String SAMPLE_INPUT =
      """
      rgbrgbrgbr
      ?rv
      o??v???y
      ??bg?v??
      ??b?????
      ???
      """;

  private final Day04 day = new Day04();

  @Test
  public void part1IndividualExamples() {
    assertEquals("3", day.part1("rgbrgbrgbr"));
    assertEquals("2", day.part1("?rv"));
    assertEquals("5", day.part1("o??v???y"));
    assertEquals("4", day.part1("??bg?v??"));
    assertEquals("1", day.part1("??b?????"));
    assertEquals("1", day.part1("???"));
  }

  @Test
  public void part1SampleTotal() {
    assertEquals("16", day.part1(SAMPLE_INPUT));
  }

  @Test
  public void part2Sample() {
    String input =
        """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
        """;
    assertEquals("16", day.part2(input));
  }
}
