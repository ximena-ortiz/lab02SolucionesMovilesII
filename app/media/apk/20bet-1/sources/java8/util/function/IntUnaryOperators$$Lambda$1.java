package java8.util.function;
/* loaded from: classes6.dex */
final /* synthetic */ class IntUnaryOperators$$Lambda$1 implements IntUnaryOperator {
    private final IntUnaryOperator arg$1;
    private final IntUnaryOperator arg$2;

    private IntUnaryOperators$$Lambda$1(IntUnaryOperator intUnaryOperator, IntUnaryOperator intUnaryOperator2) {
        this.arg$1 = intUnaryOperator;
        this.arg$2 = intUnaryOperator2;
    }

    public static IntUnaryOperator lambdaFactory$(IntUnaryOperator intUnaryOperator, IntUnaryOperator intUnaryOperator2) {
        return new IntUnaryOperators$$Lambda$1(intUnaryOperator, intUnaryOperator2);
    }

    @Override // java8.util.function.IntUnaryOperator
    public int applyAsInt(int i) {
        return IntUnaryOperators.lambda$compose$112(this.arg$1, this.arg$2, i);
    }
}
