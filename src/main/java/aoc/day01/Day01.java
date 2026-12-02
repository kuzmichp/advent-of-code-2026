package aoc.day01;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import aoc.common.Day;
import aoc.common.InputReader;
import aoc.common.Runner;

/** Solution for Advent of Code 2026, Day 01. */
public final class Day01 implements Day {
  @Override
  public String part1(String input) {
    List<Integer> numbers = InputReader.ints(input);
    Map<Integer, Integer> frequencyMap = new HashMap<>();

    for (Integer number : numbers) {
      frequencyMap.put(number, frequencyMap.getOrDefault(number, 0) + 1);
    }

    List<Integer> topThree = frequencyMap.entrySet().stream()
        .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).limit(3).map(Map.Entry::getKey)
        .collect(Collectors.toList());

    return String.valueOf(topThree.get(0) * topThree.get(1) * topThree.get(2));
  }

  @Override
  public String part2(String input) {
    List<Integer> numbers = InputReader.ints(input);
    Map<Integer, Integer> frequencyMap = new HashMap<>();

    for (Integer number : numbers) {
      frequencyMap.put(number, frequencyMap.getOrDefault(number, 0) + 1);
    }

    List<Integer> topThree = frequencyMap.entrySet().stream()
        .sorted(Map.Entry.comparingByValue()).limit(3).map(Map.Entry::getKey)
        .collect(Collectors.toList());

    return String.valueOf(topThree.get(0) * topThree.get(1) * topThree.get(2));
  }

  public static void main(String[] args) {
    Runner.run(1, new Day01(), args);
  }
}
