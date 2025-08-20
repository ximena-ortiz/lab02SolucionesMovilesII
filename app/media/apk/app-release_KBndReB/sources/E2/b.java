package E2;

import B2.E;
import N.j;
import java.util.ArrayList;
import k2.AbstractC0604g;
import l2.C0631j;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0630i f530a;

    /* renamed from: b  reason: collision with root package name */
    public final int f531b;

    /* renamed from: c  reason: collision with root package name */
    public final int f532c;
    public final j d;

    /* renamed from: g  reason: collision with root package name */
    public final j f533g;

    public b(j jVar, InterfaceC0630i interfaceC0630i, int i3, int i4) {
        this.f530a = interfaceC0630i;
        this.f531b = i3;
        this.f532c = i4;
        this.d = jVar;
        this.f533g = jVar;
    }

    @Override // E2.c
    public Object a(d dVar, InterfaceC0625d interfaceC0625d) {
        Object e3 = E.e(new F2.c(dVar, this, null), interfaceC0625d);
        if (e3 != EnumC0635a.f5431a) {
            return j2.i.f5311a;
        }
        return e3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(D2.q r6, l2.InterfaceC0625d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof E2.a
            if (r0 == 0) goto L13
            r0 = r7
            E2.a r0 = (E2.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L1a
        L13:
            E2.a r0 = new E2.a
            n2.c r7 = (n2.c) r7
            r0.<init>(r5, r7)
        L1a:
            java.lang.Object r7 = r0.f528b
            m2.a r1 = m2.EnumC0635a.f5431a
            int r2 = r0.d
            j2.i r3 = j2.i.f5311a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            D2.q r6 = r0.f527a
            x0.AbstractC0832d.B(r7)
            goto L49
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            x0.AbstractC0832d.B(r7)
            r0.f527a = r6
            r0.d = r4
            N.j r7 = r5.d
            java.lang.Object r7 = r7.invoke(r6, r0)
            if (r7 != r1) goto L45
            goto L46
        L45:
            r7 = r3
        L46:
            if (r7 != r1) goto L49
            return r1
        L49:
            D2.p r6 = (D2.p) r6
            D2.b r6 = r6.d
            boolean r6 = r6.o()
            if (r6 == 0) goto L54
            return r3
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.b.b(D2.q, l2.d):java.lang.Object");
    }

    public final String c() {
        String str;
        ArrayList arrayList = new ArrayList(4);
        C0631j c0631j = C0631j.f5426a;
        InterfaceC0630i interfaceC0630i = this.f530a;
        if (interfaceC0630i != c0631j) {
            arrayList.add("context=" + interfaceC0630i);
        }
        int i3 = this.f531b;
        if (i3 != -3) {
            arrayList.add("capacity=" + i3);
        }
        int i4 = this.f532c;
        if (i4 != 1) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        str = "null";
                    } else {
                        str = "DROP_LATEST";
                    }
                } else {
                    str = "DROP_OLDEST";
                }
            } else {
                str = "SUSPEND";
            }
            arrayList.add("onBufferOverflow=".concat(str));
        }
        return getClass().getSimpleName() + '[' + AbstractC0604g.U(arrayList, ", ", null, null, null, 62) + ']';
    }

    public final String toString() {
        return "block[" + this.d + "] -> " + c();
    }
}
