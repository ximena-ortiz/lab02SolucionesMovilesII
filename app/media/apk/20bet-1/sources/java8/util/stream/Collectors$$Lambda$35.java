package java8.util.stream;

import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$35 implements BinaryOperator {
    private static final Collectors$$Lambda$35 instance = new Collectors$$Lambda$35();

    private Collectors$$Lambda$35() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$summingLong$26((long[]) obj, (long[]) obj2);
    }
}
