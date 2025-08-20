package B2;
/* loaded from: classes.dex */
public final class Q implements InterfaceC0005b0 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f103a;

    public Q(boolean z3) {
        this.f103a = z3;
    }

    @Override // B2.InterfaceC0005b0
    public final t0 c() {
        return null;
    }

    @Override // B2.InterfaceC0005b0
    public final boolean isActive() {
        return this.f103a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.f103a) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
