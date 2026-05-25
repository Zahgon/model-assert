package uk.org.webcompere.modelassert.json.dsl.nodespecific;

import uk.org.webcompere.modelassert.json.condition.NumberCondition;
import uk.org.webcompere.modelassert.json.dsl.Satisfies;
import static uk.org.webcompere.modelassert.json.condition.Not.not;
import static uk.org.webcompere.modelassert.json.condition.NumberCondition.Comparison.*;

/**
 * DSL assertions specific to numeric nodes
 * @param <A> the assertion type
 */
public interface NumberNodeDsl<A> extends Satisfies<A>, NumberComparisonDsl<A> {

    /**
     * Assert that the value is a number, greater than
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isGreaterThanInt(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, greater than
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isGreaterThanDouble(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, greater than or equal to
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isGreaterThanOrEqualToDouble(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, greater than or equal to
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isGreaterThanOrEqualToInt(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, greater than
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isGreaterThanLong(long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, greater than or equal to
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isGreaterThanOrEqualToLong(long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, less than or equal to
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isLessThanOrEqualToInt(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, less than or equal to
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isLessThanOrEqualToLong(long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, less than or equal to
     * @param number the amount
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isLessThanOrEqualToDouble(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, equal to the given number
     * @param number the number to compare with
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNumberEqualTo(Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, not equal to the given number
     * @param number the number to compare with
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNumberNotEqualTo(Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, less than the given number
     * @param number the number to compare with
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isLessThanInt(int number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, less than the given number
     * @param number the number to compare with
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isLessThanLong(long number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is a number, less than the given number
     * @param number the number to compare with
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isLessThanDouble(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is an number, castable to integer
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is an number, castable to long
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is an number, castable to long
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
