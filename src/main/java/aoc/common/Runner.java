package aoc.common;

import java.nio.file.Files;
import java.nio.file.Path;

/** Executes a {@link Day} solution and prints timed results for Part 1 and Part 2. */
public final class Runner {
  private Runner() {}

  /**
   * Runs {@code day} against either {@code args[0]} (if provided) or {@code
   * inputs/dayXX/input.txt}.
   */
  public static void run(int dayNumber, Day day, String[] args) {
    Path inputPath =
        args.length > 0
            ? InputReader.resolveWorkspacePath(args[0])
            : InputReader.dayInputPath(dayNumber);

    if (!Files.exists(inputPath)) {
      System.err.printf("Input file not found: %s%n", inputPath);
      System.err.printf(
          "Place your puzzle input at inputs/day%02d/input.txt or pass a file path as an argument.%n",
          dayNumber);
      System.exit(1);
    }

    String input = InputReader.readFile(inputPath);
    System.out.printf("Day %02d (%s)%n", dayNumber, inputPath);

    long start1 = System.nanoTime();
    String answer1 = day.part1(input);
    double elapsed1Ms = (System.nanoTime() - start1) / 1_000_000.0;
    System.out.printf("  Part 1: %s (%.2f ms)%n", answer1, elapsed1Ms);

    long start2 = System.nanoTime();
    String answer2 = day.part2(input);
    double elapsed2Ms = (System.nanoTime() - start2) / 1_000_000.0;
    System.out.printf("  Part 2: %s (%.2f ms)%n", answer2, elapsed2Ms);
  }
}
