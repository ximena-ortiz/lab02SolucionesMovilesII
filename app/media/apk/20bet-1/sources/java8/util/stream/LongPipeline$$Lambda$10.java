package java8.util.stream;

import java8.util.LongSummaryStatistics;
import java8.util.function.ObjLongConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class LongPipeline$$Lambda$10 implements ObjLongConsumer {
    private static final LongPipeline$$Lambda$10 instance = new LongPipeline$$Lambda$10();

    private LongPipeline$$Lambda$10() {
    }

    public static ObjLongConsumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.ObjLongConsumer
    public void accept(Object obj, long j) {
        ((LongSummaryStatistics) obj).accept(j);
    }
}
