package aoc.common;

import static org.junit.Assert.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.Test;

public class InputReaderTest {
  @Test
  public void linesPreservesWhitespaceAndIgnoresTrailingNewline() {
    assertEquals(List.of("  a", "b  "), InputReader.lines("  a\nb  \n"));
    assertEquals(List.of(), InputReader.lines(""));
  }

  @Test
  public void nonEmptyLinesFiltersBlanks() {
    assertEquals(List.of("one", "two"), InputReader.nonEmptyLines("\none\n   \ntwo\n"));
  }

  @Test
  public void blocksSplitsOnBlankLines() {
    String input = "a\nb\n\nc\nd\n";
    assertEquals(List.of("a\nb", "c\nd"), InputReader.blocks(input));
    assertEquals(List.of(), InputReader.blocks("   \n\n  "));
  }

  @Test
  public void intsAndLongsParseNumbers() {
    assertEquals(List.of(1, -2, 42), InputReader.ints("1\n -2 \n\n42\n"));
    assertEquals(List.of(3_000_000_000L, -5L), InputReader.longs("3000000000\n-5\n"));
  }

  @Test
  public void readFileReadsUtf8Content() throws Exception {
    Path tempFile = Files.createTempFile("aoc-input-reader-test", ".txt");
    try {
      Files.writeString(tempFile, "hello\nworld\n");
      assertEquals("hello\nworld\n", InputReader.readFile(tempFile));
    } finally {
      Files.deleteIfExists(tempFile);
    }
  }
}
