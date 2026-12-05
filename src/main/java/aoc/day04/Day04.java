package aoc.day04;

import aoc.common.Day;
import aoc.common.InputReader;
import aoc.common.Runner;
import java.util.ArrayDeque;
import java.util.Queue;

/** Solution for Advent of Code 2026, Day 04: Perilous Pier. */
public final class Day04 implements Day {
  private static final char[] COLORS = {'r', 'o', 'y', 'g', 'b', 'v'};
  private static final char UNKNOWN = '?';

  @Override
  public String part1(String input) {
    long totalInstructions = 0L;
    for (String barcode : InputReader.nonEmptyLines(input)) {
      totalInstructions += findMinimumInstructions(barcode.trim());
    }
    return String.valueOf(totalInstructions);
  }

  private static int findMinimumInstructions(String barcode) {
    Queue<String> queue = new ArrayDeque<>();
    queue.add(barcode);

    int minInstructions = barcode.length();
    while (!queue.isEmpty()) {
      String current = queue.poll();
      int unknownIndex = current.indexOf(UNKNOWN);

      if (unknownIndex == -1) {
        int candidate = shortestRepeatingPrefixLength(current);
        if (candidate < minInstructions) {
          minInstructions = candidate;
        }
        continue;
      }

      char[] chars = current.toCharArray();
      for (char color : COLORS) {
        chars[unknownIndex] = color;
        queue.add(new String(chars));
      }
    }

    return minInstructions;
  }

  private static int shortestRepeatingPrefixLength(String barcode) {
    for (int windowSize = 1; windowSize <= barcode.length(); windowSize++) {
      if (isRepeatedPrefix(barcode, windowSize)) {
        return windowSize;
      }
    }
    return barcode.length();
  }

  private static boolean isRepeatedPrefix(String barcode, int prefixLength) {
    for (int i = prefixLength; i < barcode.length(); i++) {
      if (barcode.charAt(i) != barcode.charAt(i % prefixLength)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public String part2(String input) {
    // TODO: Implement Day 04 Part 2.
    return "";
  }

  public static void main(String[] args) {
    Runner.run(4, new Day04(), args);
  }
}
