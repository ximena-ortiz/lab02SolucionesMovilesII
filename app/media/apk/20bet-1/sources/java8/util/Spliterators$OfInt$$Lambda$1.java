package java8.util;

import java8.util.function.Consumer;
import java8.util.function.IntConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class Spliterators$OfInt$$Lambda$1 implements IntConsumer {
    private final Consumer arg$1;

    private Spliterators$OfInt$$Lambda$1(Consumer consumer) {
        this.arg$1 = consumer;
    }

    public static IntConsumer lambdaFactory$(Consumer consumer) {
        return new Spliterators$OfInt$$Lambda$1(consumer);
    }

    @Override // java8.util.function.IntConsumer
    public void accept(int i) {
        this.arg$1.accept(Integer.valueOf(i));
    }
}
