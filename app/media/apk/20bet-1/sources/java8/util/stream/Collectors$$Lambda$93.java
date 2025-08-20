package java8.util.stream;

import java8.util.LongSummaryStatistics;
import java8.util.function.Supplier;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$93 implements Supplier {
    private static final Collectors$$Lambda$93 instance = new Collectors$$Lambda$93();

    private Collectors$$Lambda$93() {
    }

    public static Supplier lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return new LongSummaryStatistics();
    }
}
