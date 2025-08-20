package java8.util.stream;

import java.util.ArrayList;
import java8.util.function.Supplier;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$3 implements Supplier {
    private static final Collectors$$Lambda$3 instance = new Collectors$$Lambda$3();

    private Collectors$$Lambda$3() {
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return new ArrayList();
    }
}
