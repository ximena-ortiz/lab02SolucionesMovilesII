package java8.util;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;
import java8.util.Maps;
/* loaded from: classes6.dex */
final /* synthetic */ class Maps$Entry$$Lambda$4 implements Comparator, Serializable {
    private final Comparator arg$1;

    private Maps$Entry$$Lambda$4(Comparator comparator) {
        this.arg$1 = comparator;
    }

    public static Comparator lambdaFactory$(Comparator comparator) {
        return new Maps$Entry$$Lambda$4(comparator);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Maps.Entry.lambda$comparingByValue$827a17d5$1(this.arg$1, (Map.Entry) obj, (Map.Entry) obj2);
    }
}
