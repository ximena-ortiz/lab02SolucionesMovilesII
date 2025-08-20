package java8.util.stream;

import java8.util.function.BiConsumer;
import java8.util.function.ToIntFunction;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$42 implements BiConsumer {
    private final ToIntFunction arg$1;

    private Collectors$$Lambda$42(ToIntFunction toIntFunction) {
        this.arg$1 = toIntFunction;
    }

    public static BiConsumer lambdaFactory$(ToIntFunction toIntFunction) {
        return new Collectors$$Lambda$42(toIntFunction);
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        Collectors.lambda$averagingInt$33(this.arg$1, (long[]) obj, obj2);
    }
}
