package ic.doc.strategy;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.fail;

import org.hamcrest.Matcher;

public class StrategyTester {

  private final Sequence sequence;

  public StrategyTester(Sequence sequence) {
    this.sequence = sequence;
  }

  public void checkNegativeIndices() {
    try {
      sequence.term(-1);
      fail("should have thrown exception");
    } catch (IllegalArgumentException e) {
      assertThat(e.getMessage(), containsString("Not defined for indices < 0"));
    }
  }

  public void matchSequence(Matcher<? super Sequence> matcher) {
    assertThat(sequence, matcher);
  }
}
