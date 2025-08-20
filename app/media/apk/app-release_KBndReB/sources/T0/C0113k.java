package T0;

import a.AbstractC0221a;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Iterator;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: T0.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0113k implements InterfaceC0119q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1661a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1662b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1663c;

    public /* synthetic */ C0113k(int i3, Object obj, Object obj2) {
        this.f1661a = i3;
        this.f1663c = obj;
        this.f1662b = obj2;
    }

    @Override // T0.InterfaceC0119q
    public final void a(Object obj, H h3) {
        boolean z3;
        C0118p c0118p;
        boolean z4;
        switch (this.f1661a) {
            case 0:
                W0.O o3 = (W0.O) obj;
                C0116n c0116n = (C0116n) this.f1663c;
                c0116n.getClass();
                InterfaceC0119q interfaceC0119q = (InterfaceC0119q) this.f1662b;
                if (h3 != null) {
                    interfaceC0119q.a(null, h3);
                    return;
                }
                boolean z5 = true;
                if (o3 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("Got event without value or error set", z3, new Object[0]);
                if (o3.f1832b.f2649a.size() > 1) {
                    z5 = false;
                }
                AbstractC0708h.B("Too many documents returned on a document query", z5, new Object[0]);
                Q0.c cVar = o3.f1832b.f2649a;
                Z0.h hVar = c0116n.f1670a;
                Z0.k kVar = (Z0.k) cVar.g(hVar);
                FirebaseFirestore firebaseFirestore = c0116n.f1671b;
                boolean z6 = o3.f1834e;
                if (kVar != null) {
                    c0118p = new C0118p(firebaseFirestore, kVar.f2653a, kVar, z6, o3.f1835f.f1313a.f(kVar.f2653a));
                } else {
                    c0118p = new C0118p(firebaseFirestore, hVar, null, z6, false);
                }
                interfaceC0119q.a(c0118p, null);
                return;
            case 1:
                W0.O o4 = (W0.O) obj;
                Y y3 = (Y) this.f1663c;
                y3.getClass();
                InterfaceC0119q interfaceC0119q2 = (InterfaceC0119q) this.f1662b;
                if (h3 != null) {
                    interfaceC0119q2.a(null, h3);
                    return;
                }
                if (o4 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AbstractC0708h.B("Got event without value or error set", z4, new Object[0]);
                interfaceC0119q2.a(new b0(y3, o4, y3.f1632b), null);
                return;
            case 2:
                C0118p c0118p2 = (C0118p) obj;
                M1.g gVar = (M1.g) this.f1662b;
                T1.a aVar = (T1.a) this.f1663c;
                if (h3 != null) {
                    aVar.getClass();
                    gVar.b("firebase_firestore", h3.getMessage(), AbstractC0832d.m(h3));
                    gVar.a();
                    aVar.b();
                    return;
                }
                gVar.c(AbstractC0221a.H(c0118p2, aVar.f1691c).b());
                return;
            default:
                b0 b0Var = (b0) obj;
                T1.a aVar2 = (T1.a) this.f1663c;
                aVar2.getClass();
                M1.g gVar2 = (M1.g) this.f1662b;
                if (h3 != null) {
                    gVar2.b("firebase_firestore", h3.getMessage(), AbstractC0832d.m(h3));
                    gVar2.a();
                    aVar2.b();
                    return;
                }
                ArrayList arrayList = new ArrayList(3);
                ArrayList arrayList2 = new ArrayList(b0Var.g().size());
                ArrayList arrayList3 = new ArrayList(b0Var.f().size());
                Iterator it = b0Var.g().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    EnumC0117o enumC0117o = aVar2.f1691c;
                    if (hasNext) {
                        arrayList2.add(AbstractC0221a.H((C0118p) it.next(), enumC0117o).b());
                    } else {
                        for (C0111i c0111i : b0Var.f()) {
                            arrayList3.add(AbstractC0221a.G(c0111i, enumC0117o).a());
                        }
                        arrayList.add(arrayList2);
                        arrayList.add(arrayList3);
                        arrayList.add(AbstractC0221a.J(b0Var.f1640f).b());
                        gVar2.c(arrayList);
                        return;
                    }
                }
        }
    }
}
