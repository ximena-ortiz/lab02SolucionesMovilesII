package W0;

import a1.AbstractC0230h;
import a1.C0228f;
import a1.C0234l;
import a1.C0235m;
import a1.C0237o;
import java.util.List;
/* loaded from: classes.dex */
public final class L {

    /* renamed from: a  reason: collision with root package name */
    public final Z0.l f1820a;

    /* renamed from: b  reason: collision with root package name */
    public final C0228f f1821b;

    /* renamed from: c  reason: collision with root package name */
    public final List f1822c;

    public /* synthetic */ L(Z0.l lVar, C0228f c0228f, List list) {
        this.f1820a = lVar;
        this.f1821b = c0228f;
        this.f1822c = list;
    }

    public AbstractC0230h a(Z0.h hVar, C0235m c0235m) {
        C0228f c0228f = this.f1821b;
        if (c0228f != null) {
            return new C0234l(hVar, this.f1820a, c0228f, c0235m, this.f1822c);
        }
        return new C0237o(hVar, this.f1820a, c0235m, this.f1822c);
    }
}
