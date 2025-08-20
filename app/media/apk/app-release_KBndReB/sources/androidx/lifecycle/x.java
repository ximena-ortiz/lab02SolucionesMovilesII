package androidx.lifecycle;
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a  reason: collision with root package name */
    public final z f3418a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3419b;

    /* renamed from: c  reason: collision with root package name */
    public int f3420c = -1;
    public final /* synthetic */ y d;

    public x(y yVar, z zVar) {
        this.d = yVar;
        this.f3418a = zVar;
    }

    public final void a(boolean z3) {
        int i3;
        boolean z4;
        boolean z5;
        if (z3 == this.f3419b) {
            return;
        }
        this.f3419b = z3;
        if (z3) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        y yVar = this.d;
        int i4 = yVar.f3424c;
        yVar.f3424c = i3 + i4;
        if (!yVar.d) {
            yVar.d = true;
            while (true) {
                try {
                    int i5 = yVar.f3424c;
                    if (i4 == i5) {
                        break;
                    }
                    if (i4 == 0 && i5 > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i4 > 0 && i5 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z4) {
                        yVar.e();
                    } else if (z5) {
                        yVar.f();
                    }
                    i4 = i5;
                } catch (Throwable th) {
                    yVar.d = false;
                    throw th;
                }
            }
            yVar.d = false;
        }
        if (this.f3419b) {
            yVar.c(this);
        }
    }

    public void b() {
    }

    public boolean c(r rVar) {
        return false;
    }

    public abstract boolean d();
}
