package h2;

import Y1.EnumC0207l;
import Y1.L;
import a2.C0309u1;
import a2.H0;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final j f4842a;

    /* renamed from: b  reason: collision with root package name */
    public final e f4843b;

    /* renamed from: c  reason: collision with root package name */
    public final C0309u1 f4844c;
    public EnumC0207l d;

    /* renamed from: e  reason: collision with root package name */
    public L f4845e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4846f = false;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ x f4847g;

    public i(x xVar, j jVar, C0309u1 c0309u1, H0 h02) {
        this.f4847g = xVar;
        this.f4842a = jVar;
        this.f4844c = c0309u1;
        this.f4845e = h02;
        e eVar = new e(new h(this, 1));
        this.f4843b = eVar;
        this.d = EnumC0207l.f2498a;
        eVar.i(c0309u1);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address = ");
        sb.append(this.f4842a);
        sb.append(", state = ");
        sb.append(this.d);
        sb.append(", picker type: ");
        sb.append(this.f4845e.getClass());
        sb.append(", lb: ");
        sb.append(this.f4843b.g().getClass());
        if (this.f4846f) {
            str = ", deactivated";
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }
}
