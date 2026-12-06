package aoc.day06;

import aoc.common.Day;
import aoc.common.InputReader;
import aoc.common.Runner;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/** Solution for Advent of Code 2026, Day 06: Obscured Airfield. */
public final class Day06 implements Day {
  private static final int MAX_BORDER_DEGREE = 3;

  @Override
  public String part1(String input) {
    Map<String, Set<String>> adjacency = parseAdjacencyList(input);
    if (adjacency.isEmpty()) {
      return "";
    }
    return findCenterLight(adjacency);
  }

  private static Map<String, Set<String>> parseAdjacencyList(String input) {
    Map<String, Set<String>> adjacency = new HashMap<>();
    for (String rawLine : InputReader.nonEmptyLines(input)) {
      String line = rawLine.trim();
      String[] parts = line.split("-", 2);
      String light = parts[0].trim();
      adjacency.computeIfAbsent(light, k -> new HashSet<>());
      if (parts.length < 2 || parts[1].isBlank()) {
        continue;
      }
      for (String neighborToken : parts[1].split(",")) {
        String neighbor = neighborToken.trim();
        if (neighbor.isEmpty()) {
          continue;
        }
        adjacency.get(light).add(neighbor);
        adjacency.computeIfAbsent(neighbor, k -> new HashSet<>()).add(light);
      }
    }
    return adjacency;
  }

  private static String findCenterLight(Map<String, Set<String>> adjacency) {
    TreeMap<Integer, Set<String>> verticesByDegree = new TreeMap<>();
    for (Map.Entry<String, Set<String>> entry : adjacency.entrySet()) {
      verticesByDegree
          .computeIfAbsent(entry.getValue().size(), d -> new HashSet<>())
          .add(entry.getKey());
    }

    while (adjacency.size() > 1) {
      Set<String> outerLayer = new HashSet<>();
      for (Set<String> bucket : verticesByDegree.headMap(MAX_BORDER_DEGREE, true).values()) {
        outerLayer.addAll(bucket);
      }
      if (outerLayer.isEmpty()) {
        throw new IllegalStateException("No border vertices left to peel");
      }

      verticesByDegree.headMap(MAX_BORDER_DEGREE, true).clear();

      for (String vertex : outerLayer) {
        Set<String> neighbors = adjacency.remove(vertex);
        for (String neighbor : neighbors) {
          if (outerLayer.contains(neighbor)) {
            continue;
          }
          Set<String> neighborEdges = adjacency.get(neighbor);
          int oldDegree = neighborEdges.size();
          neighborEdges.remove(vertex);
          int newDegree = neighborEdges.size();
          moveVertexDegree(verticesByDegree, neighbor, oldDegree, newDegree);
        }
      }
    }

    return adjacency.keySet().iterator().next();
  }

  private static void moveVertexDegree(
      TreeMap<Integer, Set<String>> verticesByDegree,
      String vertex,
      int oldDegree,
      int newDegree) {
    Set<String> oldBucket = verticesByDegree.get(oldDegree);
    if (oldBucket != null) {
      oldBucket.remove(vertex);
      if (oldBucket.isEmpty()) {
        verticesByDegree.remove(oldDegree);
      }
    }
    verticesByDegree.computeIfAbsent(newDegree, d -> new HashSet<>()).add(vertex);
  }

  @Override
  public String part2(String input) {
    // TODO: Implement Day 06 Part 2.
    return "";
  }

  public static void main(String[] args) {
    Runner.run(6, new Day06(), args);
  }
}
