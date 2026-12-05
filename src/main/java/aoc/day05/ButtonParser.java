package aoc.day05;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Parses bracketed microwave button specifications into {@link ButtonOperation} instances. */
public final class ButtonParser {
  private static final Pattern BUTTON_PATTERN = Pattern.compile("\\[([^\\]]+)\\]");

  private ButtonParser() {}

  public static List<ButtonOperation> parse(String input) {
    List<ButtonOperation> operations = new ArrayList<>();
    Matcher matcher = BUTTON_PATTERN.matcher(input);
    while (matcher.find()) {
      operations.add(parseToken(matcher.group(1).trim()));
    }
    return operations;
  }

  private static ButtonOperation parseToken(String token) {
    if (token.equals("oct")) {
      return new OctalOperation();
    }
    if (token.equals("bksp")) {
      return new BackspaceOperation();
    }
    if (token.startsWith("*")) {
      return new MultiplyOperation(new BigInteger(token.substring(1)));
    }
    if (token.startsWith("/")) {
      return new DivideOperation(new BigInteger(token.substring(1)));
    }
    int arrowIndex = token.indexOf("->");
    if (arrowIndex != -1) {
      String from = token.substring(0, arrowIndex);
      String to = token.substring(arrowIndex + 2);
      return new ReplaceOperation(from, to);
    }
    return new AppendOperation(token);
  }
}
