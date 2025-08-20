package B2;

import l2.InterfaceC0625d;
/* loaded from: classes.dex */
public final class n0 extends n2.g implements u2.p {

    /* renamed from: b  reason: collision with root package name */
    public t0 f157b;

    /* renamed from: c  reason: collision with root package name */
    public G2.k f158c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public /* synthetic */ Object f159e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r0 f160f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var, InterfaceC0625d interfaceC0625d) {
        super(interfaceC0625d);
        this.f160f = r0Var;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        n0 n0Var = new n0(this.f160f, interfaceC0625d);
        n0Var.f159e = obj;
        return n0Var;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        return ((n0) create((z2.c) obj, (InterfaceC0625d) obj2)).invokeSuspend(j2.i.f5311a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0062 -> B:25:0x0077). Please submit an issue!!! */
    @Override // n2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            m2.a r0 = m2.EnumC0635a.f5431a
            int r1 = r6.d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            G2.k r1 = r6.f158c
            B2.t0 r3 = r6.f157b
            java.lang.Object r4 = r6.f159e
            z2.c r4 = (z2.c) r4
            x0.AbstractC0832d.B(r7)
            goto L77
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L20:
            x0.AbstractC0832d.B(r7)
            goto L7c
        L24:
            x0.AbstractC0832d.B(r7)
            java.lang.Object r7 = r6.f159e
            z2.c r7 = (z2.c) r7
            B2.r0 r1 = r6.f160f
            java.lang.Object r1 = r1.w()
            boolean r4 = r1 instanceof B2.C0025p
            if (r4 == 0) goto L3f
            B2.p r1 = (B2.C0025p) r1
            B2.q r1 = r1.f162e
            r6.d = r3
            r7.d(r1, r6)
            return r0
        L3f:
            boolean r3 = r1 instanceof B2.InterfaceC0005b0
            if (r3 == 0) goto L7c
            B2.b0 r1 = (B2.InterfaceC0005b0) r1
            B2.t0 r1 = r1.c()
            if (r1 == 0) goto L7c
            java.lang.Object r3 = r1.f()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            kotlin.jvm.internal.i.c(r3, r4)
            G2.k r3 = (G2.k) r3
            r4 = r7
            r5 = r3
            r3 = r1
            r1 = r5
        L5a:
            boolean r7 = r1.equals(r3)
            if (r7 != 0) goto L7c
            boolean r7 = r1 instanceof B2.C0025p
            if (r7 == 0) goto L77
            r7 = r1
            B2.p r7 = (B2.C0025p) r7
            r6.f159e = r4
            r6.f157b = r3
            r6.f158c = r1
            r6.d = r2
            B2.q r7 = r7.f162e
            r4.d(r7, r6)
            m2.a r7 = m2.EnumC0635a.f5431a
            return r0
        L77:
            G2.k r1 = r1.g()
            goto L5a
        L7c:
            j2.i r7 = j2.i.f5311a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.n0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
