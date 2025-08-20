package java8.util.function;

import java8.util.Objects;
/* loaded from: classes6.dex */
public final class Functions {
    public static /* synthetic */ Object lambda$identity$136(Object obj) {
        return obj;
    }

    public static <R, T, V> Function<V, R> compose(Function<? super T, ? extends R> function, Function<? super V, ? extends T> function2) {
        Objects.requireNonNull(function);
        Objects.requireNonNull(function2);
        return Functions$$Lambda$1.lambdaFactory$(function, function2);
    }

    public static <R, T, V> Function<T, V> andThen(Function<? super T, ? extends R> function, Function<? super R, ? extends V> function2) {
        Objects.requireNonNull(function);
        Objects.requireNonNull(function2);
        return Functions$$Lambda$2.lambdaFactory$(function2, function);
    }

    public static <T> Function<T, T> identity() {
        Function<T, T> function;
        function = Functions$$Lambda$3.instance;
        return function;
    }

    private Functions() {
    }
}
