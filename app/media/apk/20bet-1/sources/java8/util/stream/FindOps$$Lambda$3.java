package java8.util.stream;

import java8.util.OptionalLong;
import java8.util.function.Predicate;
/* loaded from: classes6.dex */
final /* synthetic */ class FindOps$$Lambda$3 implements Predicate {
    private static final FindOps$$Lambda$3 instance = new FindOps$$Lambda$3();

    private FindOps$$Lambda$3() {
    }

    @Override // java8.util.function.Predicate
    public boolean test(Object obj) {
        return ((OptionalLong) obj).isPresent();
    }
}
