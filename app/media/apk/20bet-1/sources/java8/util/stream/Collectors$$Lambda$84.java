package java8.util.stream;

import java8.util.function.Function;
import java8.util.stream.Collectors;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$84 implements Function {
    private static final Collectors$$Lambda$84 instance = new Collectors$$Lambda$84();

    private Collectors$$Lambda$84() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return ((Collectors.C1PairBox) obj).get();
    }
}
