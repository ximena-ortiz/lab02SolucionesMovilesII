package F2;

import B2.C;
import j2.i;
import l2.InterfaceC0625d;
import n2.h;
import u2.p;
/* loaded from: classes.dex */
public final class c extends h implements p {

    /* renamed from: a  reason: collision with root package name */
    public int f599a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f600b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ E2.d f601c;
    public final /* synthetic */ E2.b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(E2.d dVar, E2.b bVar, InterfaceC0625d interfaceC0625d) {
        super(2, interfaceC0625d);
        this.f601c = dVar;
        this.d = bVar;
    }

    @Override // n2.a
    public final InterfaceC0625d create(Object obj, InterfaceC0625d interfaceC0625d) {
        c cVar = new c(this.f601c, this.d, interfaceC0625d);
        cVar.f600b = obj;
        return cVar;
    }

    @Override // u2.p
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((C) obj, (InterfaceC0625d) obj2)).invokeSuspend(i.f5311a);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3 A[RETURN] */
    @Override // n2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            m2.a r0 = m2.EnumC0635a.f5431a
            int r1 = r9.f599a
            j2.i r2 = j2.i.f5311a
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            x0.AbstractC0832d.B(r10)
            goto La4
        L10:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L18:
            x0.AbstractC0832d.B(r10)
            java.lang.Object r10 = r9.f600b
            B2.C r10 = (B2.C) r10
            E2.b r1 = r9.d
            int r4 = r1.f531b
            r5 = -3
            r6 = -2
            if (r4 != r5) goto L28
            r4 = r6
        L28:
            F2.d r5 = new F2.d
            r7 = 0
            r5.<init>(r1, r7)
            int r8 = r1.f532c
            if (r4 == r6) goto L71
            r6 = -1
            if (r4 == r6) goto L60
            if (r4 == 0) goto L51
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r6) goto L4a
            if (r8 != r3) goto L44
            D2.b r6 = new D2.b
            r6.<init>(r4, r7)
            goto L86
        L44:
            D2.m r6 = new D2.m
            r6.<init>(r4, r8, r7)
            goto L86
        L4a:
            D2.b r4 = new D2.b
            r4.<init>(r6, r7)
        L4f:
            r6 = r4
            goto L86
        L51:
            if (r8 != r3) goto L5a
            D2.b r4 = new D2.b
            r6 = 0
            r4.<init>(r6, r7)
            goto L4f
        L5a:
            D2.m r4 = new D2.m
            r4.<init>(r3, r8, r7)
            goto L4f
        L60:
            if (r8 != r3) goto L69
            D2.m r6 = new D2.m
            r4 = 2
            r6.<init>(r3, r4, r7)
            goto L86
        L69:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CONFLATED capacity cannot be used with non-default onBufferOverflow"
            r10.<init>(r0)
            throw r10
        L71:
            if (r8 != r3) goto L80
            D2.b r4 = new D2.b
            D2.e r6 = D2.f.f429g
            r6.getClass()
            int r6 = D2.e.f428b
            r4.<init>(r6, r7)
            goto L4f
        L80:
            D2.m r4 = new D2.m
            r4.<init>(r3, r8, r7)
            goto L4f
        L86:
            l2.i r1 = r1.f530a
            l2.i r10 = B2.E.q(r10, r1)
            D2.p r1 = new D2.p
            r1.<init>(r10, r6)
            r10 = 3
            r1.P(r10, r1, r5)
            r9.f599a = r3
            E2.d r10 = r9.f601c
            java.lang.Object r10 = E2.h.a(r10, r1, r3, r9)
            if (r10 != r0) goto La0
            goto La1
        La0:
            r10 = r2
        La1:
            if (r10 != r0) goto La4
            return r0
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: F2.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
