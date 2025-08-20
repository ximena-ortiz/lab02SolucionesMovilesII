package Y1;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class m0 {
    public static final List d;

    /* renamed from: e  reason: collision with root package name */
    public static final m0 f2523e;

    /* renamed from: f  reason: collision with root package name */
    public static final m0 f2524f;

    /* renamed from: g  reason: collision with root package name */
    public static final m0 f2525g;

    /* renamed from: h  reason: collision with root package name */
    public static final m0 f2526h;

    /* renamed from: i  reason: collision with root package name */
    public static final m0 f2527i;

    /* renamed from: j  reason: collision with root package name */
    public static final m0 f2528j;

    /* renamed from: k  reason: collision with root package name */
    public static final m0 f2529k;

    /* renamed from: l  reason: collision with root package name */
    public static final m0 f2530l;

    /* renamed from: m  reason: collision with root package name */
    public static final m0 f2531m;

    /* renamed from: n  reason: collision with root package name */
    public static final m0 f2532n;

    /* renamed from: o  reason: collision with root package name */
    public static final Z f2533o;

    /* renamed from: p  reason: collision with root package name */
    public static final Z f2534p;

    /* renamed from: a  reason: collision with root package name */
    public final l0 f2535a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2536b;

    /* renamed from: c  reason: collision with root package name */
    public final Throwable f2537c;

    static {
        l0[] values;
        m0 m0Var;
        TreeMap treeMap = new TreeMap();
        for (l0 l0Var : l0.values()) {
            if (((m0) treeMap.put(Integer.valueOf(l0Var.f2519a), new m0(l0Var, null, null))) != null) {
                throw new IllegalStateException("Code value duplication between " + m0Var.f2535a.name() + " & " + l0Var.name());
            }
        }
        d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f2523e = l0.OK.a();
        f2524f = l0.CANCELLED.a();
        f2525g = l0.UNKNOWN.a();
        l0.INVALID_ARGUMENT.a();
        f2526h = l0.DEADLINE_EXCEEDED.a();
        l0.NOT_FOUND.a();
        l0.ALREADY_EXISTS.a();
        f2527i = l0.PERMISSION_DENIED.a();
        f2528j = l0.UNAUTHENTICATED.a();
        f2529k = l0.RESOURCE_EXHAUSTED.a();
        f2530l = l0.FAILED_PRECONDITION.a();
        l0.ABORTED.a();
        l0.OUT_OF_RANGE.a();
        l0.UNIMPLEMENTED.a();
        f2531m = l0.INTERNAL.a();
        f2532n = l0.UNAVAILABLE.a();
        l0.DATA_LOSS.a();
        f2533o = new Z("grpc-status", false, new C0204i(10));
        f2534p = new Z("grpc-message", false, new C0204i(1));
    }

    public m0(l0 l0Var, String str, Throwable th) {
        AbstractC0832d.h(l0Var, "code");
        this.f2535a = l0Var;
        this.f2536b = str;
        this.f2537c = th;
    }

    public static String b(m0 m0Var) {
        String str = m0Var.f2536b;
        l0 l0Var = m0Var.f2535a;
        if (str == null) {
            return l0Var.toString();
        }
        return l0Var + ": " + m0Var.f2536b;
    }

    public static m0 c(int i3) {
        if (i3 >= 0) {
            List list = d;
            if (i3 < list.size()) {
                return (m0) list.get(i3);
            }
        }
        return f2525g.g("Unknown code " + i3);
    }

    public static m0 d(Throwable th) {
        AbstractC0832d.h(th, "t");
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof n0) {
                return ((n0) th2).f2539a;
            }
            if (th2 instanceof o0) {
                return ((o0) th2).f2541a;
            }
        }
        return f2525g.f(th);
    }

    public final m0 a(String str) {
        if (str == null) {
            return this;
        }
        Throwable th = this.f2537c;
        l0 l0Var = this.f2535a;
        String str2 = this.f2536b;
        if (str2 == null) {
            return new m0(l0Var, str, th);
        }
        return new m0(l0Var, str2 + "\n" + str, th);
    }

    public final boolean e() {
        if (l0.OK == this.f2535a) {
            return true;
        }
        return false;
    }

    public final m0 f(Throwable th) {
        if (AbstractC0822g.e(this.f2537c, th)) {
            return this;
        }
        return new m0(this.f2535a, this.f2536b, th);
    }

    public final m0 g(String str) {
        if (AbstractC0822g.e(this.f2536b, str)) {
            return this;
        }
        return new m0(this.f2535a, str, this.f2537c);
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2535a.name(), "code");
        X2.a(this.f2536b, "description");
        Throwable th = this.f2537c;
        String str = th;
        if (th != null) {
            Object obj = E0.j.f499a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            str = stringWriter.toString();
        }
        X2.a(str, "cause");
        return X2.toString();
    }
}
