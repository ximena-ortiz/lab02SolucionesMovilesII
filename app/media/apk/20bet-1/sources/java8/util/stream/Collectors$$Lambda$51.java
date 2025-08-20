package java8.util.stream;

import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$51 implements BinaryOperator {
    private static final Collectors$$Lambda$51 instance = new Collectors$$Lambda$51();

    private Collectors$$Lambda$51() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$averagingDouble$42((double[]) obj, (double[]) obj2);
    }
}
