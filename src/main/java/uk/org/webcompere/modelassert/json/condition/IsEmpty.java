package uk.org.webcompere.modelassert.json.condition;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.Result;

/**
 * Detect whether a node is present, but empty
 */
public class IsEmpty implements Condition {

    @SuppressFBWarnings(value = "BC_UNCONFIRMED_CAST", justification = "Node type is used in place of instanceof for the switch")
    @Override
    public Result test(JsonNode json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String describe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
