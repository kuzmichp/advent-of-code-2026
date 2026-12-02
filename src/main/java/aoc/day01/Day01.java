package aoc.day01;

import aoc.common.Day;
import aoc.common.InputReader;
import aoc.common.Runner;

/** Starter solution for Advent of Code 2026, Day 01. */
public final class Day01 implements Day {
  @Override
  public String part1(String input) {
    // TODO: Implement Day 01 Part 1.
    return String.valueOf(InputReader.nonEmptyLines(input).size());
  }

  @Override
  public String part2(String input) {
    // TODO: Implement Day 01 Part 2.
    return "";
  }

  public static void main(String[] args) {
    Runner.run(1, new Day01(), args);
  }
}
