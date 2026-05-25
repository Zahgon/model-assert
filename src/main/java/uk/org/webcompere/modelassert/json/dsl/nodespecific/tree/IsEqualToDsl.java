package uk.org.webcompere.modelassert.json.dsl.nodespecific.tree;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.condition.tree.TreeComparisonCondition;
import java.io.File;
import java.nio.file.Path;
import static uk.org.webcompere.modelassert.json.JsonProviders.*;

/**
 * The core DSL for <code>isEqualTo</code> and <code>isNotEqualTo</code>
 * @param <A> the overall assertion type
 */
public interface IsEqualToDsl<A> {

    /**
     * Terminal statement - apply the final comparison condition to the assertion. Called internally.
     * @param condition the condition
     * @return the assertion for fluent comparison
     */
    A isEqualTo(TreeComparisonCondition condition);

    /**
     * Create isEqualTo condition
     * @param tree the tree to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualTo(JsonNode tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isEqualTo condition
     * @param json the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualTo(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isEqualTo condition
     * @param object an object to convert to JSON to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualTo(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isEqualTo condition
     * @param json the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualTo(File json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isEqualTo condition
     * @param json the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualTo(Path json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Terminal statement - apply the final comparison condition to the assertion. Called internally.
     * @param condition the condition
     * @return the assertion for fluent comparison
     */
    A isNotEqualTo(TreeComparisonCondition condition);

    /**
     * Create isNotEqualTo condition
     * @param tree the tree to compare
     * @return the assertion for fluent comparison
     */
    default A isNotEqualTo(JsonNode tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isNotEqualTo condition
     * @param json the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isNotEqualTo(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isNotEqualTo condition
     * @param json the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isNotEqualTo(File json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isNotEqualTo condition
     * @param json the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isNotEqualTo(Path json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isEqualToYaml condition
     * @param yaml the yaml tree to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualToYaml(String yaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isEqualToYaml condition
     * @param yaml the yaml tree to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualToYaml(File yaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isEqualTo condition
     * @param yaml the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isEqualToYaml(Path yaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isNotEqualToYaml condition
     * @param yaml the yaml tree to compare
     * @return the assertion for fluent comparison
     */
    default A isNotEqualToYaml(String yaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isNotEqualToYaml condition
     * @param yaml the yaml tree to compare
     * @return the assertion for fluent comparison
     */
    default A isNotEqualToYaml(File yaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create isNotEqualTo condition
     * @param yaml the json tree to compare
     * @return the assertion for fluent comparison
     */
    default A isNotEqualToYaml(Path yaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
