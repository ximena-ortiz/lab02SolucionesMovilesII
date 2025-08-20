package N0;

import com.google.android.gms.common.api.internal.InterfaceC0416c;
/* loaded from: classes.dex */
public final class x implements InterfaceC0416c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f1196a;

    public x(y yVar) {
        this.f1196a = yVar;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0416c
    public final void a(boolean z3) {
        if (z3) {
            this.f1196a.f1199c = true;
            C0078j c0078j = this.f1196a.f1198b;
            c0078j.d.removeCallbacks(c0078j.f1170e);
            return;
        }
        this.f1196a.f1199c = false;
        y yVar = this.f1196a;
        if (yVar.f1197a > 0 && !yVar.f1199c) {
            this.f1196a.f1198b.a();
        }
    }
}
