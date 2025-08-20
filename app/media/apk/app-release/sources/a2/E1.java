package a2;

import Y1.C0212q;
import Y1.C0213s;
import Y1.InterfaceC0205j;
/* loaded from: classes.dex */
public final class E1 implements J1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2748a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2749b;

    public /* synthetic */ E1(Object obj, int i3) {
        this.f2748a = i3;
        this.f2749b = obj;
    }

    @Override // a2.J1
    public final void a(P1 p12) {
        switch (this.f2748a) {
            case 0:
                p12.f2856a.b((InterfaceC0205j) this.f2749b);
                return;
            case 1:
                p12.f2856a.d((C0212q) this.f2749b);
                return;
            default:
                p12.f2856a.l((C0213s) this.f2749b);
                return;
        }
    }
}
