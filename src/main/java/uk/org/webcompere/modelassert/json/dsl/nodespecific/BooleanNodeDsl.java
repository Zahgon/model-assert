package uk.org.webcompere.modelassert.json.dsl.nodespecific;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.condition.HasValue;
import uk.org.webcompere.modelassert.json.condition.PredicateWrappedCondition;
import uk.org.webcompere.modelassert.json.dsl.Satisfies;

/**
 * Assertions for Boolean nodes
 * @param <A> the overall type of the assertion
 */
public interface BooleanNodeDsl<A> extends Satisfies<A> {

    /**
     * Assert that the node is boolean true
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isTrue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is boolean false
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isFalse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
