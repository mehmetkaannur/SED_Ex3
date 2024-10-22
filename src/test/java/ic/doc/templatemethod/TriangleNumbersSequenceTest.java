package ic.doc.templatemethod;

import static ic.doc.matchers.IterableBeginsWith.beginsWith;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.Is.is;

import org.junit.Test;

public class TriangleNumbersSequenceTest {

  final TriangleNumbersSequence sequence = new TriangleNumbersSequence();
  final TemplateMethodTester sequenceTester = new TemplateMethodTester(sequence);

  @Test
  public void definesFirstTermToBeOne() {

    assertThat(sequence.term(0), is(1));
  }

  @Test
  public void definesDifferenceBetweenTermsToBeOnePlusIndex() {

    assertThat(sequence.term(1) - sequence.term(0), is(2));
    assertThat(sequence.term(2) - sequence.term(1), is(3));
    assertThat(sequence.term(3) - sequence.term(2), is(4));
  }

  @Test
  public void isUndefinedForNegativeIndices() {

    sequenceTester.checkNegativeIndices();
  }

  @Test
  public void canBeIteratedThrough() {

    sequenceTester.matchSequence(beginsWith(1, 3, 6, 10, 15));
  }

  @Test
  public void givesExceptionOnIteratorRemoval() {

    sequenceTester.checkIteratorRemove();
  }
}
