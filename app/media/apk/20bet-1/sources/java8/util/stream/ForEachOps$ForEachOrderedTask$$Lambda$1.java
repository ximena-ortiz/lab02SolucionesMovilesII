package java8.util.stream;

import java8.util.function.IntFunction;
import java8.util.stream.ForEachOps;
/* loaded from: classes6.dex */
final /* synthetic */ class ForEachOps$ForEachOrderedTask$$Lambda$1 implements IntFunction {
    private static final ForEachOps$ForEachOrderedTask$$Lambda$1 instance = new ForEachOps$ForEachOrderedTask$$Lambda$1();

    private ForEachOps$ForEachOrderedTask$$Lambda$1() {
    }

    @Override // java8.util.function.IntFunction
    public Object apply(int i) {
        return ForEachOps.ForEachOrderedTask.lambda$doCompute$80(i);
    }
}
