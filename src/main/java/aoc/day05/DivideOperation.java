package aoc.day05;

import java.math.BigInteger;

/** Divides the displayed value by a constant divisor, rounded down ([/A]). */
public final class DivideOperation implements ButtonOperation {
  private final BigInteger divisor;

  public DivideOperation(BigInteger divisor) {
    this.divisor = divisor;
  }

  @Override
  public BigInteger apply(BigInteger currentValue) {
    return currentValue.divide(divisor);
  }
}
