package uk.org.webcompere.modelassert.json;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.File;
import java.nio.file.Path;
import java.util.Optional;

/**
 * Collection of built in convertions to {@link JsonNode}
 */
public class JsonProviders {

    private static final ObjectMapper DEFAULT_OBJECT_MAPPER = defaultObjectMapper();

    private static final ObjectMapper DEFAULT_YAML_MAPPER = defaultYamlMapper();

    public static ObjectMapper defaultObjectMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectMapper defaultYamlMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ThreadLocal<ObjectMapper> overrideObjectMapper = new ThreadLocal<>();

    private static ThreadLocal<ObjectMapper> overrideYamlObjectMapper = new ThreadLocal<>();

    private static ObjectMapper getObjectMapper() {
        return Optional.ofNullable(overrideObjectMapper.get()).orElse(DEFAULT_OBJECT_MAPPER);
    }

    private static ObjectMapper getYamlObjectMapper() {
        return Optional.ofNullable(overrideYamlObjectMapper.get()).orElse(DEFAULT_YAML_MAPPER);
    }

    public static void overrideObjectMapper(ObjectMapper mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearObjectMapperOverride() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void overrideYamlObjectMapper(ObjectMapper mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearYamlObjectMapperOverride() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A provider which parses String to {@link JsonNode}
     * @return the provider
     */
    public static JsonProvider<String> jsonStringProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A provider which parses Object to {@link JsonNode}
     * @return the provider
     */
    public static JsonProvider<Object> jsonObjectProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A provider which parses the contents of a file to {@link JsonNode}
     * @return the provider
     */
    public static JsonProvider<File> jsonFileProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A provider which parses the contents of a file to {@link JsonNode}
     * @return the provider
     */
    public static JsonProvider<Path> jsonPathProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A provider which parses a yaml string to {@link JsonNode}
     * @return the provider
     */
    public static JsonProvider<String> yamlStringProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A provider which parses a yaml file to {@link JsonNode}
     * @return the provider
     */
    public static JsonProvider<File> yamlFileProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A provider which parses a yaml file to {@link JsonNode}
     * @return the provider
     */
    public static JsonProvider<Path> yamlPathProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
