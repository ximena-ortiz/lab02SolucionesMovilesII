package java8.util.stream;

import java8.util.function.DoublePredicate;
import java8.util.function.Supplier;
import java8.util.stream.MatchOps;
/* loaded from: classes6.dex */
public final /* synthetic */ class MatchOps$$Lambda$4 implements Supplier {
    private final MatchOps.MatchKind arg$1;
    private final DoublePredicate arg$2;

    private MatchOps$$Lambda$4(MatchOps.MatchKind matchKind, DoublePredicate doublePredicate) {
        this.arg$1 = matchKind;
        this.arg$2 = doublePredicate;
    }

    public static Supplier lambdaFactory$(MatchOps.MatchKind matchKind, DoublePredicate doublePredicate) {
        return new MatchOps$$Lambda$4(matchKind, doublePredicate);
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return MatchOps.lambda$makeDouble$118(this.arg$1, this.arg$2);
    }
}
