package A1;

import B2.x0;
import Q1.C0084a;
import Q1.Q;
import T0.F;
import T0.InterfaceC0119q;
import W0.C0129b;
import W0.s;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class p implements M1.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f44a;

    /* renamed from: b  reason: collision with root package name */
    public Object f45b;

    /* renamed from: c  reason: collision with root package name */
    public Object f46c;

    public /* synthetic */ p(int i3) {
        this.f44a = i3;
    }

    @Override // M1.h
    public final void a(M1.g gVar) {
        F f3;
        switch (this.f44a) {
            case 0:
                k kVar = (k) this.f45b;
                kVar.f25m = gVar;
                if (kVar.f14a == null) {
                    gVar.b("NO_ACTIVITY", null, null);
                    return;
                } else if (!kVar.c()) {
                    ((k) this.f45b).g();
                    return;
                } else {
                    ((k) this.f45b).i();
                    return;
                }
            case 1:
                HashMap hashMap = new HashMap();
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f45b;
                J0.h hVar = firebaseAuth.f4353a;
                hVar.a();
                hashMap.put("appName", hVar.f763b);
                C0084a c0084a = new C0084a(new AtomicBoolean(true), hashMap, gVar);
                this.f46c = c0084a;
                firebaseAuth.d.add(c0084a);
                firebaseAuth.f4351A.execute(new x0(5, firebaseAuth, c0084a));
                return;
            case 2:
                HashMap hashMap2 = new HashMap();
                FirebaseAuth firebaseAuth2 = (FirebaseAuth) this.f45b;
                J0.h hVar2 = firebaseAuth2.f4353a;
                hVar2.a();
                hashMap2.put("appName", hVar2.f763b);
                Q q3 = new Q(new AtomicBoolean(true), hashMap2, gVar);
                this.f46c = q3;
                firebaseAuth2.f4354b.add(q3);
                firebaseAuth2.f4351A.execute(new x0(4, firebaseAuth2, q3));
                return;
            default:
                final G1.b bVar = new G1.b(gVar, 2);
                C0129b c0129b = new C0129b(d1.m.f4665a, new InterfaceC0119q() { // from class: T0.D
                    @Override // T0.InterfaceC0119q
                    public final void a(Object obj, H h3) {
                        boolean z3;
                        Void r22 = (Void) obj;
                        if (h3 == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC0708h.B("snapshots-in-sync listeners should never get errors.", z3, new Object[0]);
                        G1.b.this.run();
                    }
                });
                b bVar2 = ((FirebaseFirestore) this.f46c).f4395k;
                synchronized (bVar2) {
                    bVar2.M();
                    s sVar = (s) bVar2.f6b;
                    sVar.e();
                    sVar.d.a(new E.g(19, sVar, c0129b));
                    f3 = new F(c0129b, sVar);
                }
                this.f45b = f3;
                return;
        }
    }

    @Override // M1.h
    public final void b() {
        switch (this.f44a) {
            case 0:
                k kVar = (k) this.f45b;
                kVar.f15b.removeLocationUpdates(kVar.f18f);
                ((k) this.f45b).f25m = null;
                return;
            case 1:
                C0084a c0084a = (C0084a) this.f46c;
                if (c0084a != null) {
                    ((FirebaseAuth) this.f45b).d.remove(c0084a);
                    this.f46c = null;
                    return;
                }
                return;
            case 2:
                Q q3 = (Q) this.f46c;
                if (q3 != null) {
                    ((FirebaseAuth) this.f45b).f4354b.remove(q3);
                    this.f46c = null;
                    return;
                }
                return;
            default:
                F f3 = (F) this.f45b;
                if (f3 != null) {
                    f3.remove();
                    this.f45b = null;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ p(FirebaseAuth firebaseAuth, int i3) {
        this.f44a = i3;
        this.f45b = firebaseAuth;
    }
}
