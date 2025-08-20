package h2;

import Y1.AbstractC0200e;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4856a;

    /* renamed from: b  reason: collision with root package name */
    public final o f4857b;

    /* renamed from: c  reason: collision with root package name */
    public final AbstractC0200e f4858c;

    public m(o oVar, AbstractC0200e abstractC0200e, int i3) {
        boolean z3;
        this.f4856a = i3;
        switch (i3) {
            case 1:
                if (oVar.f4865e != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0832d.d("success rate ejection config is null", z3);
                this.f4857b = oVar;
                this.f4858c = abstractC0200e;
                return;
            default:
                this.f4857b = oVar;
                this.f4858c = abstractC0200e;
                return;
        }
    }
}
