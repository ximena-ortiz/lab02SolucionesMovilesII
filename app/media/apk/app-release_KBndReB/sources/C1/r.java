package C1;
/* loaded from: classes.dex */
public final /* synthetic */ class r implements s.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f298a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f299b;

    public /* synthetic */ r(Object obj, int i3) {
        this.f298a = i3;
        this.f299b = obj;
    }

    @Override // s.a
    public final void accept(Object obj) {
        switch (this.f298a) {
            case 0:
                ((u) this.f299b).setWindowInfoListenerDisplayFeatures((N.k) obj);
                return;
            default:
                ((D2.p) ((D2.q) this.f299b)).c((N.k) obj);
                return;
        }
    }
}
