package b2;

import C1.D;
import W0.C0136i;
import a2.AbstractC0251b;
import java.io.IOException;
import x0.AbstractC0832d;
/* renamed from: b2.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0366v {

    /* renamed from: b  reason: collision with root package name */
    public final int f3595b;

    /* renamed from: c  reason: collision with root package name */
    public int f3596c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public final InterfaceC0365u f3597e;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0136i f3599g;

    /* renamed from: a  reason: collision with root package name */
    public final L2.d f3594a = new Object();

    /* renamed from: f  reason: collision with root package name */
    public boolean f3598f = false;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, L2.d] */
    public C0366v(C0136i c0136i, int i3, int i4, InterfaceC0365u interfaceC0365u) {
        this.f3599g = c0136i;
        this.f3595b = i3;
        this.f3596c = i4;
        this.f3597e = interfaceC0365u;
    }

    public final int a(int i3) {
        if (i3 > 0 && com.google.android.gms.common.api.f.API_PRIORITY_OTHER - i3 < this.f3596c) {
            throw new IllegalArgumentException("Window size overflow for stream: " + this.f3595b);
        }
        int i4 = this.f3596c + i3;
        this.f3596c = i4;
        return i4;
    }

    public final void b(int i3, L2.d dVar, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        do {
            int min = Math.min(i3, ((C0348d) this.f3599g.f1860c).f3469b.f3454a.d);
            int i4 = -min;
            ((C0366v) this.f3599g.d).a(i4);
            a(i4);
            try {
                boolean z7 = false;
                if (dVar.f910b == min && z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ((C0348d) this.f3599g.f1860c).a(z4, this.f3595b, dVar, min);
                AbstractC0251b abstractC0251b = (AbstractC0251b) this.f3597e;
                synchronized (abstractC0251b.f3072b) {
                    AbstractC0832d.l("onStreamAllocated was not called, but it seems the stream is active", abstractC0251b.f3075f);
                    int i5 = abstractC0251b.f3074e;
                    if (i5 < 32768) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int i6 = i5 - min;
                    abstractC0251b.f3074e = i6;
                    if (i6 < 32768) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z5 && z6) {
                        z7 = true;
                    }
                }
                if (z7) {
                    abstractC0251b.f();
                }
                i3 -= min;
            } catch (IOException e3) {
                throw new RuntimeException(e3);
            }
        } while (i3 > 0);
    }

    public final void c(int i3, D d) {
        int i4 = this.f3596c;
        C0136i c0136i = this.f3599g;
        int min = Math.min(i3, Math.min(i4, ((C0366v) c0136i.d).f3596c));
        int i5 = 0;
        while (true) {
            L2.d dVar = this.f3594a;
            long j3 = dVar.f910b;
            if (j3 > 0 && min > 0) {
                if (min >= j3) {
                    int i6 = (int) j3;
                    i5 += i6;
                    b(i6, dVar, this.f3598f);
                } else {
                    i5 += min;
                    b(min, dVar, false);
                }
                d.f244a++;
                min = Math.min(i3 - i5, Math.min(this.f3596c, ((C0366v) c0136i.d).f3596c));
            } else {
                return;
            }
        }
    }
}
