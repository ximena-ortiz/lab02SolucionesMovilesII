package java8.util.stream;

import java.util.concurrent.ConcurrentHashMap;
import java8.util.function.Supplier;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$2 implements Supplier {
    private static final Collectors$$Lambda$2 instance = new Collectors$$Lambda$2();

    private Collectors$$Lambda$2() {
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return new ConcurrentHashMap();
    }
}
