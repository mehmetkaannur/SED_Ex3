package ic.doc.strategy;

public class TriangleNumbersCalculator implements TermCalculator {

  public int term(int i) {
    return (i + 1) * (i + 2) / 2;
  }
}
