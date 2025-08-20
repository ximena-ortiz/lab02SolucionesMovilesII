package java8.util.stream;

import java8.util.function.BinaryOperator;
/* loaded from: classes6.dex */
final /* synthetic */ class Collectors$$Lambda$8 implements BinaryOperator {
    private static final Collectors$$Lambda$8 instance = new Collectors$$Lambda$8();

    private Collectors$$Lambda$8() {
    }

    public static BinaryOperator lambdaFactory$() {
        return instance;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: java8.util.stream.Collectors.lambda$toCollection$4(java.util.Collection, java.util.Collection):java.util.Collection
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.NullPointerException
        */
    @Override // java8.util.function.BiFunction
    public java.lang.Object apply(java.lang.Object r1, java.lang.Object r2) {
        /*
            r0 = this;
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Collection r1 = java8.util.stream.Collectors.lambda$toCollection$4(r1, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java8.util.stream.Collectors$$Lambda$8.apply(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
