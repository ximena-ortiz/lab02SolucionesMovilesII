package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$55 implements Function {
    private static final Collectors$$Lambda$55 instance = new Collectors$$Lambda$55();

    private Collectors$$Lambda$55() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$reducing$46((Object[]) obj);
    }
}
