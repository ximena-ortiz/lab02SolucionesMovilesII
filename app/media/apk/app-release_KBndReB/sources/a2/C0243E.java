package a2;

import Y1.EnumC0207l;
import java.util.ArrayList;
import java.util.Iterator;
import x0.AbstractC0832d;
/* renamed from: a2.E  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0243E {

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f2746a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2747b;

    public InterfaceC0319y a(C0312v1 c0312v1) {
        Y1.L l3 = ((U0) this.f2747b).f2919B;
        if (((U0) this.f2747b).f2927J.get()) {
            return ((U0) this.f2747b).f2925H;
        }
        if (l3 == null) {
            ((U0) this.f2747b).f2959p.execute(new K(this, 3));
            return ((U0) this.f2747b).f2925H;
        }
        InterfaceC0319y f3 = AbstractC0270h0.f(l3.a(c0312v1), Boolean.TRUE.equals(c0312v1.f3299a.f2462f));
        if (f3 != null) {
            return f3;
        }
        return ((U0) this.f2747b).f2925H;
    }

    public void b(EnumC0207l enumC0207l) {
        AbstractC0832d.h(enumC0207l, "newState");
        if (((EnumC0207l) this.f2746a) != enumC0207l && ((EnumC0207l) this.f2746a) != EnumC0207l.f2501e) {
            this.f2746a = enumC0207l;
            if (((ArrayList) this.f2747b).isEmpty()) {
                return;
            }
            this.f2747b = new ArrayList();
            Iterator it = ((ArrayList) this.f2747b).iterator();
            while (it.hasNext()) {
                C0242D c0242d = (C0242D) it.next();
                c0242d.f2739b.execute(c0242d.f2738a);
            }
        }
    }
}
