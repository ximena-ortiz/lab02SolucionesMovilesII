package a2;

import java.util.Arrays;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class R1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2881a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2882b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2883c;
    public final double d;

    /* renamed from: e  reason: collision with root package name */
    public final Long f2884e;

    /* renamed from: f  reason: collision with root package name */
    public final F0.g f2885f;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
        if (r1.k() == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public R1(int r1, long r2, long r4, double r6, java.lang.Long r8, java.util.Set r9) {
        /*
            r0 = this;
            r0.<init>()
            r0.f2881a = r1
            r0.f2882b = r2
            r0.f2883c = r4
            r0.d = r6
            r0.f2884e = r8
            int r1 = F0.g.f572c
            boolean r1 = r9 instanceof F0.g
            if (r1 == 0) goto L21
            boolean r1 = r9 instanceof java.util.SortedSet
            if (r1 != 0) goto L21
            r1 = r9
            F0.g r1 = (F0.g) r1
            boolean r2 = r1.k()
            if (r2 != 0) goto L21
            goto L2a
        L21:
            java.lang.Object[] r1 = r9.toArray()
            int r2 = r1.length
            F0.g r1 = F0.g.m(r2, r1)
        L2a:
            r0.f2885f = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.R1.<init>(int, long, long, double, java.lang.Long, java.util.Set):void");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof R1)) {
            return false;
        }
        R1 r12 = (R1) obj;
        if (this.f2881a != r12.f2881a || this.f2882b != r12.f2882b || this.f2883c != r12.f2883c || Double.compare(this.d, r12.d) != 0 || !AbstractC0822g.e(this.f2884e, r12.f2884e) || !AbstractC0822g.e(this.f2885f, r12.f2885f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2881a), Long.valueOf(this.f2882b), Long.valueOf(this.f2883c), Double.valueOf(this.d), this.f2884e, this.f2885f});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.d("maxAttempts", String.valueOf(this.f2881a));
        X2.b("initialBackoffNanos", this.f2882b);
        X2.b("maxBackoffNanos", this.f2883c);
        X2.d("backoffMultiplier", String.valueOf(this.d));
        X2.a(this.f2884e, "perAttemptRecvTimeoutNanos");
        X2.a(this.f2885f, "retryableStatusCodes");
        return X2.toString();
    }
}
