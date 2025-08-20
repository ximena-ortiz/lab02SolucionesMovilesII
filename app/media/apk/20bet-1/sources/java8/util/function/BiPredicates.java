package java8.util.function;

import java8.util.Objects;
/* loaded from: classes6.dex */
public final class BiPredicates {
    public static <T, U> BiPredicate<T, U> and(BiPredicate<? super T, ? super U> biPredicate, BiPredicate<? super T, ? super U> biPredicate2) {
        Objects.requireNonNull(biPredicate);
        Objects.requireNonNull(biPredicate2);
        return BiPredicates$$Lambda$1.lambdaFactory$(biPredicate, biPredicate2);
    }

    public static /* synthetic */ boolean lambda$and$101(BiPredicate biPredicate, BiPredicate biPredicate2, Object obj, Object obj2) {
        return biPredicate.test(obj, obj2) && biPredicate2.test(obj, obj2);
    }

    public static <T, U> BiPredicate<T, U> negate(BiPredicate<? super T, ? super U> biPredicate) {
        Objects.requireNonNull(biPredicate);
        return BiPredicates$$Lambda$2.lambdaFactory$(biPredicate);
    }

    public static /* synthetic */ boolean lambda$negate$102(BiPredicate biPredicate, Object obj, Object obj2) {
        return !biPredicate.test(obj, obj2);
    }

    public static <T, U> BiPredicate<T, U> or(BiPredicate<? super T, ? super U> biPredicate, BiPredicate<? super T, ? super U> biPredicate2) {
        Objects.requireNonNull(biPredicate);
        Objects.requireNonNull(biPredicate2);
        return BiPredicates$$Lambda$3.lambdaFactory$(biPredicate, biPredicate2);
    }

    public static /* synthetic */ boolean lambda$or$103(BiPredicate biPredicate, BiPredicate biPredicate2, Object obj, Object obj2) {
        return biPredicate.test(obj, obj2) || biPredicate2.test(obj, obj2);
    }

    private BiPredicates() {
    }
}
