package snw.mods.transfer.everyone.util;

import java.util.function.Predicate;
import java.util.function.Supplier;

public final class MemoizedSupplier<T> implements Supplier<T> {
    private final Supplier<T> supplier;
    private T cachedValue;

    private MemoizedSupplier(Supplier<T> supplier) {
        this.supplier = supplier;
    }

    @Override
    public T get() {
        if (cachedValue == null) {
            cachedValue = supplier.get();
        }
        return cachedValue;
    }

    public T refreshAndGetIf(Predicate<T> expiredCheck) {
        if (cachedValue != null && expiredCheck.test(cachedValue)) {
            invalidate();
        }
        return get();
    }

    public void invalidate() {
        cachedValue = null;
    }

    public static <T> MemoizedSupplier<T> of(Supplier<T> supplier) {
        return new MemoizedSupplier<>(supplier);
    }
}
