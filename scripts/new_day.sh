#!/usr/bin/env bash
set -euo pipefail

if [[ $# -ne 1 ]]; then
  echo "Usage: $0 <day-number (1-25)>" >&2
  exit 1
fi

RAW_DAY="$1"
if [[ ! "$RAW_DAY" =~ ^[0-9]+$ ]]; then
  echo "Error: day number must be an integer between 1 and 25 (got '$RAW_DAY')." >&2
  exit 1
fi

DAY_NUM=$((10#$RAW_DAY))
if (( DAY_NUM < 1 || DAY_NUM > 25 )); then
  echo "Error: day number must be between 1 and 25 (got '$RAW_DAY')." >&2
  exit 1
fi

DAY_PADDED=$(printf "%02d" "$DAY_NUM")
PKG="day${DAY_PADDED}"
CLASS="Day${DAY_PADDED}"

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="$(cd "${SCRIPT_DIR}/.." && pwd)"

MAIN_DIR="${REPO_ROOT}/src/main/java/aoc/${PKG}"
TEST_DIR="${REPO_ROOT}/src/test/java/aoc/${PKG}"
INPUT_DIR="${REPO_ROOT}/inputs/${PKG}"

if [[ -e "$MAIN_DIR" || -e "$TEST_DIR" ]]; then
  echo "Error: scaffolding for ${CLASS} already exists." >&2
  exit 1
fi

mkdir -p "$MAIN_DIR" "$TEST_DIR" "$INPUT_DIR"

cat > "${MAIN_DIR}/${CLASS}.java" <<EOF
package aoc.${PKG};

import aoc.common.Day;
import aoc.common.InputReader;
import aoc.common.Runner;

/** Solution for Advent of Code 2026, Day ${DAY_PADDED}. */
public final class ${CLASS} implements Day {
  @Override
  public String part1(String input) {
    // TODO: Implement Day ${DAY_PADDED} Part 1.
    return String.valueOf(InputReader.nonEmptyLines(input).size());
  }

  @Override
  public String part2(String input) {
    // TODO: Implement Day ${DAY_PADDED} Part 2.
    return "";
  }

  public static void main(String[] args) {
    Runner.run(${DAY_NUM}, new ${CLASS}(), args);
  }
}
EOF

cat > "${MAIN_DIR}/BUILD.bazel" <<EOF
load("@rules_java//java:defs.bzl", "java_binary", "java_library")

java_library(
    name = "${PKG}_lib",
    srcs = ["${CLASS}.java"],
    visibility = ["//visibility:public"],
    deps = [
        "//src/main/java/aoc/common",
    ],
)

java_binary(
    name = "${PKG}",
    main_class = "aoc.${PKG}.${CLASS}",
    runtime_deps = [":${PKG}_lib"],
)
EOF

cat > "${TEST_DIR}/${CLASS}Test.java" <<EOF
package aoc.${PKG};

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ${CLASS}Test {
  private static final String SAMPLE_INPUT =
      """
      sample line 1
      sample line 2
      """;

  private final ${CLASS} day = new ${CLASS}();

  @Test
  public void part1Sample() {
    assertEquals("2", day.part1(SAMPLE_INPUT));
  }

  @Test
  public void part2Sample() {
    assertEquals("", day.part2(SAMPLE_INPUT));
  }
}
EOF

cat > "${TEST_DIR}/BUILD.bazel" <<EOF
load("@rules_java//java:defs.bzl", "java_test")

java_test(
    name = "${PKG}_test",
    size = "small",
    srcs = ["${CLASS}Test.java"],
    test_class = "aoc.${PKG}.${CLASS}Test",
    deps = [
        "//src/main/java/aoc/${PKG}:${PKG}_lib",
        "@maven//:junit_junit",
    ],
)
EOF

touch "${INPUT_DIR}/.gitkeep"

echo "Created scaffolding for Day ${DAY_PADDED}:"
echo "  ${MAIN_DIR}/${CLASS}.java"
echo "  ${MAIN_DIR}/BUILD.bazel"
echo "  ${TEST_DIR}/${CLASS}Test.java"
echo "  ${TEST_DIR}/BUILD.bazel"
echo "  ${INPUT_DIR}/.gitkeep"
echo ""
echo "Next steps:"
echo "  1. Save your puzzle input to inputs/${PKG}/input.txt (gitignored)."
echo "  2. Run tests:    bazel test //src/test/java/aoc/${PKG}:${PKG}_test"
echo "  3. Run solution: bazel run //src/main/java/aoc/${PKG}"
