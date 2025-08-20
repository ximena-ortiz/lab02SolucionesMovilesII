package java8.util.stream;

import java8.util.function.BiConsumer;
import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$25 implements BiConsumer {
    private final BiConsumer arg$1;
    private final Function arg$2;

    private Collectors$$Lambda$25(BiConsumer biConsumer, Function function) {
        this.arg$1 = biConsumer;
        this.arg$2 = function;
    }

    public static BiConsumer lambdaFactory$(BiConsumer biConsumer, Function function) {
        return new Collectors$$Lambda$25(biConsumer, function);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        this.arg$1.accept(obj, this.arg$2.apply(obj2));
    }
}
