package U0;

import J0.j;
import M0.AbstractC0065o;
import N0.C0073e;
import N0.InterfaceC0069a;
import O0.p;
import W0.q;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import d1.m;
import java.util.concurrent.CopyOnWriteArrayList;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class d extends AbstractC0822g {

    /* renamed from: j  reason: collision with root package name */
    public final b f1725j = new b(this);

    /* renamed from: k  reason: collision with root package name */
    public InterfaceC0069a f1726k;

    /* renamed from: l  reason: collision with root package name */
    public q f1727l;

    /* renamed from: m  reason: collision with root package name */
    public int f1728m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f1729n;

    public d(p pVar) {
        pVar.a(new R1.d(this, 6));
    }

    public final synchronized Task P() {
        InterfaceC0069a interfaceC0069a = this.f1726k;
        if (interfaceC0069a == null) {
            return Tasks.forException(new j("auth is not available"));
        }
        FirebaseAuth firebaseAuth = (FirebaseAuth) interfaceC0069a;
        Task i3 = firebaseAuth.i(firebaseAuth.f4357f, this.f1729n);
        this.f1729n = false;
        return i3.continueWithTask(m.f4666b, new c(this, this.f1728m));
    }

    public final synchronized e Q() {
        AbstractC0065o abstractC0065o;
        e eVar;
        try {
            InterfaceC0069a interfaceC0069a = this.f1726k;
            String str = null;
            if (interfaceC0069a != null && (abstractC0065o = ((FirebaseAuth) interfaceC0069a).f4357f) != null) {
                str = ((C0073e) abstractC0065o).f1143b.f1134a;
            }
            if (str != null) {
                eVar = new e(str);
            } else {
                eVar = e.f1730b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return eVar;
    }

    public final synchronized void R() {
        this.f1729n = true;
    }

    public final synchronized void S() {
        this.f1728m++;
        q qVar = this.f1727l;
        if (qVar != null) {
            qVar.a(Q());
        }
    }

    public final synchronized void T() {
        this.f1727l = null;
        InterfaceC0069a interfaceC0069a = this.f1726k;
        if (interfaceC0069a != null) {
            b bVar = this.f1725j;
            FirebaseAuth firebaseAuth = (FirebaseAuth) interfaceC0069a;
            CopyOnWriteArrayList copyOnWriteArrayList = firebaseAuth.f4355c;
            copyOnWriteArrayList.remove(bVar);
            firebaseAuth.s().a(copyOnWriteArrayList.size());
        }
    }

    public final synchronized void U(q qVar) {
        this.f1727l = qVar;
        qVar.a(Q());
    }
}
