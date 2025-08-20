package java8.util.function;
/* loaded from: classes6.dex */
public final class UnaryOperators {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Object lambda$identity$133(Object obj) {
        return obj;
    }

    public static <T> UnaryOperator<T> identity() {
        return UnaryOperators$$Lambda$1.lambdaFactory$();
    }

    private UnaryOperators() {
    }
}
