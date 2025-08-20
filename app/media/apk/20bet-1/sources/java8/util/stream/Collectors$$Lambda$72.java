package java8.util.stream;

import java8.util.function.Function;
import java8.util.stream.Collectors;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$72 implements Function {
    private final Collector arg$1;

    private Collectors$$Lambda$72(Collector collector) {
        this.arg$1 = collector;
    }

    public static Function lambdaFactory$(Collector collector) {
        return new Collectors$$Lambda$72(collector);
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$partitioningBy$67(this.arg$1, (Collectors.Partition) obj);
    }
}
