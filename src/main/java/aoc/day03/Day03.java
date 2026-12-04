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
        // Treat (i, j) as the topmost (and leftmost if tied) vertex of a square.
        // Its bounding box has top-left at (i, j - dr) and side offset d = dr + dc:
        //   dr == 0 -> grid-aligned square of size (dc + 1)
        //   dr > 0  -> rotated square inscribed in a (dr + dc + 1) bounding box, shifted by dr
        int maxDr = Math.min(j, rows - 2 - i);
        for (int dr = 0; dr <= maxDr; dr++) {
          String rightRow = grid.get(i + dr);
          int maxDc = Math.min(cols - 1 - j, rows - 1 - i - dr);
          for (int dc = 1; dc <= maxDc; dc++) {
            if (rightRow.charAt(j + dc) == TREE
                && grid.get(i + dr + dc).charAt(j + dc - dr) == TREE
                && grid.get(i + dc).charAt(j - dr) == TREE) {
              squares++;
            }
          }
        }
      }
    }

    return String.valueOf(squares);
  }

  public static void main(String[] args) {
    Runner.run(3, new Day03(), args);
  }
}
