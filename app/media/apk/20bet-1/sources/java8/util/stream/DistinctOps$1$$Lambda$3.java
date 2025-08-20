package java8.util.stream;

import java.util.LinkedHashSet;
import java8.util.function.BiConsumer;
/* loaded from: classes6.dex */
final /* synthetic */ class DistinctOps$1$$Lambda$3 implements BiConsumer {
    private static final DistinctOps$1$$Lambda$3 instance = new DistinctOps$1$$Lambda$3();

    private DistinctOps$1$$Lambda$3() {
    }

    @Override // java8.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        ((LinkedHashSet) obj).addAll((LinkedHashSet) obj2);
    }
}
