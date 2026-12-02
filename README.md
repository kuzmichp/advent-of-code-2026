# Advent of Code 2026 (Java 21 + Bazel)

Solutions for [Advent of Code 2026](https://adventofcode.com/2026) written in Java 21 and built with Bazel 9 (Bzlmod).

## Prerequisites

- [Bazelisk](https://github.com/bazelbuild/bazelisk) (automatically downloads Bazel `9.3.3` via `.bazelversion`)
- No local JDK installation required — Bazel uses `remotejdk_21` as configured in `.bazelrc`.

## Project Layout

- `src/main/java/aoc/common/` — shared `Day` interface, `InputReader` utilities, and `Runner`
- `src/main/java/aoc/dayXX/` — daily solution (`DayXX.java`) and Bazel targets (`:dayXX_lib`, `:dayXX`)
- `src/test/java/aoc/dayXX/` — JUnit 4 unit tests (`DayXXTest.java`)
- `inputs/dayXX/input.txt` — personal puzzle inputs (gitignored via `inputs/**/input.txt`)
- `scripts/new_day.sh` — generator for scaffolding new days

## Common Commands

Run all tests:

```bash
bazel test //...
```

Run a specific day (reads `inputs/day01/input.txt` by default, or pass a custom file path):

```bash
bazel run //src/main/java/aoc/day01
bazel run //src/main/java/aoc/day01 -- path/to/custom-input.txt
```

Scaffold a new day (e.g. Day 2):

```bash
./scripts/new_day.sh 2
```
