package uk.org.webcompere.modelassert.json.condition.tree;

import uk.org.webcompere.modelassert.json.PathWildCard;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import static java.util.stream.Collectors.toList;

/**
 * Describes how a path may be matched
 */
public class PathMatch {

    private static final String JSON_POINTER_DELIMITER = "/";

    private List<PathMatcher> matchers;

    /**
     * Constructed with at least one value which may be {@link String}, {@link Pattern} or {@link PathWildCard}
     * @param pathStart first part of the path expression
     * @param pathRemainder remaining elements of the path expression
     */
    public PathMatch(Object pathStart, Object... pathRemainder) {
        this.matchers = Stream.concat(Stream.of(pathStart), Arrays.stream(pathRemainder)).map(PathMatcher::of).collect(toList());
    }

    private PathMatch(String[] fixedPath) {
        this.matchers = Arrays.stream(fixedPath).map(PathMatcher::of).collect(toList());
    }

    /**
     * A path match that matches everywhere
     * @return matches everything
     */
    public static PathMatch all() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert from JSON Pointer to path match
     * @param jsonPointer the JSON pointer express
     * @return a new {@link PathMatch}
     */
    public static PathMatch ofJsonPointer(String jsonPointer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find out whether this path match fits the location
     * @param location the location to check
     * @return <code>true</code> if the path matches
     */
    public boolean matches(Location location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
