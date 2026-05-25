package uk.org.webcompere.modelassert.json.condition;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.Result;

public class MissingCondition implements Condition {

    private static final MissingCondition INSTANCE = new MissingCondition();

    private MissingCondition() {
    }

    /**
     * Access the one and only instance
     * @return the MissingCondition instnace
     */
    public static MissingCondition getInstance() {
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
