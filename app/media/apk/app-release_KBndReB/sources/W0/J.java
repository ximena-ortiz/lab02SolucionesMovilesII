package W0;

import a1.C0235m;
import c1.C0390h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final class J {

    /* renamed from: g  reason: collision with root package name */
    public static final ThreadPoolExecutor f1811g;

    /* renamed from: a  reason: collision with root package name */
    public final C0390h f1812a;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public T0.H f1815e;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1813b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f1814c = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f1816f = new HashSet();

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f1811g = threadPoolExecutor;
    }

    public J(C0390h c0390h) {
        this.f1812a = c0390h;
    }

    public final C0235m a(Z0.h hVar) {
        Z0.n nVar = (Z0.n) this.f1813b.get(hVar);
        if (!this.f1816f.contains(hVar) && nVar != null) {
            if (nVar.equals(Z0.n.f2661b)) {
                return C0235m.a(false);
            }
            return new C0235m(nVar, null);
        }
        return C0235m.f2706c;
    }

    public final C0235m b(Z0.h hVar) {
        Z0.n nVar = (Z0.n) this.f1813b.get(hVar);
        if (!this.f1816f.contains(hVar) && nVar != null) {
            if (!nVar.equals(Z0.n.f2661b)) {
                return new C0235m(nVar, null);
            }
            throw new T0.H("Can't update a document that doesn't exist.", T0.G.INVALID_ARGUMENT);
        }
        return C0235m.a(true);
    }
}
