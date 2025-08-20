package java8.util.stream;

import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$47 implements BinaryOperator {
    private static final Collectors$$Lambda$47 instance = new Collectors$$Lambda$47();

    private Collectors$$Lambda$47() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$averagingLong$38((long[]) obj, (long[]) obj2);
    }
}
