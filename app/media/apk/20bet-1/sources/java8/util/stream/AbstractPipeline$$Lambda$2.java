package java8.util.stream;

import java8.util.Spliterator;
import java8.util.function.Supplier;
/* loaded from: classes6.dex */
final /* synthetic */ class AbstractPipeline$$Lambda$2 implements Supplier {
    private final Spliterator arg$1;

    private AbstractPipeline$$Lambda$2(Spliterator spliterator) {
        this.arg$1 = spliterator;
    }

    public static Supplier lambdaFactory$(Spliterator spliterator) {
        return new AbstractPipeline$$Lambda$2(spliterator);
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return AbstractPipeline.lambda$wrapSpliterator$78(this.arg$1);
    }
}
