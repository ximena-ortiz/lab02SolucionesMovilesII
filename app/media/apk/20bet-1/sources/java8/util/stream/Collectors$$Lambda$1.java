package java8.util.stream;

import java.util.HashMap;
import java8.util.function.Supplier;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$1 implements Supplier {
    private static final Collectors$$Lambda$1 instance = new Collectors$$Lambda$1();

    private Collectors$$Lambda$1() {
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return new HashMap();
    }
}
