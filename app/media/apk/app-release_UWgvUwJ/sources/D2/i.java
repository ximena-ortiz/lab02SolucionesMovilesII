package D2;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final h f431a = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Type inference failed for: r0v2, types: [D2.n, l2.d] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r5v5, types: [u2.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(D2.q r4, N.i r5, n2.c r6) {
        /*
            boolean r0 = r6 instanceof D2.n
            if (r0 == 0) goto L13
            r0 = r6
            D2.n r0 = (D2.n) r0
            int r1 = r0.f437c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f437c = r1
            goto L18
        L13:
            D2.n r0 = new D2.n
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f436b
            m2.a r1 = m2.EnumC0635a.f5431a
            int r2 = r0.f437c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            u2.a r5 = r0.f435a
            x0.AbstractC0832d.B(r6)     // Catch: java.lang.Throwable -> L29
            goto L64
        L29:
            r4 = move-exception
            goto L6a
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            x0.AbstractC0832d.B(r6)
            l2.i r6 = r0.getContext()
            B2.B r2 = B2.B.f77b
            l2.g r6 = r6.get(r2)
            if (r6 != r4) goto L6e
            r0.f435a = r5     // Catch: java.lang.Throwable -> L29
            r0.f437c = r3     // Catch: java.lang.Throwable -> L29
            B2.l r6 = new B2.l     // Catch: java.lang.Throwable -> L29
            l2.d r0 = x0.AbstractC0832d.t(r0)     // Catch: java.lang.Throwable -> L29
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L29
            r6.s()     // Catch: java.lang.Throwable -> L29
            D2.o r0 = new D2.o     // Catch: java.lang.Throwable -> L29
            r2 = 0
            r0.<init>(r6, r2)     // Catch: java.lang.Throwable -> L29
            D2.p r4 = (D2.p) r4     // Catch: java.lang.Throwable -> L29
            r4.Q(r0)     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.r()     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L64
            return r1
        L64:
            r5.invoke()
            j2.i r4 = j2.i.f5311a
            return r4
        L6a:
            r5.invoke()
            throw r4
        L6e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.i.a(D2.q, N.i, n2.c):java.lang.Object");
    }
}
