package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$63 implements Function {
    private static final Collectors$$Lambda$63 instance = new Collectors$$Lambda$63();

    private Collectors$$Lambda$63() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$reducing$53((Object[]) obj);
    }
}
