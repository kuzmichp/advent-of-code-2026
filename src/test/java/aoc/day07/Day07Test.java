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
  public void part2CancelsFreeVariables() {
    String input =
        """
        X is between VHMPWK and JKFRJW
        NGSRPC is between JKFRJW and VHMPWK
        NGSRPC is at 100,200
        UNRELATED is +1,-2 from GHOST
        """;
    assertEquals("100,200", day.part2(input));
  }

  @Test
  public void part2HandlesDuplicateLeftHandSides() {
    String input =
        """
        BBD is between WP and HFHSSM
        BBD is between WP and TWNP
        HFHSSM is at 10,20
        X is +5,-7 from TWNP
        """;
    assertEquals("15,13", day.part2(input));
  }

  @Test
  public void part2SolvesCoupledCycleOfEquations() {
    // A = (0, 0), B = (4, 8), C = (8, 16), X = (6, 12)
    // Coupled system where B and X depend on each other via midpoints:
    //   B is between A and C -> 2B - A - C = 0
    //   X is between B and C -> 2X - B - C = 0
    //   C is +2,+4 from X    -> C - X = (2, 4)
    String input =
        """
        A is at 0,0
        B is between A and C
        X is between B and C
        C is +2,+4 from X
        """;
    assertEquals("6,12", day.part2(input));
  }
}
