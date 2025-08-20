package java8.util.function;

import java8.util.Objects;
/* loaded from: classes6.dex */
public final class DoublePredicates {
    public static DoublePredicate and(DoublePredicate doublePredicate, DoublePredicate doublePredicate2) {
        Objects.requireNonNull(doublePredicate);
        Objects.requireNonNull(doublePredicate2);
        return DoublePredicates$$Lambda$1.lambdaFactory$(doublePredicate, doublePredicate2);
    }

    public static /* synthetic */ boolean lambda$and$157(DoublePredicate doublePredicate, DoublePredicate doublePredicate2, double d) {
        return doublePredicate.test(d) && doublePredicate2.test(d);
    }

    public static DoublePredicate negate(DoublePredicate doublePredicate) {
        Objects.requireNonNull(doublePredicate);
        return DoublePredicates$$Lambda$2.lambdaFactory$(doublePredicate);
    }

    public static /* synthetic */ boolean lambda$negate$158(DoublePredicate doublePredicate, double d) {
        return !doublePredicate.test(d);
    }

    public static DoublePredicate or(DoublePredicate doublePredicate, DoublePredicate doublePredicate2) {
        Objects.requireNonNull(doublePredicate);
        Objects.requireNonNull(doublePredicate2);
        return DoublePredicates$$Lambda$3.lambdaFactory$(doublePredicate, doublePredicate2);
    }

    public static /* synthetic */ boolean lambda$or$159(DoublePredicate doublePredicate, DoublePredicate doublePredicate2, double d) {
        return doublePredicate.test(d) || doublePredicate2.test(d);
    }

    private DoublePredicates() {
    }
}
