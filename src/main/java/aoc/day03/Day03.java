package aoc.day03;

import aoc.common.Day;
import aoc.common.InputReader;
import aoc.common.Runner;
import java.util.List;

/** Solution for Advent of Code 2026, Day 03: Foggy Forest. */
public final class Day03 implements Day {
  private static final char TREE = '#';

  @Override
  public String part1(String input) {
    List<String> grid = InputReader.nonEmptyLines(input);
    if (grid.isEmpty()) {
      return "0";
    }

    int rows = grid.size();
    int cols = grid.get(0).length();
    long squares = 0L;

    for (int i = 0; i < rows; i++) {
      String topRow = grid.get(i);
      for (int j = 0; j < cols; j++) {
        if (topRow.charAt(j) != TREE) {
          continue;
        }
        int maxSize = Math.min(rows - i, cols - j);
        for (int size = 2; size <= maxSize; size++) {
          int offset = size - 1;
          String bottomRow = grid.get(i + offset);
          if (topRow.charAt(j + offset) == TREE
              && bottomRow.charAt(j) == TREE
              && bottomRow.charAt(j + offset) == TREE) {
            squares++;
          }
        }
      }
    }

    return String.valueOf(squares);
  }

  @Override
  public String part2(String input) {
    // TODO: Implement Day 03 Part 2.
    return "";
  }

  public static void main(String[] args) {
    Runner.run(3, new Day03(), args);
  }
}
