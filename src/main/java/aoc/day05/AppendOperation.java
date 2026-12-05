package aoc.day05;

import java.math.BigInteger;

/** Appends digits to the displayed value (replacing 0 if the screen currently shows 0). */
public final class AppendOperation implements ButtonOperation {
  private final String digits;
  private final BigInteger numericValue;

  public AppendOperation(String digits) {
    this.digits = digits;
    this.numericValue = new BigInteger(digits);
  }

  @Override
  public BigInteger apply(BigInteger currentValue) {
    if (currentValue.equals(BigInteger.ZERO)) {
      return numericValue;
    }
    return new BigInteger(currentValue.toString() + digits);
  }
}
