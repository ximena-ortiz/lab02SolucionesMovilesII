package a2;

import java.util.Random;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a  reason: collision with root package name */
    public Random f3050a;

    /* renamed from: b  reason: collision with root package name */
    public long f3051b;

    /* renamed from: c  reason: collision with root package name */
    public double f3052c;
    public double d;

    /* renamed from: e  reason: collision with root package name */
    public long f3053e;

    public final long a() {
        boolean z3;
        long j3 = this.f3053e;
        double d = j3;
        this.f3053e = Math.min((long) (this.f3052c * d), this.f3051b);
        double d3 = this.d;
        double d4 = (-d3) * d;
        double d5 = d3 * d;
        if (d5 >= d4) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.e(z3);
        return j3 + ((long) ((this.f3050a.nextDouble() * (d5 - d4)) + d4));
    }
}
