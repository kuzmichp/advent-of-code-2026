package aoc.day05;

import java.math.BigInteger;

/** Replaces all occurrences of {@code from} digits with {@code to} digits ([A->B]). */
public final class ReplaceOperation implements ButtonOperation {
  private final String from;
  private final String to;

  public ReplaceOperation(String from, String to) {
    this.from = from;
    this.to = to;
  }

  @Override
  public BigInteger apply(BigInteger currentValue) {
    String replaced = currentValue.toString().replace(from, to);
    return new BigInteger(replaced);
  }
}
