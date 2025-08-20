package java8.util.stream;

import java8.util.function.ObjDoubleConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class DoublePipeline$$Lambda$5 implements ObjDoubleConsumer {
    private static final DoublePipeline$$Lambda$5 instance = new DoublePipeline$$Lambda$5();

    private DoublePipeline$$Lambda$5() {
    }

    @Override // java8.util.function.ObjDoubleConsumer
    public void accept(Object obj, double d) {
        DoublePipeline.lambda$sum$83((double[]) obj, d);
    }
}
