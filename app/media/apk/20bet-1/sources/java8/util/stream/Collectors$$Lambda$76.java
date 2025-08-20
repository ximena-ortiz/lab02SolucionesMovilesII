package java8.util.stream;

import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$76 implements BinaryOperator {
    private static final Collectors$$Lambda$76 instance = new Collectors$$Lambda$76();

    private Collectors$$Lambda$76() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: java8.util.stream.Collectors.lambda$summarizingInt$71(java8.util.IntSummaryStatistics, java8.util.IntSummaryStatistics):java8.util.IntSummaryStatistics
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.NullPointerException
        */
    @Override // java8.util.function.BiFunction
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
        /*
            r0 = this;
            java8.util.IntSummaryStatistics r1 = (java8.util.IntSummaryStatistics) r1
            java8.util.IntSummaryStatistics r2 = (java8.util.IntSummaryStatistics) r2
            java8.util.IntSummaryStatistics r1 = java8.util.stream.Collectors.lambda$summarizingInt$71(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java8.util.stream.Collectors$$Lambda$76.apply(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
