package java8.util.stream;

import java8.util.function.Supplier;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$71 implements Supplier {
    private final Collector arg$1;

    private Collectors$$Lambda$71(Collector collector) {
        this.arg$1 = collector;
    }

    public static Supplier lambdaFactory$(Collector collector) {
        return new Collectors$$Lambda$71(collector);
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return Collectors.lambda$partitioningBy$66(this.arg$1);
    }
}
