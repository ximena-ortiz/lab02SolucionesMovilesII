package D1;

import C1.AbstractActivityC0042e;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.n;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f390a = new ArrayList();

    public h(AbstractActivityC0042e abstractActivityC0042e, String[] strArr) {
        G1.e eVar = (G1.e) A1.b.U().f5a;
        if (!eVar.f630b) {
            eVar.c(abstractActivityC0042e.getApplicationContext());
            eVar.a(abstractActivityC0042e.getApplicationContext(), strArr);
        }
    }

    public final c a(g gVar) {
        c cVar;
        AbstractActivityC0042e abstractActivityC0042e = gVar.f385a;
        E1.a aVar = gVar.f386b;
        String str = gVar.f387c;
        List<String> list = gVar.d;
        n nVar = new n();
        boolean z3 = gVar.f388e;
        boolean z4 = gVar.f389f;
        if (aVar == null) {
            G1.e eVar = (G1.e) A1.b.U().f5a;
            if (eVar.f630b) {
                aVar = new E1.a((String) ((E1.b) eVar.d).f505c, "main");
            } else {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
        }
        E1.a aVar2 = aVar;
        ArrayList arrayList = this.f390a;
        if (arrayList.size() == 0) {
            cVar = new c(abstractActivityC0042e, null, nVar, z3, z4);
            if (str != null) {
                ((A1.b) cVar.f359i.f4759b).W("setInitialRoute", str, null);
            }
            cVar.f354c.j(aVar2, list);
        } else {
            FlutterJNI flutterJNI = ((c) arrayList.get(0)).f352a;
            if (flutterJNI.isAttached()) {
                cVar = new c(abstractActivityC0042e, flutterJNI.spawn(aVar2.f502c, aVar2.f501b, str, list), nVar, z3, z4);
            } else {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
        }
        arrayList.add(cVar);
        cVar.f369s.add(new f(this, cVar));
        return cVar;
    }
}
