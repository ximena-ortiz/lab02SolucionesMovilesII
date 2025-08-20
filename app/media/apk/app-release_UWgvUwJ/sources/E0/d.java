package E0;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f488a;

    /* renamed from: b  reason: collision with root package name */
    public final String f489b;

    public d(String str, int i3) {
        this.f488a = i3;
        switch (i3) {
            case 1:
                this.f489b = str;
                return;
            default:
                str.getClass();
                this.f489b = str;
                return;
        }
    }

    public String toString() {
        switch (this.f488a) {
            case 1:
                return "<" + this.f489b + '>';
            default:
                return super.toString();
        }
    }
}
