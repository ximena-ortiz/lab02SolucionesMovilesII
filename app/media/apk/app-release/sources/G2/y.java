package G2;

import B2.U;
import B2.V;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* loaded from: classes.dex */
public class y {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f678b = AtomicIntegerFieldUpdater.newUpdater(y.class, "_size");
    private volatile int _size;

    /* renamed from: a  reason: collision with root package name */
    public U[] f679a;

    public final void a(U u) {
        u.e((V) this);
        U[] uArr = this.f679a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f678b;
        if (uArr == null) {
            uArr = new U[4];
            this.f679a = uArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= uArr.length) {
            Object[] copyOf = Arrays.copyOf(uArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.i.d(copyOf, "copyOf(this, newSize)");
            uArr = (U[]) copyOf;
            this.f679a = uArr;
        }
        int i3 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i3 + 1);
        uArr[i3] = u;
        u.f107b = i3;
        e(i3);
    }

    public final U b() {
        U u;
        synchronized (this) {
            U[] uArr = this.f679a;
            if (uArr != null) {
                u = uArr[0];
            } else {
                u = null;
            }
        }
        return u;
    }

    public final void c(U u) {
        synchronized (this) {
            if (u.c() != null) {
                d(u.f107b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0060, code lost:
        if (r6.compareTo(r7) < 0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final B2.U d(int r9) {
        /*
            r8 = this;
            B2.U[] r0 = r8.f679a
            kotlin.jvm.internal.i.b(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = G2.y.f678b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.f(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            kotlin.jvm.internal.i.b(r4)
            r5 = r0[r2]
            kotlin.jvm.internal.i.b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.f(r9, r2)
            r8.e(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            B2.U[] r5 = r8.f679a
            kotlin.jvm.internal.i.b(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            kotlin.jvm.internal.i.b(r6)
            r7 = r5[r4]
            kotlin.jvm.internal.i.b(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            kotlin.jvm.internal.i.b(r4)
            r5 = r5[r2]
            kotlin.jvm.internal.i.b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.f(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            kotlin.jvm.internal.i.b(r9)
            r2 = 0
            r9.e(r2)
            r9.f107b = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: G2.y.d(int):B2.U");
    }

    public final void e(int i3) {
        while (i3 > 0) {
            U[] uArr = this.f679a;
            kotlin.jvm.internal.i.b(uArr);
            int i4 = (i3 - 1) / 2;
            U u = uArr[i4];
            kotlin.jvm.internal.i.b(u);
            U u3 = uArr[i3];
            kotlin.jvm.internal.i.b(u3);
            if (u.compareTo(u3) <= 0) {
                return;
            }
            f(i3, i4);
            i3 = i4;
        }
    }

    public final void f(int i3, int i4) {
        U[] uArr = this.f679a;
        kotlin.jvm.internal.i.b(uArr);
        U u = uArr[i4];
        kotlin.jvm.internal.i.b(u);
        U u3 = uArr[i3];
        kotlin.jvm.internal.i.b(u3);
        uArr[i3] = u;
        uArr[i4] = u3;
        u.f107b = i3;
        u3.f107b = i4;
    }
}
