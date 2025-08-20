package java8.util.stream;

import java8.util.IntSummaryStatistics;
import java8.util.function.ObjIntConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class IntPipeline$$Lambda$10 implements ObjIntConsumer {
    private static final IntPipeline$$Lambda$10 instance = new IntPipeline$$Lambda$10();

    private IntPipeline$$Lambda$10() {
    }

    public static ObjIntConsumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.ObjIntConsumer
    public void accept(Object obj, int i) {
        ((IntSummaryStatistics) obj).accept(i);
    }
}
