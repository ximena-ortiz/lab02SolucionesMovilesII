package a2;
/* loaded from: classes.dex */
public final class H1 implements J1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.protobuf.G f2764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ J0 f2765b;

    public H1(J0 j02, com.google.protobuf.G g3) {
        this.f2765b = j02;
        this.f2764a = g3;
    }

    @Override // a2.J1
    public final void a(P1 p12) {
        p12.f2856a.k(this.f2765b.f2779a.e(this.f2764a));
        p12.f2856a.flush();
    }
}
