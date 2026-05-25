package uk.org.webcompere.modelassert.json;

import uk.org.webcompere.modelassert.json.impl.MemoizedSupplier;
import java.util.function.Supplier;

/**
 * The result of comparison. A mutable object passed through conditions to reach a pass/fail
 * with some explanation of why
 */
public class Result {

    private MemoizedSupplier<String> conditionSupplier;

    private String was;

    private boolean isPassed;

    /**
     * Construct a result
     * @param condition what was the condition being evaluated
     * @param was what the answer actually was
     * @param isPassed is this a success?
     */
    public Result(String condition, String was, boolean isPassed) {
        this.conditionSupplier = MemoizedSupplier.of(() -> condition);
        this.was = was;
        this.isPassed = isPassed;
    }

    /**
     * Construct a result
     * @param conditionSupplier supplies the condition being evaluated
     * @param was what the answer actually was
     * @param isPassed is this a success?
     */
    public Result(Supplier<String> conditionSupplier, String was, boolean isPassed) {
        this.conditionSupplier = MemoizedSupplier.of(conditionSupplier);
        this.was = was;
        this.isPassed = isPassed;
    }

    public String getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a prefix to the condition description
     * @param condition the prefix to add
     * @return this for fluent calls
     */
    public Result withPreCondition(String condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Change the description of the condition
     * @param condition new description
     * @return this for fluent calls
     */
    public Result withNewDescription(String condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getWas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPassed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Flip the result
     * @return this for fluent calls
     */
    public Result invert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
