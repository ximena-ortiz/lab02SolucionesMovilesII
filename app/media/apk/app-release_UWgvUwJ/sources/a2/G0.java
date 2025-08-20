package a2;

import Y1.EnumC0207l;
/* loaded from: classes.dex */
public final class G0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2756a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ U0 f2757b;

    public /* synthetic */ G0(U0 u02, int i3) {
        this.f2756a = i3;
        this.f2757b = u02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2756a) {
            case 0:
                this.f2757b.B(true);
                return;
            case 1:
                U0 u02 = this.f2757b;
                if (!u02.f2927J.get() && u02.f2918A != null) {
                    u02.B(false);
                    U0.y(u02);
                    return;
                }
                return;
            case 2:
                this.f2757b.C();
                if (this.f2757b.f2919B != null) {
                    this.f2757b.f2919B.getClass();
                }
                M0 m0 = this.f2757b.f2918A;
                if (m0 != null) {
                    ((Y1.N) m0.d.f882c).e();
                    return;
                }
                return;
            case 3:
                U0 u03 = this.f2757b;
                u03.f2934R.l(2, "Entering SHUTDOWN state");
                u03.u.b(EnumC0207l.f2501e);
                return;
            case 4:
                U0 u04 = this.f2757b;
                if (!u04.f2928K) {
                    u04.f2928K = true;
                    U0.z(u04);
                    return;
                }
                return;
            default:
                U0 u05 = this.f2757b;
                if (u05.f2918A != null) {
                    U0.y(u05);
                    return;
                }
                return;
        }
    }
}
