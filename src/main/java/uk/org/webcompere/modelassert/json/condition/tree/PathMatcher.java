package uk.org.webcompere.modelassert.json.condition.tree;

import uk.org.webcompere.modelassert.json.PathWildCard;
import java.util.List;
import java.util.regex.Pattern;

public interface PathMatcher {

    /**
     * Does this path matcher prevent a match, or do any of its successors prevent a match
     * @param location the location
     * @param remaining the remaining {@link PathMatcher}s
     * @return <code>true</code> if there's a match
     */
    boolean matches(Location location, List<PathMatcher> remaining);

    /**
     * Factory method - convert an object into its path matcher
     * @param value the value to convert
     * @return a path matcher or {@link IllegalArgumentException} if not known
     */
    static PathMatcher of(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Work out whether the rest of the location meets the rest of the remaining matchers
     * @param location the location so far
     * @param remaining the remaining matchers
     * @return true if matches the remainder
     */
    static boolean matchesTheRest(Location location, List<PathMatcher> remaining) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
