package java8.util.function;

import java8.util.Objects;
/* loaded from: classes6.dex */
final /* synthetic */ class Predicates$$Lambda$4 implements Predicate {
    private static final Predicates$$Lambda$4 instance = new Predicates$$Lambda$4();

    private Predicates$$Lambda$4() {
    }

    public static Predicate lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Predicate
    public boolean test(Object obj) {
        return Objects.isNull(obj);
    }
}
