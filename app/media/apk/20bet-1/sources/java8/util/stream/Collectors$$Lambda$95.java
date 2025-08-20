package java8.util.stream;

import java.util.List;
import java8.util.function.BiConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$95 implements BiConsumer {
    private static final Collectors$$Lambda$95 instance = new Collectors$$Lambda$95();

    private Collectors$$Lambda$95() {
    }

    public static BiConsumer lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }
}
