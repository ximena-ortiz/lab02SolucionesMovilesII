package java8.util.function;

import java8.util.Objects;
/* loaded from: classes6.dex */
public final class IntUnaryOperators {
    public static /* synthetic */ int lambda$identity$114(int i) {
        return i;
    }

    public static IntUnaryOperator compose(IntUnaryOperator intUnaryOperator, IntUnaryOperator intUnaryOperator2) {
        Objects.requireNonNull(intUnaryOperator);
        Objects.requireNonNull(intUnaryOperator2);
        return IntUnaryOperators$$Lambda$1.lambdaFactory$(intUnaryOperator, intUnaryOperator2);
    }

    public static IntUnaryOperator andThen(IntUnaryOperator intUnaryOperator, IntUnaryOperator intUnaryOperator2) {
        Objects.requireNonNull(intUnaryOperator);
        Objects.requireNonNull(intUnaryOperator2);
        return IntUnaryOperators$$Lambda$2.lambdaFactory$(intUnaryOperator2, intUnaryOperator);
    }

    public static IntUnaryOperator identity() {
        IntUnaryOperator intUnaryOperator;
        intUnaryOperator = IntUnaryOperators$$Lambda$3.instance;
        return intUnaryOperator;
    }

    private IntUnaryOperators() {
    }
}
