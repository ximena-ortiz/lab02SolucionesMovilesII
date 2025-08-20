package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$48 implements Function {
    private static final Collectors$$Lambda$48 instance = new Collectors$$Lambda$48();

    private Collectors$$Lambda$48() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$averagingLong$39((long[]) obj);
    }
}
