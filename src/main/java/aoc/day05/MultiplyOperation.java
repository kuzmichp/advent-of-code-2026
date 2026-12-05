package aoc.day05;

import java.math.BigInteger;

/** Multiplies the displayed value by a constant factor ([*A]). */
public final class MultiplyOperation implements ButtonOperation {
  private final BigInteger factor;

  public MultiplyOperation(BigInteger factor) {
    this.factor = factor;
  }

  @Override
  public BigInteger apply(BigInteger currentValue) {
    return currentValue.multiply(factor);
  }
}
