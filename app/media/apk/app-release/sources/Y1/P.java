package Y1;

import a2.C0309u1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class P {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f2428c;
    public static P d;

    /* renamed from: e  reason: collision with root package name */
    public static final List f2429e;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f2430a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f2431b = new LinkedHashMap();

    static {
        Logger logger = Logger.getLogger(P.class.getName());
        f2428c = logger;
        ArrayList arrayList = new ArrayList();
        try {
            boolean z3 = C0309u1.f3298a;
            arrayList.add(C0309u1.class);
        } catch (ClassNotFoundException e3) {
            logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e3);
        }
        try {
            arrayList.add(h2.y.class);
        } catch (ClassNotFoundException e4) {
            logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e4);
        }
        f2429e = Collections.unmodifiableList(arrayList);
    }

    public static synchronized P b() {
        P p3;
        synchronized (P.class) {
            try {
                if (d == null) {
                    List<O> k3 = AbstractC0200e.k(O.class, f2429e, O.class.getClassLoader(), new C0204i(6));
                    d = new P();
                    for (O o3 : k3) {
                        Logger logger = f2428c;
                        logger.fine("Service loader found " + o3);
                        d.a(o3);
                    }
                    d.d();
                }
                p3 = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p3;
    }

    public final synchronized void a(O o3) {
        AbstractC0832d.d("isAvailable() returned false", o3.c());
        this.f2430a.add(o3);
    }

    public final synchronized O c(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.f2431b;
        AbstractC0832d.h(str, "policy");
        return (O) linkedHashMap.get(str);
    }

    public final synchronized void d() {
        try {
            this.f2431b.clear();
            Iterator it = this.f2430a.iterator();
            while (it.hasNext()) {
                O o3 = (O) it.next();
                String a3 = o3.a();
                O o4 = (O) this.f2431b.get(a3);
                if (o4 != null && o4.b() >= o3.b()) {
                }
                this.f2431b.put(a3, o3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
