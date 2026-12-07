package aoc.day07;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Solves a 2D linear location system (shared coefficient matrix for x and y coordinates) for a
 * target variable using sparse Gauss-Jordan elimination (RREF) with exact rational arithmetic.
 */
public final class LinearSystemSolver {
  public record Equation(Map<String, Long> terms, long rhsX, long rhsY) {}

  public record Solution(long x, long y) {}

  private static final class SparseRow {
    final Map<Integer, Rational> coeffs = new HashMap<>();
    Rational rhsX;
    Rational rhsY;

    SparseRow(Rational rhsX, Rational rhsY) {
      this.rhsX = rhsX;
      this.rhsY = rhsY;
    }
  }

  private LinearSystemSolver() {}

  public static Solution solveForTarget(List<Equation> allEquations, String target) {
    List<Equation> componentEquations = extractComponent(allEquations, target);
    if (componentEquations.isEmpty()) {
      throw new IllegalArgumentException("No equations reference target location: " + target);
    }

    Map<String, Integer> varToCol = new HashMap<>();
    for (Equation eq : componentEquations) {
      for (String var : eq.terms().keySet()) {
        varToCol.computeIfAbsent(var, k -> varToCol.size());
      }
    }
    int numVars = varToCol.size();
    int targetCol = varToCol.get(target);

    List<SparseRow> rows = new ArrayList<>(componentEquations.size());
    List<Set<Integer>> colToRows = new ArrayList<>(numVars);
    for (int c = 0; c < numVars; c++) {
      colToRows.add(new HashSet<>());
    }

    for (Equation eq : componentEquations) {
      SparseRow row = new SparseRow(Rational.of(eq.rhsX()), Rational.of(eq.rhsY()));
      int rowIdx = rows.size();
      for (Map.Entry<String, Long> entry : eq.terms().entrySet()) {
        if (entry.getValue() == 0L) {
          continue;
        }
        int col = varToCol.get(entry.getKey());
        row.coeffs.put(col, Rational.of(entry.getValue()));
        colToRows.get(col).add(rowIdx);
      }
      rows.add(row);
    }

    boolean[] usedRow = new boolean[rows.size()];
    int[] pivotRowForCol = new int[numVars];
    for (int c = 0; c < numVars; c++) {
      pivotRowForCol[c] = -1;
    }

    while (true) {
      int pivotRowIdx = selectSparsestUnusedRow(rows, usedRow);
      if (pivotRowIdx == -1) {
        break;
      }

      SparseRow pivotRow = rows.get(pivotRowIdx);
      int pivotCol = selectPivotColumn(pivotRow, colToRows, targetCol);

      normalizeRow(pivotRow, pivotCol);
      usedRow[pivotRowIdx] = true;
      pivotRowForCol[pivotCol] = pivotRowIdx;

      List<Integer> affectedRows = new ArrayList<>(colToRows.get(pivotCol));
      for (int rowIdx : affectedRows) {
        if (rowIdx == pivotRowIdx) {
          continue;
        }
        eliminateColumn(rows.get(rowIdx), rowIdx, pivotRow, pivotCol, colToRows);
      }
    }

    int targetRowIdx = pivotRowForCol[targetCol];
    if (targetRowIdx == -1) {
      throw new IllegalStateException("Target location is underdetermined: " + target);
    }
    SparseRow targetRow = rows.get(targetRowIdx);
    if (targetRow.coeffs.size() != 1 || !targetRow.coeffs.containsKey(targetCol)) {
      throw new IllegalStateException("Target location depends on free variables: " + target);
    }

    return new Solution(targetRow.rhsX.toExactLong(), targetRow.rhsY.toExactLong());
  }

  private static List<Equation> extractComponent(List<Equation> equations, String target) {
    Map<String, List<Integer>> varToEqIndices = new HashMap<>();
    for (int i = 0; i < equations.size(); i++) {
      for (String var : equations.get(i).terms().keySet()) {
        varToEqIndices.computeIfAbsent(var, k -> new ArrayList<>()).add(i);
      }
    }

    if (!varToEqIndices.containsKey(target)) {
      return List.of();
    }

    Set<String> visitedVars = new HashSet<>();
    Set<Integer> visitedEqs = new HashSet<>();
    Queue<String> queue = new ArrayDeque<>();
    visitedVars.add(target);
    queue.add(target);

    while (!queue.isEmpty()) {
      String var = queue.poll();
      for (int eqIdx : varToEqIndices.getOrDefault(var, List.of())) {
        if (!visitedEqs.add(eqIdx)) {
          continue;
        }
        for (String neighborVar : equations.get(eqIdx).terms().keySet()) {
          if (visitedVars.add(neighborVar)) {
            queue.add(neighborVar);
          }
        }
      }
    }

    List<Equation> result = new ArrayList<>(visitedEqs.size());
    for (int eqIdx : visitedEqs) {
      result.add(equations.get(eqIdx));
    }
    return result;
  }

  private static int selectSparsestUnusedRow(List<SparseRow> rows, boolean[] usedRow) {
    int bestRow = -1;
    int bestSize = Integer.MAX_VALUE;
    for (int i = 0; i < rows.size(); i++) {
      if (usedRow[i]) {
        continue;
      }
      int size = rows.get(i).coeffs.size();
      if (size == 0) {
        usedRow[i] = true;
        continue;
      }
      if (size < bestSize) {
        bestSize = size;
        bestRow = i;
        if (bestSize == 1) {
          break;
        }
      }
    }
    return bestRow;
  }

  private static int selectPivotColumn(
      SparseRow pivotRow, List<Set<Integer>> colToRows, int targetCol) {
    int bestCol = -1;
    int bestDegree = Integer.MAX_VALUE;
    for (int col : pivotRow.coeffs.keySet()) {
      int degree = colToRows.get(col).size();
      // Prefer eliminating non-target columns first when tied, though RREF is order-independent.
      if (bestCol == -1
          || degree < bestDegree
          || (degree == bestDegree && bestCol == targetCol && col != targetCol)) {
        bestDegree = degree;
        bestCol = col;
      }
    }
    return bestCol;
  }

  private static void normalizeRow(SparseRow row, int pivotCol) {
    Rational pivotVal = row.coeffs.get(pivotCol);
    if (pivotVal.isOne()) {
      return;
    }
    for (Map.Entry<Integer, Rational> entry : row.coeffs.entrySet()) {
      entry.setValue(entry.getValue().divide(pivotVal));
    }
    row.rhsX = row.rhsX.divide(pivotVal);
    row.rhsY = row.rhsY.divide(pivotVal);
  }

  private static void eliminateColumn(
      SparseRow row,
      int rowIdx,
      SparseRow pivotRow,
      int pivotCol,
      List<Set<Integer>> colToRows) {
    Rational factor = row.coeffs.get(pivotCol);
    if (factor == null || factor.isZero()) {
      return;
    }

    for (Map.Entry<Integer, Rational> pivotEntry : pivotRow.coeffs.entrySet()) {
      int col = pivotEntry.getKey();
      Rational current = row.coeffs.getOrDefault(col, Rational.ZERO);
      Rational updated = current.subtract(factor.multiply(pivotEntry.getValue()));
      if (updated.isZero()) {
        row.coeffs.remove(col);
        colToRows.get(col).remove(rowIdx);
      } else {
        row.coeffs.put(col, updated);
        colToRows.get(col).add(rowIdx);
      }
    }

    row.rhsX = row.rhsX.subtract(factor.multiply(pivotRow.rhsX));
    row.rhsY = row.rhsY.subtract(factor.multiply(pivotRow.rhsY));
  }
}
