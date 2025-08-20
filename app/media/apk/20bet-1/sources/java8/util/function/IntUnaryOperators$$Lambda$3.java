package java8.util.function;
/* loaded from: classes6.dex */
final /* synthetic */ class IntUnaryOperators$$Lambda$3 implements IntUnaryOperator {
    private static final IntUnaryOperators$$Lambda$3 instance = new IntUnaryOperators$$Lambda$3();

    private IntUnaryOperators$$Lambda$3() {
    }

    public static IntUnaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.IntUnaryOperator
    public int applyAsInt(int i) {
        return IntUnaryOperators.lambda$identity$114(i);
    }
}
