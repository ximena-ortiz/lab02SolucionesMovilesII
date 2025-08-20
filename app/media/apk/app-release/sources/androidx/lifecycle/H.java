package androidx.lifecycle;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class H {

    /* renamed from: a  reason: collision with root package name */
    public static final L f3374a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final L f3375b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final L f3376c = new Object();

    public static final void a(F.g gVar) {
        F.d dVar;
        EnumC0336l enumC0336l = gVar.i().f3408c;
        if (enumC0336l != EnumC0336l.f3399b && enumC0336l != EnumC0336l.f3400c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        F.e c3 = gVar.c();
        c3.getClass();
        Iterator it = ((h.f) c3.f555c).iterator();
        while (true) {
            h.b bVar = (h.b) it;
            if (bVar.hasNext()) {
                Map.Entry components = (Map.Entry) bVar.next();
                kotlin.jvm.internal.i.d(components, "components");
                dVar = (F.d) components.getValue();
                if (kotlin.jvm.internal.i.a((String) components.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    break;
                }
            } else {
                dVar = null;
                break;
            }
        }
        if (dVar == null) {
            I i3 = new I(gVar.c(), (N) gVar);
            gVar.c().g("androidx.lifecycle.internal.SavedStateHandlesProvider", i3);
            gVar.i().a(new F.a(i3, 2));
        }
    }
}
