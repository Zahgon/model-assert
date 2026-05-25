package uk.org.webcompere.modelassert.json.dsl.nodespecific.tree;

import uk.org.webcompere.modelassert.json.Condition;
import uk.org.webcompere.modelassert.json.condition.Ignore;
import uk.org.webcompere.modelassert.json.condition.tree.PathMatch;
import uk.org.webcompere.modelassert.json.condition.tree.PathRule;
import uk.org.webcompere.modelassert.json.condition.tree.TreeRule;
import uk.org.webcompere.modelassert.json.dsl.JsonNodeAssertDsl;
import static uk.org.webcompere.modelassert.json.condition.tree.TreeRule.*;

/**
 * Path DSL context within the {@link WhereDsl}
 * @param <A> the overall type of assertion
 */
public class PathDsl<A> implements JsonNodeAssertDsl<WhereDsl<A>> {

    private WhereDsl<A> whereDsl;

    private PathMatch pathMatch;

    PathDsl(WhereDsl<A> whereDsl, Object pathStart, Object... pathRemainder) {
        this(whereDsl, new PathMatch(pathStart, pathRemainder));
    }

    private PathDsl(WhereDsl<A> whereDsl, PathMatch pathMatch) {
        this.whereDsl = whereDsl;
        this.pathMatch = pathMatch;
    }

    /**
     * Create a path DSL from a JSON Pointer expression. Note: this allows for matching to the root
     * object with a path of <code>"/"</code>
     * @param where the parent where
     * @param jsonPointer the pointer expression
     * @param <A> the type of assertion
     * @return a new {@link PathDsl} for adding configuration to
     */
    public static <A> PathDsl<A> fromJsonPointer(WhereDsl<A> where, String jsonPointer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // overridden here to bridge back to the where dsl
    @Override
    public WhereDsl<A> satisfies(Condition condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a {@link TreeRule#IGNORE_KEY_ORDER} to the clause
     * @return the {@link WhereDsl} for fluent calling with the path added
     */
    public WhereDsl<A> keysInAnyOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a {@link TreeRule#REQUIRE_KEY_ORDER} to the path - this can't be done in {@link WhereDsl}
     * as it is already the default so wouldn't mean anything
     * @return the {@link WhereDsl} for fluent calling with the path added
     */
    public WhereDsl<A> keysInOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Allow missing keys in objects
     * @return the {@link WhereDsl} for fluent calling with the path added
     */
    public WhereDsl<A> objectContains() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Relax the ordering requirement for an array at this position in the tree
     * @return <code>this</code> for fluent calling
     */
    public WhereDsl<A> arrayInAnyOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Allow the array at this position in the tree to just contain the other elements
     * rather than match it completely
     * @return <code>this</code> for fluent calling
     */
    public WhereDsl<A> arrayContains() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ignore everything at this path
     * @return the {@link WhereDsl} for fluent calling, with this path ignored
     */
    public WhereDsl<A> isIgnored() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
