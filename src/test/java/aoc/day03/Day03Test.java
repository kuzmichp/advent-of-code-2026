package aoc.day03;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class Day03Test {
  private final Day03 day = new Day03();

  @Test
  public void part1SingleSquareExamples() {
    assertEquals(
        "1",
        day.part1(
            """
            #...#
            .....
            .....
            .....
            #...#
            """));

    assertEquals(
        "1",
        day.part1(
            """
            .#..#
            .....
            .....
            .#..#
            .....
            """));

    assertEquals(
        "1",
        day.part1(
            """
            .....
            .....
            .##..
            .##..
            .....
            """));

    assertEquals(
        "1",
        day.part1(
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """));
  }

  @Test
  public void part1TwoSquareExamples() {
    assertEquals(
        "2",
        day.part1(
            """
            #..#
            .##.
            .##.
            #..#
            """));

    assertEquals(
        "2",
        day.part1(
            """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """));

    assertEquals(
        "2",
        day.part1(
            """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """));

    assertEquals(
        "2",
        day.part1(
            """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """));
  }

  @Test
  public void part1MultiSquareExamples() {
    assertEquals(
        "5",
        day.part1(
            """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """));

    assertEquals(
        "30",
        day.part1(
            """
            #####
            #####
            #####
            #####
            #####
            """));
  }

  @Test
  public void part2SingleSquareExamples() {
    assertEquals(
        "1",
        day.part2(
            """
            #...#
            .....
            .....
            .....
            #...#
            """));

    assertEquals(
        "1",
        day.part2(
            """
            .#...
            ....#
            .....
            #....
            ...#.
            """));

    assertEquals(
        "1",
        day.part2(
            """
            ..#..
            .....
            #...#
            .....
            ..#..
            """));

    assertEquals(
        "1",
        day.part2(
            """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """));
  }

  @Test
  public void part2MultiSquareExamples() {
    assertEquals(
        "6",
        day.part2(
            """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """));

    assertEquals(
        "6",
        day.part2(
            """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
            """));

    assertEquals(
        "5",
        day.part2(
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """));

    assertEquals(
        "196",
        day.part2(
            """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """));
  }
}
