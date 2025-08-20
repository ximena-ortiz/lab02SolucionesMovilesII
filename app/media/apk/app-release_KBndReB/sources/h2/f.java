package h2;

import Y1.C0208m;
import Y1.M;
/* loaded from: classes.dex */
public final class f implements M {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4836a;

    /* renamed from: b  reason: collision with root package name */
    public final M f4837b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f4838c;

    public /* synthetic */ f(b bVar, M m3, int i3) {
        this.f4836a = i3;
        this.f4838c = bVar;
        this.f4837b = m3;
    }

    @Override // Y1.M
    public final void a(C0208m c0208m) {
        switch (this.f4836a) {
            case 0:
                this.f4837b.a(c0208m);
                ((g) this.f4838c).f4840b.a(c0208m);
                return;
            default:
                s sVar = (s) this.f4838c;
                sVar.d = c0208m;
                if (!sVar.f4875c) {
                    this.f4837b.a(c0208m);
                    return;
                }
                return;
        }
    }
}
