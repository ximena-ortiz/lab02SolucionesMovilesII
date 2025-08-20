package java8.util.stream;

import java8.util.function.ObjLongConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class LongPipeline$$Lambda$8 implements ObjLongConsumer {
    private static final LongPipeline$$Lambda$8 instance = new LongPipeline$$Lambda$8();

    private LongPipeline$$Lambda$8() {
    }

    @Override // java8.util.function.ObjLongConsumer
    public void accept(Object obj, long j) {
        LongPipeline.lambda$average$91((long[]) obj, j);
    }
}
