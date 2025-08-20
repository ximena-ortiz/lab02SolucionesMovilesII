package java8.util.stream;

import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$17 implements BinaryOperator {
    private static final Collectors$$Lambda$17 instance = new Collectors$$Lambda$17();

    private Collectors$$Lambda$17() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: java8.util.stream.Collectors.lambda$joining$11(java.lang.StringBuilder, java.lang.StringBuilder):java.lang.StringBuilder
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.NullPointerException
        */
    @Override // java8.util.function.BiFunction
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
        /*
            r0 = this;
            java.lang.StringBuilder r1 = (java.lang.StringBuilder) r1
            java.lang.StringBuilder r2 = (java.lang.StringBuilder) r2
            java.lang.StringBuilder r1 = java8.util.stream.Collectors.lambda$joining$11(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java8.util.stream.Collectors$$Lambda$17.apply(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
