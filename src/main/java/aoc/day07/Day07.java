package aoc.day07;

import aoc.common.Day;
import aoc.common.InputReader;
import aoc.common.Runner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Solution for Advent of Code 2026, Day 07: Lava Flows. */
public final class Day07 implements Day {
  private static final String PART1_TARGET = "SHOVEL";
  private static final String PART2_TARGET = "X";

  private static final Pattern AT_PATTERN =
      Pattern.compile("^([A-Z]+) is at ([+-]?\\d+),([+-]?\\d+)$");
  private static final Pattern OFFSET_PATTERN =
      Pattern.compile("^([A-Z]+) is ([+-]?\\d+),([+-]?\\d+) from ([A-Z]+)$");
  private static final Pattern BETWEEN_PATTERN =
      Pattern.compile("^([A-Z]+) is between ([A-Z]+) and ([A-Z]+)$");

  private record Location(long x, long y) {}

  private sealed interface Instruction
      permits AtInstruction, OffsetInstruction, BetweenInstruction {}

  private record AtInstruction(long x, long y) implements Instruction {}

  private record OffsetInstruction(String base, long dx, long dy) implements Instruction {}

  private record BetweenInstruction(String first, String second) implements Instruction {}

  @Override
  public String part1(String input) {
    Map<String, Instruction> instructions = parseInstructions(input);
    Map<String, Location> resolved = new HashMap<>();
    Location shovel = resolve(PART1_TARGET, instructions, resolved);
    return shovel.x() + "," + shovel.y();
  }

  @Override
  public String part2(String input) {
    List<LinearSystemSolver.Equation> equations = parseEquations(input);
    LinearSystemSolver.Solution xLocation = LinearSystemSolver.solveForTarget(equations, PART2_TARGET);
    return xLocation.x() + "," + xLocation.y();
  }

  private static Map<String, Instruction> parseInstructions(String input) {
    Map<String, Instruction> instructions = new HashMap<>();
    for (String rawLine : InputReader.nonEmptyLines(input)) {
      String line = rawLine.trim();

      Matcher at = AT_PATTERN.matcher(line);
      if (at.matches()) {
        instructions.put(
            at.group(1),
            new AtInstruction(Long.parseLong(at.group(2)), Long.parseLong(at.group(3))));
        continue;
      }

      Matcher offset = OFFSET_PATTERN.matcher(line);
      if (offset.matches()) {
        instructions.put(
            offset.group(1),
            new OffsetInstruction(
                offset.group(4),
                Long.parseLong(offset.group(2)),
                Long.parseLong(offset.group(3))));
        continue;
      }

      Matcher between = BETWEEN_PATTERN.matcher(line);
      if (between.matches()) {
        instructions.put(
            between.group(1), new BetweenInstruction(between.group(2), between.group(3)));
        continue;
      }

      throw new IllegalArgumentException("Unrecognized instruction: " + line);
    }
    return instructions;
  }

  private static List<LinearSystemSolver.Equation> parseEquations(String input) {
    List<LinearSystemSolver.Equation> equations = new ArrayList<>();
    for (String rawLine : InputReader.nonEmptyLines(input)) {
      String line = rawLine.trim();

      Matcher at = AT_PATTERN.matcher(line);
      if (at.matches()) {
        Map<String, Long> terms = new HashMap<>();
        terms.put(at.group(1), 1L);
        equations.add(
            new LinearSystemSolver.Equation(
                terms, Long.parseLong(at.group(2)), Long.parseLong(at.group(3))));
        continue;
      }

      Matcher offset = OFFSET_PATTERN.matcher(line);
      if (offset.matches()) {
        Map<String, Long> terms = new HashMap<>();
        addTerm(terms, offset.group(1), 1L);
        addTerm(terms, offset.group(4), -1L);
        equations.add(
            new LinearSystemSolver.Equation(
                terms, Long.parseLong(offset.group(2)), Long.parseLong(offset.group(3))));
        continue;
      }

      Matcher between = BETWEEN_PATTERN.matcher(line);
      if (between.matches()) {
        Map<String, Long> terms = new HashMap<>();
        addTerm(terms, between.group(1), 2L);
        addTerm(terms, between.group(2), -1L);
        addTerm(terms, between.group(3), -1L);
        equations.add(new LinearSystemSolver.Equation(terms, 0L, 0L));
        continue;
      }

      throw new IllegalArgumentException("Unrecognized instruction: " + line);
    }
    return equations;
  }

  private static void addTerm(Map<String, Long> terms, String variable, long delta) {
    long updated = terms.getOrDefault(variable, 0L) + delta;
    if (updated == 0L) {
      terms.remove(variable);
    } else {
      terms.put(variable, updated);
    }
  }

  private static Location resolve(
      String name, Map<String, Instruction> instructions, Map<String, Location> resolved) {
    Location cached = resolved.get(name);
    if (cached != null) {
      return cached;
    }

    Instruction instruction = instructions.get(name);
    if (instruction == null) {
      throw new IllegalArgumentException("No instruction found for location: " + name);
    }

    Location location =
        switch (instruction) {
          case AtInstruction(long x, long y) -> new Location(x, y);
          case OffsetInstruction(String base, long dx, long dy) ->
              offsetFrom(base, dx, dy, instructions, resolved);
          case BetweenInstruction(String first, String second) ->
              between(first, second, instructions, resolved);
        };

    resolved.put(name, location);
    return location;
  }

  private static Location offsetFrom(
      String baseName,
      long dx,
      long dy,
      Map<String, Instruction> instructions,
      Map<String, Location> resolved) {
    Location base = resolve(baseName, instructions, resolved);
    return new Location(base.x() + dx, base.y() + dy);
  }

  private static Location between(
      String firstName,
      String secondName,
      Map<String, Instruction> instructions,
      Map<String, Location> resolved) {
    Location first = resolve(firstName, instructions, resolved);
    Location second = resolve(secondName, instructions, resolved);
    return new Location((first.x() + second.x()) / 2, (first.y() + second.y()) / 2);
  }

  public static void main(String[] args) {
    Runner.run(7, new Day07(), args);
  }
}
