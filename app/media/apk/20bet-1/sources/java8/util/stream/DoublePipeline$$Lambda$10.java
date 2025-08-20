package java8.util.stream;

import java8.util.function.ObjDoubleConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class DoublePipeline$$Lambda$10 implements ObjDoubleConsumer {
    private static final DoublePipeline$$Lambda$10 instance = new DoublePipeline$$Lambda$10();

    private DoublePipeline$$Lambda$10() {
    }

    @Override // java8.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d) {
        DoublePipeline.lambda$average$86((double[]) obj, d);
    }
}
