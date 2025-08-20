package java8.util.function;

import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public final /* synthetic */ class BinaryOperators$$Lambda$1 implements BinaryOperator {
    private final Comparator arg$1;

    private BinaryOperators$$Lambda$1(Comparator comparator) {
        this.arg$1 = comparator;
    }

    public static BinaryOperator lambdaFactory$(Comparator comparator) {
        return new BinaryOperators$$Lambda$1(comparator);
    }

    @Override // java8.util.function.BiFunction
    public Object apply(Object obj, Object obj2) {
        return BinaryOperators.lambda$minBy$110(this.arg$1, obj, obj2);
    }
}
