package java8.util.stream;

import java8.util.LongSummaryStatistics;
import java8.util.function.BiConsumer;
import java8.util.function.ToLongFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$77 implements BiConsumer {
    private final ToLongFunction arg$1;

    private Collectors$$Lambda$77(ToLongFunction toLongFunction) {
        this.arg$1 = toLongFunction;
    }

    public static BiConsumer lambdaFactory$(ToLongFunction toLongFunction) {
        return new Collectors$$Lambda$77(toLongFunction);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((LongSummaryStatistics) obj).accept(this.arg$1.applyAsLong(obj2));
    }
}
