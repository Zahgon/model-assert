package uk.org.webcompere.modelassert.json.condition;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.dsl.JsonNodeAssertDsl;
import java.util.LinkedList;
import java.util.List;

/**
 * A set of conditions for matching
 */
public class ConditionList implements JsonNodeAssertDsl<ConditionList> {

    private List<Condition> conditionList = new LinkedList<>();

    /**
     * Create a list of conditions using the DSL
     * @return the conditions
     */
    public static ConditionList conditions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the conditions
     * @return
     */
    @SuppressFBWarnings("EI_EXPOSE_REP")
    public List<Condition> getConditionList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ConditionList satisfies(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert the list into a composite AND condition
     * @return {@link Condition}
     */
    public Condition toCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
