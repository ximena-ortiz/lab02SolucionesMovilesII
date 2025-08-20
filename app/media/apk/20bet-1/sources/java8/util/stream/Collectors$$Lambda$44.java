package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$44 implements Function {
    private static final Collectors$$Lambda$44 instance = new Collectors$$Lambda$44();

    private Collectors$$Lambda$44() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$averagingInt$35((long[]) obj);
    }
}
