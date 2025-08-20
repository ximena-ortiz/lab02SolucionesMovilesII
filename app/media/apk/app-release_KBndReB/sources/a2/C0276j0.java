package a2;

import java.util.Arrays;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
/* renamed from: a2.j0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0276j0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3188a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3189b;

    /* renamed from: c  reason: collision with root package name */
    public final F0.g f3190c;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r1.k() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0276j0(int r1, long r2, java.util.Set r4) {
        /*
            r0 = this;
            r0.<init>()
            r0.f3188a = r1
            r0.f3189b = r2
            int r1 = F0.g.f572c
            boolean r1 = r4 instanceof F0.g
            if (r1 == 0) goto L1b
            boolean r1 = r4 instanceof java.util.SortedSet
            if (r1 != 0) goto L1b
            r1 = r4
            F0.g r1 = (F0.g) r1
            boolean r2 = r1.k()
            if (r2 != 0) goto L1b
            goto L24
        L1b:
            java.lang.Object[] r1 = r4.toArray()
            int r2 = r1.length
            F0.g r1 = F0.g.m(r2, r1)
        L24:
            r0.f3190c = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.C0276j0.<init>(int, long, java.util.Set):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0276j0.class != obj.getClass()) {
            return false;
        }
        C0276j0 c0276j0 = (C0276j0) obj;
        if (this.f3188a == c0276j0.f3188a && this.f3189b == c0276j0.f3189b && AbstractC0822g.e(this.f3190c, c0276j0.f3190c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3188a), Long.valueOf(this.f3189b), this.f3190c});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.d("maxAttempts", String.valueOf(this.f3188a));
        X2.b("hedgingDelayNanos", this.f3189b);
        X2.a(this.f3190c, "nonFatalStatusCodes");
        return X2.toString();
    }
}
