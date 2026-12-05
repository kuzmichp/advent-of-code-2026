package aoc.day05;

import aoc.common.Day;
import aoc.common.Runner;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/** Solution for Advent of Code 2026, Day 05: Rhythmic Factory. */
public final class Day05 implements Day {
  private static final int MAX_PRESSES = 3;
  private static final BigInteger MAX_DISPLAY_VALUE = BigInteger.valueOf(9999);

  private record Step(BigInteger value, ButtonOperation operation, int presses) {}

  @Override
  public String part1(String input) {
    List<ButtonOperation> operations = ButtonParser.parse(input);
    Set<BigInteger> reachable = findReachableValues(operations, MAX_PRESSES);
    return sumValues(reachable).toString();
  }

  private static Set<BigInteger> findReachableValues(
      List<ButtonOperation> operations, int maxPresses) {
    Set<BigInteger> reachable = new HashSet<>();
    reachable.add(BigInteger.ZERO);

    Queue<Step> queue = new ArrayDeque<>();
    for (ButtonOperation operation : operations) {
      queue.add(new Step(BigInteger.ZERO, operation, 1));
    }

    while (!queue.isEmpty()) {
      Step step = queue.poll();
      BigInteger nextValue = step.operation().apply(step.value());
      reachable.add(nextValue);

      if (step.presses() < maxPresses) {
        int nextPresses = step.presses() + 1;
        for (ButtonOperation operation : operations) {
          queue.add(new Step(nextValue, operation, nextPresses));
        }
      }
    }

    return reachable;
  }

  @Override
  public String part2(String input) {
    List<ButtonOperation> operations = ButtonParser.parse(input);
    Set<BigInteger> reachable = findReachableUpToLimit(operations, MAX_DISPLAY_VALUE);
    return sumValues(reachable).toString();
  }

  private static Set<BigInteger> findReachableUpToLimit(
      List<ButtonOperation> operations, BigInteger maxValue) {
    Set<BigInteger> reachable = new HashSet<>();
    reachable.add(BigInteger.ZERO);

    Queue<Step> queue = new ArrayDeque<>();
    for (ButtonOperation operation : operations) {
      queue.add(new Step(BigInteger.ZERO, operation, 1));
    }

    while (!queue.isEmpty()) {
      Step step = queue.poll();
      BigInteger nextValue = step.operation().apply(step.value());
      if (nextValue.compareTo(maxValue) > 0) {
        continue;
      }
      if (reachable.add(nextValue)) {
        for (ButtonOperation operation : operations) {
          queue.add(new Step(nextValue, operation, step.presses() + 1));
        }
      }
    }

    return reachable;
  }

  private static BigInteger sumValues(Set<BigInteger> values) {
    BigInteger sum = BigInteger.ZERO;
    for (BigInteger value : values) {
      sum = sum.add(value);
    }
    return sum;
  }

  public static void main(String[] args) {
    Runner.run(5, new Day05(), args);
  }
}
