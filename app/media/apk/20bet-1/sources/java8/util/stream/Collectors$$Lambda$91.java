package java8.util.stream;

import java8.util.DoubleSummaryStatistics;
import java8.util.function.Supplier;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$91 implements Supplier {
    private static final Collectors$$Lambda$91 instance = new Collectors$$Lambda$91();

    private Collectors$$Lambda$91() {
    }

    public static Supplier lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return new DoubleSummaryStatistics();
    }
}
