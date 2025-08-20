package java8.util;

import java8.util.function.IntConsumer;
import java8.util.function.IntToDoubleFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class J8Arrays$$Lambda$4 implements IntConsumer {
    private final double[] arg$1;
    private final IntToDoubleFunction arg$2;

    private J8Arrays$$Lambda$4(double[] dArr, IntToDoubleFunction intToDoubleFunction) {
        this.arg$1 = dArr;
        this.arg$2 = intToDoubleFunction;
    }

    public static IntConsumer lambdaFactory$(double[] dArr, IntToDoubleFunction intToDoubleFunction) {
        return new J8Arrays$$Lambda$4(dArr, intToDoubleFunction);
    }

    @Override // java8.util.function.IntConsumer
    public void accept(int i) {
        J8Arrays.lambda$parallelSetAll$166(this.arg$1, this.arg$2, i);
    }
}
