package java8.util.function;

import java8.util.Objects;
/* loaded from: classes6.dex */
public final class IntConsumers {
    public static IntConsumer andThen(IntConsumer intConsumer, IntConsumer intConsumer2) {
        Objects.requireNonNull(intConsumer);
        Objects.requireNonNull(intConsumer2);
        return IntConsumers$$Lambda$1.lambdaFactory$(intConsumer, intConsumer2);
    }

    public static /* synthetic */ void lambda$andThen$129(IntConsumer intConsumer, IntConsumer intConsumer2, int i) {
        intConsumer.accept(i);
        intConsumer2.accept(i);
    }

    private IntConsumers() {
    }
}
