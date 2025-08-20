package java8.util.stream;

import java8.util.function.BiConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class DoublePipeline$$Lambda$6 implements BiConsumer {
    private static final DoublePipeline$$Lambda$6 instance = new DoublePipeline$$Lambda$6();

    private DoublePipeline$$Lambda$6() {
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        DoublePipeline.lambda$sum$84((double[]) obj, (double[]) obj2);
    }
}
