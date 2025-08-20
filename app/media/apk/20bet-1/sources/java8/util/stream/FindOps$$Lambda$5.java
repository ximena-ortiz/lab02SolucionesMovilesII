package java8.util.stream;

import java8.util.function.Supplier;
import java8.util.stream.FindOps;
/* loaded from: classes6.dex */
final /* synthetic */ class FindOps$$Lambda$5 implements Supplier {
    private static final FindOps$$Lambda$5 instance = new FindOps$$Lambda$5();

    private FindOps$$Lambda$5() {
    }

    @Override // java8.util.function.Supplier
    public Object get() {
        return new FindOps.FindSink.OfRef();
    }
}
