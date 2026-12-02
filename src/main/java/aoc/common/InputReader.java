package aoc.common;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

/** Utility methods for locating, reading, and parsing Advent of Code inputs. */
public final class InputReader {
  private InputReader() {}

  /**
   * Resolves a path relative to Bazel's {@code BUILD_WORKSPACE_DIRECTORY} when invoked via {@code
   * bazel run}, falling back to the current working directory otherwise.
   */
  public static Path resolveWorkspacePath(String pathString) {
    Path path = Path.of(pathString);
    if (path.isAbsolute()) {
      return path;
    }
    String workspaceDir = System.getenv("BUILD_WORKSPACE_DIRECTORY");
    if (workspaceDir != null && !workspaceDir.isBlank()) {
      return Path.of(workspaceDir).resolve(path);
    }
    return path;
  }

  /** Returns the default puzzle input path ({@code inputs/dayXX/input.txt}) for a given day. */
  public static Path dayInputPath(int dayNumber) {
    return resolveWorkspacePath(String.format("inputs/day%02d/input.txt", dayNumber));
  }

  /** Reads the full UTF-8 text content of {@code path}. */
  public static String readFile(Path path) {
    try {
      return Files.readString(path, StandardCharsets.UTF_8);
    } catch (IOException e) {
      throw new UncheckedIOException("Failed to read input file: " + path, e);
    }
  }

  /** Reads the default input file for {@code dayNumber}. */
  public static String readDayInput(int dayNumber) {
    return readFile(dayInputPath(dayNumber));
  }

  /** Splits input into lines, handling Unix and Windows line endings without trimming spaces. */
  public static List<String> lines(String input) {
    if (input.isEmpty()) {
      return List.of();
    }
    return input.lines().toList();
  }

  /** Returns all non-blank lines from {@code input}. */
  public static List<String> nonEmptyLines(String input) {
    return input.lines().filter(line -> !line.isBlank()).toList();
  }

  /** Splits input into sections separated by one or more blank lines. */
  public static List<String> blocks(String input) {
    String normalized = input.replace("\r\n", "\n").strip();
    if (normalized.isEmpty()) {
      return List.of();
    }
    return Arrays.asList(normalized.split("\n{2,}"));
  }

  /** Parses each non-blank line as an integer. */
  public static List<Integer> ints(String input) {
    return nonEmptyLines(input).stream().map(line -> Integer.parseInt(line.trim())).toList();
  }

  /** Parses each non-blank line as a long. */
  public static List<Long> longs(String input) {
    return nonEmptyLines(input).stream().map(line -> Long.parseLong(line.trim())).toList();
  }
}
