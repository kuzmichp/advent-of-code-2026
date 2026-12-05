package aoc.day05;

import java.math.BigInteger;

/** Represents a single fancy microwave button operation. */
public interface ButtonOperation {
  BigInteger apply(BigInteger currentValue);
}
