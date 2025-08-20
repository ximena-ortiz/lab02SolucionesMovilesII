package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* renamed from: B2.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0022m extends C0029u {

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f152c = AtomicIntegerFieldUpdater.newUpdater(C0022m.class, "_resumed");
    private volatile int _resumed;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0022m(B2.C0021l r3, java.lang.Throwable r4, boolean r5) {
        /*
            r2 = this;
            if (r4 != 0) goto L1a
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Continuation "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " was cancelled normally"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
        L1a:
            r2.<init>(r4, r5)
            r3 = 0
            r2._resumed = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.C0022m.<init>(B2.l, java.lang.Throwable, boolean):void");
    }
}
