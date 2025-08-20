package a2;

import b2.C0353i;
import i2.AbstractC0582b;
import i2.C0581a;
import q1.C0725c;
import x0.AbstractC0832d;
/* renamed from: a2.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0260e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3104a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3105b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3106c;

    public /* synthetic */ RunnableC0260e(Object obj, int i3, int i4) {
        this.f3104a = i4;
        this.f3106c = obj;
        this.f3105b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.f3104a) {
            case 0:
                C0353i c0353i = (C0353i) this.f3106c;
                try {
                    AbstractC0582b.c();
                    C0581a c0581a = AbstractC0582b.f4952a;
                    c0581a.getClass();
                    C0262e1 c0262e1 = c0353i.f3071a;
                    int i3 = this.f3105b;
                    c0262e1.getClass();
                    if (i3 > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AbstractC0832d.d("numMessages must be > 0", z3);
                    if (!c0262e1.d()) {
                        c0262e1.f3118o += i3;
                        c0262e1.a();
                    }
                    c0581a.getClass();
                    return;
                } catch (Throwable th) {
                    c0353i.n(th);
                    return;
                }
            case 1:
                ((Q0) this.f3106c).f2866f.c(this.f3105b);
                return;
            case 2:
                ((com.google.android.gms.common.api.internal.G) this.f3106c).i(this.f3105b);
                return;
            default:
                try {
                    Thread.sleep((long) ((Math.random() * 500.0d) + 500.0d));
                } catch (InterruptedException unused) {
                }
                ((C0725c) this.f3106c).g(this.f3105b);
                return;
        }
    }
}
