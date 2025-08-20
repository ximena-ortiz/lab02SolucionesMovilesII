package d1;
/* renamed from: d1.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0519k {
    public static final C0519k d = new C0519k(null, null, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f4661a;

    /* renamed from: b  reason: collision with root package name */
    public final C0519k f4662b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4663c;

    public C0519k(C0519k c0519k, String str, int i3) {
        this.f4662b = c0519k;
        this.f4663c = str;
        this.f4661a = i3;
    }

    public final String toString() {
        int i3 = this.f4661a;
        if (i3 == 0) {
            return "";
        }
        String str = this.f4663c;
        if (i3 == 1) {
            return str;
        }
        return this.f4662b.toString() + "." + str;
    }
}
