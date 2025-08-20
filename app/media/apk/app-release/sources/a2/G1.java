package a2;
/* loaded from: classes.dex */
public final class G1 implements J1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2758a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2759b;

    public /* synthetic */ G1(int i3, int i4) {
        this.f2758a = i4;
        this.f2759b = i3;
    }

    @Override // a2.J1
    public final void a(P1 p12) {
        switch (this.f2758a) {
            case 0:
                p12.f2856a.h(this.f2759b);
                return;
            case 1:
                p12.f2856a.a(this.f2759b);
                return;
            default:
                p12.f2856a.f(this.f2759b);
                return;
        }
    }
}
