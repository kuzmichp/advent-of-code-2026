package aoc.day05;

import static org.junit.Assert.assertEquals;

import java.math.BigInteger;
import org.junit.Test;

public class Day05Test {
  private static final String SAMPLE_INPUT = "[9] [*9] [/2] [1->9] [oct] [bksp]";

  private final Day05 day = new Day05();

  @Test
  public void individualOperationsMatchSpec() {
    AppendOperation append3 = new AppendOperation("3");
    assertEquals(BigInteger.valueOf(3), append3.apply(BigInteger.ZERO));
    assertEquals(BigInteger.valueOf(33), append3.apply(BigInteger.valueOf(3)));

    MultiplyOperation mul11 = new MultiplyOperation(BigInteger.valueOf(11));
    assertEquals(BigInteger.ZERO, mul11.apply(BigInteger.ZERO));
    assertEquals(BigInteger.valueOf(1353), mul11.apply(BigInteger.valueOf(123)));

    DivideOperation div7 = new DivideOperation(BigInteger.valueOf(7));
    assertEquals(BigInteger.valueOf(16), div7.apply(BigInteger.valueOf(118)));
    assertEquals(BigInteger.valueOf(2), div7.apply(BigInteger.valueOf(16)));

    ReplaceOperation replace1to8 = new ReplaceOperation("1", "8");
    assertEquals(BigInteger.valueOf(808), replace1to8.apply(BigInteger.valueOf(101)));

    ReplaceOperation replace0to8 = new ReplaceOperation("0", "8");
    assertEquals(BigInteger.valueOf(8), replace0to8.apply(BigInteger.ZERO));

    OctalOperation oct = new OctalOperation();
    assertEquals(BigInteger.valueOf(173), oct.apply(BigInteger.valueOf(123)));
    assertEquals(BigInteger.valueOf(255), oct.apply(BigInteger.valueOf(173)));

    BackspaceOperation bksp = new BackspaceOperation();
    assertEquals(BigInteger.valueOf(2), bksp.apply(BigInteger.valueOf(26)));
    assertEquals(BigInteger.ZERO, bksp.apply(BigInteger.valueOf(2)));
    assertEquals(BigInteger.ZERO, bksp.apply(BigInteger.ZERO));
  }

  @Test
  public void part1Sample() {
    assertEquals("4268", day.part1(SAMPLE_INPUT));
  }

  @Test
  public void part1SupportsMultilineButtonInput() {
    String multiline =
        """
        [9]
        [*9]
        [/2]
        [1->9]
        [oct]
        [bksp]
        """;
    assertEquals("4268", day.part1(multiline));
  }

  @Test
  public void part2Sample() {
    assertEquals("35332647", day.part2(SAMPLE_INPUT));
  }
}
