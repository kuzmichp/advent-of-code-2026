package aoc.day07;

import java.math.BigInteger;

/** Exact immutable rational number in lowest terms with a positive denominator. */
public final class Rational {
  public static final Rational ZERO = new Rational(BigInteger.ZERO, BigInteger.ONE);
  public static final Rational ONE = new Rational(BigInteger.ONE, BigInteger.ONE);

  private final BigInteger numerator;
  private final BigInteger denominator;

  private Rational(BigInteger numerator, BigInteger denominator) {
    this.numerator = numerator;
    this.denominator = denominator;
  }

  public static Rational of(long value) {
    if (value == 0L) {
      return ZERO;
    }
    if (value == 1L) {
      return ONE;
    }
    return new Rational(BigInteger.valueOf(value), BigInteger.ONE);
  }

  public static Rational of(BigInteger numerator, BigInteger denominator) {
    if (denominator.signum() == 0) {
      throw new ArithmeticException("Division by zero");
    }
    if (numerator.signum() == 0) {
      return ZERO;
    }
    if (denominator.signum() < 0) {
      numerator = numerator.negate();
      denominator = denominator.negate();
    }
    BigInteger gcd = numerator.gcd(denominator);
    if (!gcd.equals(BigInteger.ONE)) {
      numerator = numerator.divide(gcd);
      denominator = denominator.divide(gcd);
    }
    return new Rational(numerator, denominator);
  }

  public boolean isZero() {
    return numerator.signum() == 0;
  }

  public boolean isOne() {
    return numerator.equals(BigInteger.ONE) && denominator.equals(BigInteger.ONE);
  }

  public Rational add(Rational other) {
    if (this.isZero()) {
      return other;
    }
    if (other.isZero()) {
      return this;
    }
    return of(
        this.numerator.multiply(other.denominator).add(other.numerator.multiply(this.denominator)),
        this.denominator.multiply(other.denominator));
  }

  public Rational subtract(Rational other) {
    if (other.isZero()) {
      return this;
    }
    if (this.isZero()) {
      return new Rational(other.numerator.negate(), other.denominator);
    }
    return of(
        this.numerator
            .multiply(other.denominator)
            .subtract(other.numerator.multiply(this.denominator)),
        this.denominator.multiply(other.denominator));
  }

  public Rational multiply(Rational other) {
    if (this.isZero() || other.isZero()) {
      return ZERO;
    }
    return of(
        this.numerator.multiply(other.numerator), this.denominator.multiply(other.denominator));
  }

  public Rational divide(Rational other) {
    if (other.isZero()) {
      throw new ArithmeticException("Division by zero");
    }
    if (this.isZero()) {
      return ZERO;
    }
    return of(
        this.numerator.multiply(other.denominator), this.denominator.multiply(other.numerator));
  }

  public long toExactLong() {
    if (!denominator.equals(BigInteger.ONE)) {
      throw new IllegalStateException("Expected integer value, got " + numerator + "/" + denominator);
    }
    return numerator.longValueExact();
  }

  @Override
  public String toString() {
    return denominator.equals(BigInteger.ONE)
        ? numerator.toString()
        : numerator + "/" + denominator;
  }
}
