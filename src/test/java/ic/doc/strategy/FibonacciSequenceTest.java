package ic.doc.strategy;

import static ic.doc.matchers.IterableBeginsWith.beginsWith;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.Is.is;
import static org.junit.Assert.fail;

import ic.doc.templatemethod.TemplateMethodTester;
import org.junit.Test;

public class FibonacciSequenceTest {
  final FibonacciCalculator fibCalculator = new FibonacciCalculator();
  final Sequence sequence = new Sequence(fibCalculator);
  final StrategyTester sequenceTester = new StrategyTester(sequence);

  @Test
  public void definesFirstTwoTermsToBeOne() {

    assertThat(sequence.term(0), is(1));
    assertThat(sequence.term(1), is(1));
  }

  @Test
  public void definesSubsequentTermsToBeTheSumOfThePreviousTwo() {

    assertThat(sequence.term(2), is(2));
    assertThat(sequence.term(3), is(3));
    assertThat(sequence.term(4), is(5));
  }

  @Test
  public void isUndefinedForNegativeIndices() {

    sequenceTester.checkNegativeIndices();
  }

  @Test
  public void canBeIteratedThrough() {

    sequenceTester.matchSequence(beginsWith(1, 1, 2, 3, 5));
  }

  @Test
  public void givesExceptionOnIteratorRemoval() {

    sequenceTester.checkIteratorRemove();
  }

}