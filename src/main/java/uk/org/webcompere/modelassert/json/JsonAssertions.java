package uk.org.webcompere.modelassert.json;

import com.fasterxml.jackson.databind.JsonNode;
import uk.org.webcompere.modelassert.json.assertjson.AssertJson;
import uk.org.webcompere.modelassert.json.hamcrest.HamcrestJsonAssertionBuilder;
import java.io.File;
import java.nio.file.Path;
import static uk.org.webcompere.modelassert.json.JsonProviders.*;

/**
 * Jumping on point - create either an assertJson or a hamcrest. Facade/factory methods.
 */
public final class JsonAssertions {

    /**
     * Begin an <code>assertJson</code> style assertion
     * @param json the String json to assert
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<String> assertJson(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin an <code>assertJson</code> style assertion
     * @param jsonNode the already loaded {@link JsonNode} with the JSON to assert
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<JsonNode> assertJson(JsonNode jsonNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin an <code>assertJson</code> style assertion
     * @param file the file containing the json to assert
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<File> assertJson(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin an <code>assertJson</code> style assertion
     * @param path the path to the file containing the json to assert
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<File> assertJson(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin an <code>assertJson</code> style assertion
     * @param object an object to convert to JSON to start with
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<Object> assertJson(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on a json String
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<String> json() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on an object
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<Object> jsonObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on a json node
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<JsonNode> jsonNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on a json file
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<File> jsonFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on a json file via {@link Path}
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<Path> jsonFilePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin an <code>assertYaml</code> style assertion
     * @param yaml the String yaml to assert
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<String> assertYaml(String yaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin an <code>assertYaml</code> style assertion
     * @param file the file containing the yaml to assert
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<File> assertYaml(File file) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin an <code>assertYaml</code> style assertion
     * @param path the path to the file containing the yaml to assert
     * @return an {@link AssertJson} object for adding assertions to
     */
    public static AssertJson<Path> assertYaml(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on a yaml String
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<String> yaml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on a yaml file
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<File> yamlFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Begin a hamcrest matcher based on a yaml file via {@link Path}
     * @return the matcher
     */
    public static HamcrestJsonAssertionBuilder<Path> yamlFilePath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
