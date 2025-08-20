package Q;

import C1.r;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.Window;
import android.view.WindowManager;
import e0.C0545i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import k2.o;
/* loaded from: classes.dex */
public final class l implements O.a {

    /* renamed from: c  reason: collision with root package name */
    public static volatile l f1302c;
    public static final ReentrantLock d = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final j f1303a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f1304b = new CopyOnWriteArrayList();

    public l(j jVar) {
        this.f1303a = jVar;
        if (jVar != null) {
            jVar.h(new C0545i(this, 10));
        }
    }

    @Override // O.a
    public final void a(Context context, E.d dVar, r rVar) {
        Activity activity;
        Object obj;
        WindowManager.LayoutParams attributes;
        j2.i iVar = null;
        r1 = null;
        IBinder iBinder = null;
        N.k kVar = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        o oVar = o.f5324a;
        if (activity != null) {
            ReentrantLock reentrantLock = d;
            reentrantLock.lock();
            try {
                j jVar = this.f1303a;
                if (jVar == null) {
                    rVar.accept(new N.k(oVar));
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f1304b;
                boolean z3 = false;
                if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((k) it.next()).f1299a.equals(activity)) {
                            z3 = true;
                            break;
                        }
                    }
                }
                k kVar2 = new k(activity, dVar, rVar);
                copyOnWriteArrayList.add(kVar2);
                if (!z3) {
                    Window window = activity.getWindow();
                    if (window != null && (attributes = window.getAttributes()) != null) {
                        iBinder = attributes.token;
                    }
                    if (iBinder != null) {
                        jVar.g(iBinder, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new i(jVar, activity));
                    }
                } else {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (activity.equals(((k) obj).f1299a)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    k kVar3 = (k) obj;
                    if (kVar3 != null) {
                        kVar = kVar3.f1301c;
                    }
                    if (kVar != null) {
                        kVar2.f1301c = kVar;
                        kVar2.f1300b.accept(kVar);
                    }
                }
                reentrantLock.unlock();
                iVar = j2.i.f5311a;
            } finally {
                reentrantLock.unlock();
            }
        }
        if (iVar == null) {
            rVar.accept(new N.k(oVar));
        }
    }

    @Override // O.a
    public final void b(r rVar) {
        synchronized (d) {
            try {
                if (this.f1303a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f1304b.iterator();
                while (it.hasNext()) {
                    k kVar = (k) it.next();
                    if (kVar.f1300b == rVar) {
                        arrayList.add(kVar);
                    }
                }
                this.f1304b.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Activity activity = ((k) it2.next()).f1299a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f1304b;
                    if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it3 = copyOnWriteArrayList.iterator();
                        while (it3.hasNext()) {
                            if (((k) it3.next()).f1299a.equals(activity)) {
                                break;
                            }
                        }
                    }
                    j jVar = this.f1303a;
                    if (jVar != null) {
                        jVar.f(activity);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
