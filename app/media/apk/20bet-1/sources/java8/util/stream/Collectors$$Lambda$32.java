package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$32 implements Function {
    private static final Collectors$$Lambda$32 instance = new Collectors$$Lambda$32();

    private Collectors$$Lambda$32() {
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$summingInt$23((int[]) obj);
    }
}
