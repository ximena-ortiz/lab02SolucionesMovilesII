package java8.util.stream;

import java8.util.OptionalDouble;
import java8.util.function.Predicate;
/* loaded from: classes6.dex */
final /* synthetic */ class FindOps$$Lambda$4 implements Predicate {
    private static final FindOps$$Lambda$4 instance = new FindOps$$Lambda$4();

    private FindOps$$Lambda$4() {
    }

    @Override // java8.util.function.Predicate
    public boolean test(Object obj) {
        return ((OptionalDouble) obj).isPresent();
    }
}
