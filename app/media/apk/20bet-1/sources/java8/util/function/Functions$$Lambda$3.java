package java8.util.function;
/* loaded from: classes6.dex */
public final /* synthetic */ class Functions$$Lambda$3 implements Function {
    private static final Functions$$Lambda$3 instance = new Functions$$Lambda$3();

    private Functions$$Lambda$3() {
    }

    public static Function lambdaFactory$() {
        return instance;
    }

    @Override // java8.util.function.Function
    public Object apply(Object obj) {
        return Functions.lambda$identity$136(obj);
    }
}
