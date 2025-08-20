package java8.util.stream;

import java8.util.IntSummaryStatistics;
import java8.util.function.BiConsumer;
import java8.util.function.ToIntFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$75 implements BiConsumer {
    private final ToIntFunction arg$1;

    private Collectors$$Lambda$75(ToIntFunction toIntFunction) {
        this.arg$1 = toIntFunction;
    }

    public static BiConsumer lambdaFactory$(ToIntFunction toIntFunction) {
        return new Collectors$$Lambda$75(toIntFunction);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((IntSummaryStatistics) obj).accept(this.arg$1.applyAsInt(obj2));
    }
}
