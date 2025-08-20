package java8.util.stream;

import java8.util.function.DoubleFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class DoublePipeline$$Lambda$2 implements DoubleFunction {
    private static final DoublePipeline$$Lambda$2 instance = new DoublePipeline$$Lambda$2();

    private DoublePipeline$$Lambda$2() {
    }

    @Override // java8.util.function.DoubleFunction
    public Object apply(double d) {
        return Double.valueOf(d);
    }
}
