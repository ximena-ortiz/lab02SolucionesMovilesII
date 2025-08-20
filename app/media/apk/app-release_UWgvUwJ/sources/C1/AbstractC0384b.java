package c1;

import Y1.AbstractC0201f;
import Y1.d0;
import Y1.l0;
import Y1.m0;
import a2.C0263f;
import a2.K;
import com.google.android.gms.tasks.Task;
import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.G;
import d1.C0514f;
import d1.EnumC0513e;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLHandshakeException;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: c1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0384b {

    /* renamed from: m  reason: collision with root package name */
    public static final long f3698m;

    /* renamed from: n  reason: collision with root package name */
    public static final long f3699n;

    /* renamed from: o  reason: collision with root package name */
    public static final long f3700o;

    /* renamed from: p  reason: collision with root package name */
    public static final long f3701p;

    /* renamed from: q  reason: collision with root package name */
    public static final long f3702q;

    /* renamed from: a  reason: collision with root package name */
    public A1.b f3703a;

    /* renamed from: b  reason: collision with root package name */
    public A1.b f3704b;

    /* renamed from: c  reason: collision with root package name */
    public final C0396n f3705c;
    public final d0 d;

    /* renamed from: f  reason: collision with root package name */
    public final C0514f f3707f;

    /* renamed from: g  reason: collision with root package name */
    public final EnumC0513e f3708g;

    /* renamed from: j  reason: collision with root package name */
    public C0394l f3711j;

    /* renamed from: k  reason: collision with root package name */
    public final d1.n f3712k;

    /* renamed from: l  reason: collision with root package name */
    public final InterfaceC0404v f3713l;

    /* renamed from: h  reason: collision with root package name */
    public EnumC0403u f3709h = EnumC0403u.f3775a;

    /* renamed from: i  reason: collision with root package name */
    public long f3710i = 0;

    /* renamed from: e  reason: collision with root package name */
    public final K f3706e = new K(this, 16);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f3698m = timeUnit.toMillis(1L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        f3699n = timeUnit2.toMillis(1L);
        f3700o = timeUnit2.toMillis(1L);
        f3701p = timeUnit.toMillis(10L);
        f3702q = timeUnit.toMillis(10L);
    }

    public AbstractC0384b(C0396n c0396n, d0 d0Var, C0514f c0514f, EnumC0513e enumC0513e, EnumC0513e enumC0513e2, InterfaceC0404v interfaceC0404v) {
        this.f3705c = c0396n;
        this.d = d0Var;
        this.f3707f = c0514f;
        this.f3708g = enumC0513e2;
        this.f3713l = interfaceC0404v;
        this.f3712k = new d1.n(c0514f, enumC0513e, f3698m, f3699n);
    }

    public final void a(EnumC0403u enumC0403u, m0 m0Var) {
        boolean z3;
        AbstractC0708h.B("Only started streams should be closed.", d(), new Object[0]);
        EnumC0403u enumC0403u2 = EnumC0403u.f3778e;
        if (enumC0403u != enumC0403u2 && !m0Var.e()) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("Can't provide an error when not in an error state.", z3, new Object[0]);
        this.f3707f.d();
        HashSet hashSet = C0390h.d;
        l0 l0Var = m0Var.f2535a;
        Throwable th = m0Var.f2537c;
        if (th instanceof SSLHandshakeException) {
            th.getMessage().contains("no ciphers available");
        }
        A1.b bVar = this.f3704b;
        if (bVar != null) {
            bVar.G();
            this.f3704b = null;
        }
        A1.b bVar2 = this.f3703a;
        if (bVar2 != null) {
            bVar2.G();
            this.f3703a = null;
        }
        d1.n nVar = this.f3712k;
        A1.b bVar3 = nVar.f4674h;
        if (bVar3 != null) {
            bVar3.G();
            nVar.f4674h = null;
        }
        this.f3710i++;
        l0 l0Var2 = l0.OK;
        l0 l0Var3 = m0Var.f2535a;
        if (l0Var3 == l0Var2) {
            nVar.f4672f = 0L;
        } else if (l0Var3 == l0.RESOURCE_EXHAUSTED) {
            AbstractC0832d.s(1, getClass().getSimpleName(), "(%x) Using maximum backoff delay to prevent overloading the backend.", Integer.valueOf(System.identityHashCode(this)));
            nVar.f4672f = nVar.f4671e;
        } else if (l0Var3 == l0.UNAUTHENTICATED && this.f3709h != EnumC0403u.d) {
            C0396n c0396n = this.f3705c;
            c0396n.f3748b.R();
            synchronized (c0396n.f3749c) {
            }
        } else if (l0Var3 == l0.UNAVAILABLE) {
            Throwable th2 = m0Var.f2537c;
            if ((th2 instanceof UnknownHostException) || (th2 instanceof ConnectException)) {
                nVar.f4671e = f3702q;
            }
        }
        if (enumC0403u != enumC0403u2) {
            AbstractC0832d.s(1, getClass().getSimpleName(), "(%x) Performing stream teardown", Integer.valueOf(System.identityHashCode(this)));
            h();
        }
        if (this.f3711j != null) {
            if (m0Var.e()) {
                AbstractC0832d.s(1, getClass().getSimpleName(), "(%x) Closing stream client-side", Integer.valueOf(System.identityHashCode(this)));
                this.f3711j.b();
            }
            this.f3711j = null;
        }
        this.f3709h = enumC0403u;
        this.f3713l.b(m0Var);
    }

    public final void b() {
        AbstractC0708h.B("Can only inhibit backoff after in a stopped state", !d(), new Object[0]);
        this.f3707f.d();
        this.f3709h = EnumC0403u.f3775a;
        this.f3712k.f4672f = 0L;
    }

    public final boolean c() {
        this.f3707f.d();
        EnumC0403u enumC0403u = this.f3709h;
        if (enumC0403u != EnumC0403u.f3777c && enumC0403u != EnumC0403u.d) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        this.f3707f.d();
        EnumC0403u enumC0403u = this.f3709h;
        if (enumC0403u != EnumC0403u.f3776b && enumC0403u != EnumC0403u.f3779f && !c()) {
            return false;
        }
        return true;
    }

    public abstract void e(AbstractC0458a abstractC0458a);

    public abstract void f(AbstractC0458a abstractC0458a);

    public void g() {
        boolean z3;
        boolean z4;
        boolean z5;
        this.f3707f.d();
        boolean z6 = true;
        if (this.f3711j == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Last call still set", z3, new Object[0]);
        if (this.f3704b == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0708h.B("Idle timer still set", z4, new Object[0]);
        EnumC0403u enumC0403u = this.f3709h;
        EnumC0403u enumC0403u2 = EnumC0403u.f3778e;
        if (enumC0403u == enumC0403u2) {
            if (enumC0403u != enumC0403u2) {
                z6 = false;
            }
            AbstractC0708h.B("Should only perform backoff in an error state", z6, new Object[0]);
            this.f3709h = EnumC0403u.f3779f;
            this.f3712k.a(new RunnableC0383a(this, 0));
            return;
        }
        if (enumC0403u == EnumC0403u.f3775a) {
            z5 = true;
        } else {
            z5 = false;
        }
        AbstractC0708h.B("Already started", z5, new Object[0]);
        W0.K k3 = new W0.K(this, new C0263f(this, this.f3710i));
        AbstractC0201f[] abstractC0201fArr = {null};
        C0396n c0396n = this.f3705c;
        D1.d dVar = c0396n.d;
        Task continueWithTask = ((Task) dVar.f371a).continueWithTask(((C0514f) dVar.f372b).f4647a, new A1.g(16, dVar, this.d));
        continueWithTask.addOnCompleteListener(c0396n.f3747a.f4647a, new T0.E(c0396n, abstractC0201fArr, k3, 5));
        this.f3711j = new C0394l(c0396n, abstractC0201fArr, continueWithTask);
        this.f3709h = EnumC0403u.f3776b;
    }

    public final void i(G g3) {
        this.f3707f.d();
        AbstractC0832d.s(1, getClass().getSimpleName(), "(%x) Stream sending: %s", Integer.valueOf(System.identityHashCode(this)), g3);
        A1.b bVar = this.f3704b;
        if (bVar != null) {
            bVar.G();
            this.f3704b = null;
        }
        this.f3711j.d(g3);
    }

    public void h() {
    }
}
