package java8.util.stream;

import java8.util.function.BinaryOperator;
import java8.util.stream.Collectors;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$83 implements BinaryOperator {
    private static final Collectors$$Lambda$83 instance = new Collectors$$Lambda$83();

    private Collectors$$Lambda$83() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return ((Collectors.C1PairBox) obj).combine((Collectors.C1PairBox) obj2);
    }
}
