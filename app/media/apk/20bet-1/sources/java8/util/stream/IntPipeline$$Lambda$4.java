package java8.util.stream;

import java8.lang.Integers;
import java8.util.function.IntBinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class IntPipeline$$Lambda$4 implements IntBinaryOperator {
    private static final IntPipeline$$Lambda$4 instance = new IntPipeline$$Lambda$4();

    private IntPipeline$$Lambda$4() {
    }

    public static IntBinaryOperator lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.IntBinaryOperator
    public int applyAsInt(int i, int i2) {
        return Integers.sum(i, i2);
    }
}
