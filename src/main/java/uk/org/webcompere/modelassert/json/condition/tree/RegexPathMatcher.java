package uk.org.webcompere.modelassert.json.condition.tree;

import java.util.List;
import java.util.regex.Pattern;
import static uk.org.webcompere.modelassert.json.condition.tree.PathMatcher.matchesTheRest;

/**
 * Matches a Json pointer sub path on the tree using a regular expression
 */
public class RegexPathMatcher implements PathMatcher {

    public static final Pattern ANY_FIELD_PATTERN = Pattern.compile(".*");

    private Pattern pattern;

    public RegexPathMatcher(Pattern pattern) {
        this.pattern = pattern;
    }

    @Override
    public boolean matches(Location location, List<PathMatcher> remaining) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
