package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$52 implements Function {
    private static final Collectors$$Lambda$52 instance = new Collectors$$Lambda$52();

    private Collectors$$Lambda$52() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$averagingDouble$43((double[]) obj);
    }
}
