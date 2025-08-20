package java8.util.stream;

import java8.util.DoubleSummaryStatistics;
import java8.util.function.BiConsumer;
import java8.util.function.ToDoubleFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$79 implements BiConsumer {
    private final ToDoubleFunction arg$1;

    private Collectors$$Lambda$79(ToDoubleFunction toDoubleFunction) {
        this.arg$1 = toDoubleFunction;
    }

    public static BiConsumer lambdaFactory$(ToDoubleFunction toDoubleFunction) {
        return new Collectors$$Lambda$79(toDoubleFunction);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((DoubleSummaryStatistics) obj).accept(this.arg$1.applyAsDouble(obj2));
    }
}
