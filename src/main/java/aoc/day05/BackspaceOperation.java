package aoc.day05;

import java.math.BigInteger;

/** Removes the rightmost digit of the displayed value, becoming 0 if single-digit ([bksp]). */
public final class BackspaceOperation implements ButtonOperation {
  @Override
  public BigInteger apply(BigInteger currentValue) {
    return currentValue.divide(BigInteger.TEN);
  }
}
