package java8.util.stream;

import java.util.Set;
import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$13 implements BinaryOperator {
    private static final Collectors$$Lambda$13 instance = new Collectors$$Lambda$13();

    private Collectors$$Lambda$13() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$toUnmodifiableSet$9((Set) obj, (Set) obj2);
    }
}
