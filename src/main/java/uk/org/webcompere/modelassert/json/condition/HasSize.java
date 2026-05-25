package uk.org.webcompere.modelassert.json.condition;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.IntNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.Result;
import uk.org.webcompere.modelassert.json.dsl.Satisfies;
import uk.org.webcompere.modelassert.json.dsl.nodespecific.NumberComparisonDsl;

/**
 * A size condition - works out the size of the target
 */
public class HasSize implements Condition {

    private Condition sizeCondition;

    public HasSize(int requiredSize) {
        this.sizeCondition = new NumberCondition<>(requiredSize, NumberCondition.Comparison.EQUAL_TO);
    }

    private HasSize(Condition sizeCondition) {
        this.sizeCondition = sizeCondition;
    }

    /**
     * Switch to <em>Size Condition</em> building context to allow the size to be spec
     * @param parentAssertion the parent assertion to resolve to, when the size is provided
     * @param <A> the type of resulting assertion
     * @return a {@link NumberComparisonDsl} for stipulating the size
     */
    public static <A> NumberComparisonDsl<A> sizeOf(Satisfies<A> parentAssertion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressFBWarnings(value = "BC_UNCONFIRMED_CAST", justification = "Node type is used in place of instanceof for the switch")
    @Override
    public Result test(JsonNode json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean testNumber(int number) {
        return sizeCondition.test(new IntNode(number)).isPassed();
    }

    @Override
    public String describe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
