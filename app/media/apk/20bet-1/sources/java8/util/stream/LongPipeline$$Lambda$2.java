package java8.util.stream;

import java8.util.function.LongFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class LongPipeline$$Lambda$2 implements LongFunction {
    private static final LongPipeline$$Lambda$2 instance = new LongPipeline$$Lambda$2();

    private LongPipeline$$Lambda$2() {
    }

    @Override // java8.util.function.LongFunction
    public Object apply(long j) {
        return Long.valueOf(j);
    }
}
