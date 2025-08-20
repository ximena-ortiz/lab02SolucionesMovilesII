package java8.util.stream;

import java.util.Set;
import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$12 implements BinaryOperator {
    private static final Collectors$$Lambda$12 instance = new Collectors$$Lambda$12();

    private Collectors$$Lambda$12() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$toSet$8((Set) obj, (Set) obj2);
    }
}
