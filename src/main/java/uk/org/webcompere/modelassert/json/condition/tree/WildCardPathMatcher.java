package uk.org.webcompere.modelassert.json.condition.tree;

import uk.org.webcompere.modelassert.json.PathWildCard;
import java.util.List;
import static uk.org.webcompere.modelassert.json.condition.tree.RegexPathMatcher.ANY_FIELD_PATTERN;

public class WildCardPathMatcher implements PathMatcher {

    private PathWildCard pathWildCard;

    public WildCardPathMatcher(PathWildCard pathWildCard) {
        this.pathWildCard = pathWildCard;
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
