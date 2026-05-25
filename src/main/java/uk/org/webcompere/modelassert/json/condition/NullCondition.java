package uk.org.webcompere.modelassert.json.condition;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.Result;

public class NullCondition implements Condition {

    private static final NullCondition INSTANCE = new NullCondition();

    private NullCondition() {
    }

    /**
     * Access the one and only instance
     * @return the NullCondition instnace
     */
    public static NullCondition getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result test(JsonNode json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Describe the condition
     *
     * @return description of the condition
     */
    @Override
    public String describe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
