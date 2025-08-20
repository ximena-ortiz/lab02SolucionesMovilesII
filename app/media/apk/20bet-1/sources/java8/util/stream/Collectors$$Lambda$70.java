package java8.util.stream;

import java8.util.function.BinaryOperator;
import java8.util.stream.Collectors;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$70 implements BinaryOperator {
    private final BinaryOperator arg$1;

    private Collectors$$Lambda$70(BinaryOperator binaryOperator) {
        this.arg$1 = binaryOperator;
    }

    public static BinaryOperator lambdaFactory$(BinaryOperator binaryOperator) {
        return new Collectors$$Lambda$70(binaryOperator);
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return Collectors.lambda$partitioningBy$65(this.arg$1, (Collectors.Partition) obj, (Collectors.Partition) obj2);
    }
}
