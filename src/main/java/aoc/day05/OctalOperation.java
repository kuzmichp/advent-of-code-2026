package aoc.day05;

import java.math.BigInteger;

/** Replaces the displayed value with the digits of its octal representation ([oct]). */
public final class OctalOperation implements ButtonOperation {
  @Override
  public BigInteger apply(BigInteger currentValue) {
    return new BigInteger(currentValue.toString(8));
  }
}
