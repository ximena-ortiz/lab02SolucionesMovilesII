package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$36 implements Function {
    private static final Collectors$$Lambda$36 instance = new Collectors$$Lambda$36();

    private Collectors$$Lambda$36() {
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$summingLong$27((long[]) obj);
    }
}
