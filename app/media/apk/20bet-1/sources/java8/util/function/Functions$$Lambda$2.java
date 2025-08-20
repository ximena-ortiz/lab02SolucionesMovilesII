package java8.util.function;
/* loaded from: classes6.dex */
public final /* synthetic */ class Functions$$Lambda$2 implements Function {
    private final Function arg$1;
    private final Function arg$2;

    private Functions$$Lambda$2(Function function, Function function2) {
        this.arg$1 = function;
        this.arg$2 = function2;
    }

    public static Function lambdaFactory$(Function function, Function function2) {
        return new Functions$$Lambda$2(function, function2);
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        Object apply;
        apply = this.arg$1.apply(this.arg$2.apply(obj));
        return apply;
    }
}
