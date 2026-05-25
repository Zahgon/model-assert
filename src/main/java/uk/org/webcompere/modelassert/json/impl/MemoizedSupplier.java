package uk.org.webcompere.modelassert.json.impl;

import java.util.function.Supplier;

/**
 * A supplier which returns the same answer after the first time
 * @param <T> the answer
 */
public class MemoizedSupplier<T> implements Supplier<T> {

    private boolean hasEvaluated;

    private T answer;

    private Supplier<T> actualSupplier;

    public MemoizedSupplier(Supplier<T> actualSupplier) {
        this.actualSupplier = actualSupplier;
    }

    public static <T> MemoizedSupplier<T> of(Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
