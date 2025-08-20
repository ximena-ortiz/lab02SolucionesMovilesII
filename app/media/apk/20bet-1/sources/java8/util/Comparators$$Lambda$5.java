package java8.util;

import java.io.Serializable;
import java.util.Comparator;
import java8.util.function.ToDoubleFunction;
/* loaded from: classes6.dex */
public final /* synthetic */ class Comparators$$Lambda$5 implements Comparator, Serializable {
    private final ToDoubleFunction arg$1;

    private Comparators$$Lambda$5(ToDoubleFunction toDoubleFunction) {
        this.arg$1 = toDoubleFunction;
    }

    public static Comparator lambdaFactory$(ToDoubleFunction toDoubleFunction) {
        return new Comparators$$Lambda$5(toDoubleFunction);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int compare;
        compare = Double.compare(r0.applyAsDouble(obj), this.arg$1.applyAsDouble(obj2));
        return compare;
    }
}
