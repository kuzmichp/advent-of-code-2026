package aoc.day02;

import aoc.common.Day;
import aoc.common.Runner;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Solution for Advent of Code 2026, Day 02. */
public final class Day02 implements Day {

  private static final String WAYPOINTS = "roygbv";
  private static final int[][] WAYPOINT_MOVES = {
      {6, 1, 2, 3, 4, 5},
      {5, 6, 1, 2, 3, 4},
      {4, 5, 6, 1, 2, 3},
      {3, 4, 5, 6, 1, 2},
      {2, 3, 4, 5, 6, 1},
      {1, 2, 3, 4, 5, 6}
  };

  private static int moves(char from, char to) {
    return WAYPOINT_MOVES[WAYPOINTS.indexOf(from)][WAYPOINTS.indexOf(to)];
  }

  @Override
  public String part1(String input) {
    String program = input.trim();
    char current = 'r';
    long sum = 0L;
    for (int i = 0; i < program.length(); i++) {
      char next = program.charAt(i);
      sum += moves(current, next);
      current = next;
    }
    return String.valueOf(sum);
  }

  @Override
  public String part2(String input) {
    String program = input.trim();
    Map<Character, Long> frequencyMap = new HashMap<>();
    for (int i = 0; i < program.length(); i++) {
      frequencyMap.merge(program.charAt(i), 1L, Long::sum);
    }

    List<Map.Entry<Character, Long>> ordered =
        frequencyMap.entrySet().stream()
            .sorted(Comparator.comparingInt((Map.Entry<Character, Long> e) -> moves('r', e.getKey())).reversed())
            .toList();

    char current = 'r';
    long sum = 0L;
    for (Map.Entry<Character, Long> entry : ordered) {
      char next = entry.getKey();
      long count = entry.getValue();
      sum += moves(current, next) + (count - 1L) * moves(next, next);
      current = next;
    }

    return String.valueOf(sum);
  }

  public static void main(String[] args) {
    Runner.run(2, new Day02(), args);
  }
}
