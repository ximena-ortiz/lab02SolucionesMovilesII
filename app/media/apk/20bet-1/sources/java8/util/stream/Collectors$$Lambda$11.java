package java8.util.stream;

import java.util.List;
import java8.util.function.Function;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$11 implements Function {
    private static final Collectors$$Lambda$11 instance = new Collectors$$Lambda$11();

    private Collectors$$Lambda$11() {
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$toUnmodifiableList$7((List) obj);
    }
}
