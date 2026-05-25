package uk.org.webcompere.modelassert.json.condition;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.Result;

/**
 * Ors two conditions together from left to right, with short-circuiting
 */
public class OrCondition implements Condition {

    private Condition first;

    private Condition second;

    public OrCondition(Condition first, Condition second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public Result test(JsonNode json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String describe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
