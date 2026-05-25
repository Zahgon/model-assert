package uk.org.webcompere.modelassert.json.condition.tree;

import java.util.List;
import static uk.org.webcompere.modelassert.json.condition.tree.PathMatcher.matchesTheRest;

public class StringPathMatcher implements PathMatcher {

    private String value;

    public StringPathMatcher(String value) {
        this.value = value;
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
