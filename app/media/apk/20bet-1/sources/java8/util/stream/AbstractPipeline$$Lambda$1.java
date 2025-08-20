package java8.util.stream;

import java8.util.Spliterator;
import java8.util.function.Supplier;
/* loaded from: classes6.dex */
public final /* synthetic */ class AbstractPipeline$$Lambda$1 implements Supplier {
    private final AbstractPipeline arg$1;

    private AbstractPipeline$$Lambda$1(AbstractPipeline abstractPipeline) {
        this.arg$1 = abstractPipeline;
    }

    public static Supplier lambdaFactory$(AbstractPipeline abstractPipeline) {
        return new AbstractPipeline$$Lambda$1(abstractPipeline);
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        Spliterator sourceSpliterator;
        sourceSpliterator = this.arg$1.sourceSpliterator(0);
        return sourceSpliterator;
    }
}
