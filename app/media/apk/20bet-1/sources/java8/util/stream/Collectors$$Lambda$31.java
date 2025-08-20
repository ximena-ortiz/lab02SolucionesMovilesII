package java8.util.stream;

import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$31 implements BinaryOperator {
    private static final Collectors$$Lambda$31 instance = new Collectors$$Lambda$31();

    private Collectors$$Lambda$31() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$summingInt$22((int[]) obj, (int[]) obj2);
    }
}
