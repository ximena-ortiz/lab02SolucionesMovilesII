package java8.util.stream;

import java8.util.function.BiConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class IntPipeline$$Lambda$9 implements BiConsumer {
    private static final IntPipeline$$Lambda$9 instance = new IntPipeline$$Lambda$9();

    private IntPipeline$$Lambda$9() {
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        IntPipeline.lambda$average$97((long[]) obj, (long[]) obj2);
    }
}
