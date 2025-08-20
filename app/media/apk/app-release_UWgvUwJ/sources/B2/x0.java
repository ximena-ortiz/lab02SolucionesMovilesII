package B2;

import M0.AbstractC0065o;
import N0.C0078j;
import N0.C0083o;
import Q1.C0084a;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import l2.C0631j;
/* loaded from: classes.dex */
public final class x0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f179a;

    /* renamed from: b  reason: collision with root package name */
    public Object f180b;

    /* renamed from: c  reason: collision with root package name */
    public Object f181c;

    public /* synthetic */ x0() {
        this.f179a = 3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G2.i iVar;
        switch (this.f179a) {
            case 0:
                ((C0021l) this.f180b).B((Z) this.f181c);
                return;
            case 1:
                ((C0021l) this.f180b).B((C2.d) this.f181c);
                return;
            case 2:
                int i3 = 0;
                do {
                    try {
                        ((Runnable) this.f181c).run();
                    } catch (Throwable th) {
                        E.k(C0631j.f5426a, th);
                    }
                    iVar = (G2.i) this.f180b;
                    Runnable g3 = iVar.g();
                    if (g3 != null) {
                        this.f181c = g3;
                        i3++;
                    } else {
                        return;
                    }
                } while (i3 < 16);
                I2.k kVar = iVar.f652c;
                kVar.getClass();
                kVar.e(iVar, this);
                return;
            case 3:
                ((M0.x) this.f181c).onVerificationFailed((J0.j) this.f180b);
                return;
            case 4:
                ((Q1.Q) this.f181c).a((FirebaseAuth) this.f180b);
                return;
            case 5:
                ((C0084a) this.f181c).a((FirebaseAuth) this.f180b);
                return;
            case 6:
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e((String) this.f181c));
                AbstractC0065o abstractC0065o = firebaseAuth.f4357f;
                if (abstractC0065o != null) {
                    Task i4 = firebaseAuth.i(abstractC0065o, true);
                    C0078j.f1166f.e("Token refreshing started", new Object[0]);
                    i4.addOnFailureListener(new C0083o(this, 3));
                    return;
                }
                return;
            case 7:
                ((Z1.c) this.f180b).f2684f.unregisterNetworkCallback((Z1.a) this.f181c);
                return;
            default:
                ((Z1.c) this.f180b).f2683e.unregisterReceiver((Z1.b) this.f181c);
                return;
        }
    }

    public /* synthetic */ x0(int i3, Object obj, Object obj2) {
        this.f179a = i3;
        this.f180b = obj;
        this.f181c = obj2;
    }

    public x0(C0078j c0078j, String str) {
        this.f179a = 6;
        this.f180b = c0078j;
        com.google.android.gms.common.internal.F.e(str);
        this.f181c = str;
    }

    public x0(Z z3, C0021l c0021l) {
        this.f179a = 0;
        this.f181c = z3;
        this.f180b = c0021l;
    }
}
