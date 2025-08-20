package java8.util.function;
/* loaded from: classes6.dex */
final /* synthetic */ class DoublePredicates$$Lambda$1 implements DoublePredicate {
    private final DoublePredicate arg$1;
    private final DoublePredicate arg$2;

    private DoublePredicates$$Lambda$1(DoublePredicate doublePredicate, DoublePredicate doublePredicate2) {
        this.arg$1 = doublePredicate;
        this.arg$2 = doublePredicate2;
    }

    public static DoublePredicate lambdaFactory$(DoublePredicate doublePredicate, DoublePredicate doublePredicate2) {
        return new DoublePredicates$$Lambda$1(doublePredicate, doublePredicate2);
    }

    @Override // java8.util.function.DoublePredicate
    public boolean test(double d) {
        return DoublePredicates.lambda$and$157(this.arg$1, this.arg$2, d);
    }
}
