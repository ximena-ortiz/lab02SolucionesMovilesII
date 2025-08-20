package java8.util.stream;

import java8.util.DoubleSummaryStatistics;
import java8.util.function.BiConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class DoublePipeline$$Lambda$13 implements BiConsumer {
    private static final DoublePipeline$$Lambda$13 instance = new DoublePipeline$$Lambda$13();

    private DoublePipeline$$Lambda$13() {
    }

    public static BiConsumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((DoubleSummaryStatistics) obj).combine((DoubleSummaryStatistics) obj2);
    }
}
