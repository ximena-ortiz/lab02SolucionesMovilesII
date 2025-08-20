package java8.util;

import java.io.Serializable;
import java.util.Comparator;
import java8.util.function.Function;
/* loaded from: classes6.dex */
public final /* synthetic */ class Comparators$$Lambda$1 implements Comparator, Serializable {
    private final Comparator arg$1;
    private final Function arg$2;

    private Comparators$$Lambda$1(Comparator comparator, Function function) {
        this.arg$1 = comparator;
        this.arg$2 = function;
    }

    public static Comparator lambdaFactory$(Comparator comparator, Function function) {
        return new Comparators$$Lambda$1(comparator, function);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int compare;
        compare = this.arg$1.compare(r1.apply(obj), this.arg$2.apply(obj2));
        return compare;
    }
}
