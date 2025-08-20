package java8.util.stream;

import java8.util.StringJoiner;
import java8.util.function.BinaryOperator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$21 implements BinaryOperator {
    private static final Collectors$$Lambda$21 instance = new Collectors$$Lambda$21();

    private Collectors$$Lambda$21() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return ((StringJoiner) obj).merge((StringJoiner) obj2);
    }
}
