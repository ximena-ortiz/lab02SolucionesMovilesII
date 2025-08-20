package java8.util.stream;

import java8.util.function.BiConsumer;
import java8.util.function.ToIntFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$30 implements BiConsumer {
    private final ToIntFunction arg$1;

    private Collectors$$Lambda$30(ToIntFunction toIntFunction) {
        this.arg$1 = toIntFunction;
    }

    public static BiConsumer lambdaFactory$(ToIntFunction toIntFunction) {
        return new Collectors$$Lambda$30(toIntFunction);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        Collectors.lambda$summingInt$21(this.arg$1, (int[]) obj, obj2);
    }
}
