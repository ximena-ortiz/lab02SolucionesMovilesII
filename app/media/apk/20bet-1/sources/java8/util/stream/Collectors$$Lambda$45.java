package java8.util.stream;

import java8.util.function.Supplier;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$45 implements Supplier {
    private static final Collectors$$Lambda$45 instance = new Collectors$$Lambda$45();

    private Collectors$$Lambda$45() {
    }

    public static Supplier lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return Collectors.lambda$averagingLong$36();
    }
}
