package java8.util;

import java8.util.function.IntConsumer;
import java8.util.function.IntFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class J8Arrays$$Lambda$1 implements IntConsumer {
    private final Object[] arg$1;
    private final IntFunction arg$2;

    private J8Arrays$$Lambda$1(Object[] objArr, IntFunction intFunction) {
        this.arg$1 = objArr;
        this.arg$2 = intFunction;
    }

    public static IntConsumer lambdaFactory$(Object[] objArr, IntFunction intFunction) {
        return new J8Arrays$$Lambda$1(objArr, intFunction);
    }

    @Override // java8.util.function.IntConsumer
    public void accept(int i) {
        J8Arrays.lambda$parallelSetAll$163(this.arg$1, this.arg$2, i);
    }
}
