package uk.org.webcompere.modelassert.json.condition;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.Result;

/**
 * Performs the hasValue operation with flexibility and type flexibility. It works
 * out the likely type of node from the input.
 */
public class HasValueWithLooseType implements Condition {

    private Object expected;

    /**
     * Construct with the expected value
     * @param expected the value expected
     */
    public HasValueWithLooseType(Object expected) {
        this.expected = expected;
    }

    @Override
    public Result test(JsonNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String describe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
