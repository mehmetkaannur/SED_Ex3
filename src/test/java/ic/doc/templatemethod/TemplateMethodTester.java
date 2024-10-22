package ic.doc.templatemethod;

import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.fail;

import java.util.Iterator;
import org.hamcrest.Matcher;
import org.junit.Test;

public class TemplateMethodTester {
  private final Sequence sequence;

  public TemplateMethodTester(Sequence sequence) {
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

  public void checkIteratorRemove() {

    Iterator<Integer> iter = sequence.iterator();
    try {
      iter.remove();
      fail("should have thrown exception");
    } catch (UnsupportedOperationException e) {
      assertThat(e.getMessage(), containsString("remove is not implemented"));
    }
  }

  public void matchSequence(Matcher<? super Sequence> matcher) {

    assertThat(sequence, matcher);
  }
}
