package java8.util.stream;

import java8.util.function.BinaryOperator;
import java8.util.stream.Collectors;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$59 implements BinaryOperator {
    private static final Collectors$$Lambda$59 instance = new Collectors$$Lambda$59();

    private Collectors$$Lambda$59() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$reducing$49((Collectors.C1OptionalBox) obj, (Collectors.C1OptionalBox) obj2);
    }
}
