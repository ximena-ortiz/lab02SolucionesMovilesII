package java8.util.stream;

import java.util.Map;
import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$23 implements BinaryOperator {
    private final BinaryOperator arg$1;

    private Collectors$$Lambda$23(BinaryOperator binaryOperator) {
        this.arg$1 = binaryOperator;
    }

    public static BinaryOperator lambdaFactory$(BinaryOperator binaryOperator) {
        return new Collectors$$Lambda$23(binaryOperator);
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$mapMerger$13(this.arg$1, (Map) obj, (Map) obj2);
    }
}
