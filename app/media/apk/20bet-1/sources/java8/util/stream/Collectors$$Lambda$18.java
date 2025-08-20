package java8.util.stream;

import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$18 implements Function {
    private static final Collectors$$Lambda$18 instance = new Collectors$$Lambda$18();

    private Collectors$$Lambda$18() {
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return ((StringBuilder) obj).toString();
    }
}
