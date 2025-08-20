package java8.util.stream;

import java8.util.function.IntFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class AbstractPipeline$$Lambda$3 implements IntFunction {
    private static final AbstractPipeline$$Lambda$3 instance = new AbstractPipeline$$Lambda$3();

    private AbstractPipeline$$Lambda$3() {
    }

    @Override // java8.util.function.IntFunction
    public Object apply(int i) {
        return AbstractPipeline.lambda$opEvaluateParallelLazy$79(i);
    }
}
