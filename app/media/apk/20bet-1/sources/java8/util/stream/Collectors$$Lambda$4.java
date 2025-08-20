package java8.util.stream;

import java.util.HashSet;
import java8.util.function.Supplier;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$4 implements Supplier {
    private static final Collectors$$Lambda$4 instance = new Collectors$$Lambda$4();

    private Collectors$$Lambda$4() {
    }

    public static Supplier lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return new HashSet();
    }
}
