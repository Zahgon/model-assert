package uk.org.webcompere.modelassert.json.dsl;

import com.fasterxml.jackson.databind.JsonNode;
import org.hamcrest.Matcher;
import uk.org.webcompere.modelassert.json.condition.*;
import uk.org.webcompere.modelassert.json.dsl.nodespecific.*;
import uk.org.webcompere.modelassert.json.impl.CoreJsonAssertion;
import java.util.function.Function;
import java.util.function.Predicate;
import static uk.org.webcompere.modelassert.json.condition.Not.not;

/**
 * DSLs available on any JsonNode of unknown type. Aggregates all DSLs.
 * @param <A> the type of the ultimate assertion
 */
public interface JsonNodeAssertDsl<A> extends Satisfies<A>, TextNodeDsl<A>, NumberNodeDsl<A>, BooleanNodeDsl<A>, ObjectNodeDsl<A>, ArrayNodeDsl<A>, TreeComparisonDsl<A> {

    /**
     * Assert that the node has a value is equal to the given object
     * @param expected the expected
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A hasValue(Object expected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the path is null
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the path is not null
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A isNotNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the path is missing
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A isMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the path is not missing
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A isNotMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A missing node is not anything, everything else is
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A isAnyNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a custom assertion condition
     * @param description the description for the failure message
     * @param customCondition the condition
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A is(String description, Predicate<JsonNode> customCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a set of custom assertions via a helper method or lambda
     * @param customisedBy the fluent assertions
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A is(Function<JsonNodeAssertDsl<A>, A> customisedBy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a custom assertion condition that must be false
     * @param description the description for the failure message
     * @param customCondition the condition
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A isNot(String description, Predicate<JsonNode> customCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node matches a Hamcrest Matcher for
     * {@link JsonNode}
     * @param matcher the matcher
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     */
    default A matches(Matcher<JsonNode> matcher) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Switch to number context
     * @return a subset of the DSL with just the numeric options
     */
    default NumberNodes<A> number() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Switch to string context
     * @return a subset of the DSL with just the text options
     */
    default TextNodes<A> text() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Switch to boolean context
     * @return a subset of the DSL with just the boolean options
     */
    default BooleanNodes<A> booleanNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Switch to array context
     * @return a subset of the DSL with just the array options
     */
    default ArrayNodes<A> array() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Switch to object context
     * @return a subset of the DSL with just the object options
     */
    default ObjectNodes<A> object() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Start adding an {@link JsonAssertDslBuilders.At} expression to the assertion
     * @param path the json path to use
     * @return the {@link JsonAssertDslBuilders.At} to construct the at expression
     */
    default JsonAssertDslBuilders.At<A> at(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Depending on the type of node, this will detect the opposite of <em>emptiness</em>. For something
     * to be not empty, it needs to be truthy AND it needs to have contents if it's something that contains things. <br>
     * <em>Warning!</em> this is best used prefixed with a type assertion so know we have
     * a {@link Sizeable} item in the node. E.g. <pre>assertJson(json).at("/field").array().isNotEmpty();</pre> if
     * used without the type assertion, then this is quite a vague assertion.
     * @return the {@link CoreJsonAssertion} for fluent assertions, with this condition added
     * @deprecated use a type assertion such as <code>.text()</code> before this to avoid confusion
     */
    @Deprecated
    default A isNotEmpty() {
        return satisfies(not(MissingCondition.getInstance()).and(not(NullCondition.getInstance())).and(not(new IsEmpty())));
    }

    /**
     * Assert that the node is boolean
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is not boolean
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNotBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is not a number node
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNotNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is a number node
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is an array
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is not an array
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNotArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is an object
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the value is not an object
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNotObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is a text node
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assert that the node is not a text node
     * @return the assertion for fluent assertions, with this condition added
     */
    default A isNotText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
