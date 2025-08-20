package java8.util.stream;

import java.util.concurrent.ConcurrentMap;
import java8.util.concurrent.ConcurrentMaps;
import java8.util.function.BiConsumer;
import java8.util.function.BinaryOperator;
import java8.util.function.Function;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$74 implements BiConsumer {
    private final Function arg$1;
    private final Function arg$2;
    private final BinaryOperator arg$3;

    private Collectors$$Lambda$74(Function function, Function function2, BinaryOperator binaryOperator) {
        this.arg$1 = function;
        this.arg$2 = function2;
        this.arg$3 = binaryOperator;
    }

    public static BiConsumer lambdaFactory$(Function function, Function function2, BinaryOperator binaryOperator) {
        return new Collectors$$Lambda$74(function, function2, binaryOperator);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ConcurrentMap concurrentMap = (ConcurrentMap) obj;
        ConcurrentMaps.merge(concurrentMap, this.arg$1.apply(obj2), this.arg$2.apply(obj2), this.arg$3);
    }
}
