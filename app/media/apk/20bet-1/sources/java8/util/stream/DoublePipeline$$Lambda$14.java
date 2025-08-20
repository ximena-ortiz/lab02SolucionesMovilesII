package java8.util.stream;

import java8.util.function.BiConsumer;
import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
public final /* synthetic */ class DoublePipeline$$Lambda$14 implements BinaryOperator {
    private final BiConsumer arg$1;

    private DoublePipeline$$Lambda$14(BiConsumer biConsumer) {
        this.arg$1 = biConsumer;
    }

    public static BinaryOperator lambdaFactory$(BiConsumer biConsumer) {
        return new DoublePipeline$$Lambda$14(biConsumer);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: java8.util.stream.DoublePipeline.lambda$collect$88(java8.util.function.BiConsumer, java.lang.Object, java.lang.Object):java.lang.Object
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.NullPointerException
        */
    @Override // java8.util.function.BiFunction
    public java.lang.Object apply(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            java8.util.function.BiConsumer r0 = r1.arg$1
            java.lang.Object r2 = java8.util.stream.DoublePipeline.lambda$collect$88(r0, r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: java8.util.stream.DoublePipeline$$Lambda$14.apply(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
