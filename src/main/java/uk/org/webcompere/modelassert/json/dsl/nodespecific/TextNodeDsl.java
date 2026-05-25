package uk.org.webcompere.modelassert.json.dsl.nodespecific;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.condition.HasValue;
import uk.org.webcompere.modelassert.json.condition.IsEmpty;
import uk.org.webcompere.modelassert.json.condition.MatchesTextCondition;
import uk.org.webcompere.modelassert.json.condition.PredicateWrappedCondition;
import uk.org.webcompere.modelassert.json.dsl.Satisfies;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import static uk.org.webcompere.modelassert.json.condition.Not.not;

/**
 * Test node specific assertions
 * @param <A> the final assertion
 */
public interface TextNodeDsl<A> extends Satisfies<A>, Sizeable<A> {

    /**
     * Assert that the value is text, meeting an additional condition
     * @param condition the number condition
     * @return the assertion for fluent assertions, with this condition added
     */
    default A satisfiesTextCondition(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is text matching a regular expression
     * @param regex the expression
     * @return the assertion for fluent assertions, with this condition added
     */
    default A matches(Pattern regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the text matches a regular expression
     * @param regex the expression
     * @return the assertion for fluent assertions, with this condition added
     */
    default A matches(String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the text matches a custom predicate
     * @param conditionName the name of the condition
     * @param predicate the required condition
     * @return the assertion for fluent assertions, with this condition added
     */
    default A textMatches(String conditionName, Predicate<String> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is a text node with a given value
     * @param text the expected value
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isText(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is a text node with value different to the given one
     * @param text the expected value
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNotText(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is text and empty
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isEmptyText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node <em>is text</em> and is not empty
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNotEmptyText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the text of this node contains a substring
     * @param substring the substring to find
     * @return the assertion for fluent assertions, with this condition added
     */
    default A textContains(String substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the text of this node contains a substring
     * @param substring the substring to find
     * @return the assertion for fluent assertions, with this condition added
     */
    default A textDoesNotContain(String substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the text of this node starts with a substring
     * @param substring the substring to find
     * @return the assertion for fluent assertions, with this condition added
     */
    default A textStartsWith(String substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the text of this node does not start with a substring
     * @param substring the substring to find
     * @return the assertion for fluent assertions, with this condition added
     */
    default A textDoesNotStartWith(String substring) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
