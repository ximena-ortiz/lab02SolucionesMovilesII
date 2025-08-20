package java8.util.stream;

import java.util.Map;
import java8.util.function.Function;
/* loaded from: classes6.dex */
public final /* synthetic */ class Collectors$$Lambda$65 implements Function {
    private final Function arg$1;

    private Collectors$$Lambda$65(Function function) {
        this.arg$1 = function;
    }

    public static Function lambdaFactory$(Function function) {
        return new Collectors$$Lambda$65(function);
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Collectors.lambda$groupingBy$57(this.arg$1, (Map) obj);
    }
}
