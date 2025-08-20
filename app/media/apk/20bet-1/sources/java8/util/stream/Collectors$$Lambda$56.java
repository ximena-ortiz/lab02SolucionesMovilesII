package java8.util.stream;

import java8.util.function.Supplier;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$56 implements Supplier {
    private final Object arg$1;

    private Collectors$$Lambda$56(Object obj) {
        this.arg$1 = obj;
    }

    public static Supplier lambdaFactory$(Object obj) {
        return new Collectors$$Lambda$56(obj);
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return Collectors.lambda$boxSupplier$47(this.arg$1);
    }
}
