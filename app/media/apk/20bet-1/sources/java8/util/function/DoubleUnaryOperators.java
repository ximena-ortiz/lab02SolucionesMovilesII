package java8.util.function;

import java8.util.Objects;
/* loaded from: classes6.dex */
public final class DoubleUnaryOperators {
    public static /* synthetic */ double lambda$identity$128(double d) {
        return d;
    }

    public static DoubleUnaryOperator compose(DoubleUnaryOperator doubleUnaryOperator, DoubleUnaryOperator doubleUnaryOperator2) {
        Objects.requireNonNull(doubleUnaryOperator);
        Objects.requireNonNull(doubleUnaryOperator2);
        return DoubleUnaryOperators$$Lambda$1.lambdaFactory$(doubleUnaryOperator, doubleUnaryOperator2);
    }

    public static DoubleUnaryOperator andThen(DoubleUnaryOperator doubleUnaryOperator, DoubleUnaryOperator doubleUnaryOperator2) {
        Objects.requireNonNull(doubleUnaryOperator);
        Objects.requireNonNull(doubleUnaryOperator2);
        return DoubleUnaryOperators$$Lambda$2.lambdaFactory$(doubleUnaryOperator2, doubleUnaryOperator);
    }

    public static DoubleUnaryOperator identity() {
        DoubleUnaryOperator doubleUnaryOperator;
        doubleUnaryOperator = DoubleUnaryOperators$$Lambda$3.instance;
        return doubleUnaryOperator;
    }

    private DoubleUnaryOperators() {
    }
}
