package java8.util.stream;

import java.util.Map;
import java8.util.Maps;
import java8.util.function.BiConsumer;
import java8.util.function.BinaryOperator;
import java8.util.function.Function;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$73 implements BiConsumer {
    private final Function arg$1;
    private final Function arg$2;
    private final BinaryOperator arg$3;

    private Collectors$$Lambda$73(Function function, Function function2, BinaryOperator binaryOperator) {
        this.arg$1 = function;
        this.arg$2 = function2;
        this.arg$3 = binaryOperator;
    }

    public static BiConsumer lambdaFactory$(Function function, Function function2, BinaryOperator binaryOperator) {
        return new Collectors$$Lambda$73(function, function2, binaryOperator);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        Map map = (Map) obj;
        Maps.merge(map, this.arg$1.apply(obj2), this.arg$2.apply(obj2), this.arg$3);
    }
}
