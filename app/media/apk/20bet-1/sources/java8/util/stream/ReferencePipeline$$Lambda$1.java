package java8.util.stream;

import java8.util.function.IntFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class ReferencePipeline$$Lambda$1 implements IntFunction {
    private static final ReferencePipeline$$Lambda$1 instance = new ReferencePipeline$$Lambda$1();

    private ReferencePipeline$$Lambda$1() {
    }

    @Override // java8.util.function.IntFunction
    public Object apply(int i) {
        return ReferencePipeline.lambda$toArray$99(i);
    }
}
