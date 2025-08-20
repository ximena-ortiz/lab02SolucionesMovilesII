package java8.util.stream;

import java8.util.LongSummaryStatistics;
import java8.util.function.BiConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class LongPipeline$$Lambda$11 implements BiConsumer {
    private static final LongPipeline$$Lambda$11 instance = new LongPipeline$$Lambda$11();

    private LongPipeline$$Lambda$11() {
    }

    public static BiConsumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((LongSummaryStatistics) obj).combine((LongSummaryStatistics) obj2);
    }
}
