package C0;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: o  reason: collision with root package name */
    public static final HashMap f210o = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Context f211a;

    /* renamed from: b  reason: collision with root package name */
    public final y f212b;

    /* renamed from: c  reason: collision with root package name */
    public final String f213c;

    /* renamed from: g  reason: collision with root package name */
    public boolean f216g;

    /* renamed from: h  reason: collision with root package name */
    public final Intent f217h;

    /* renamed from: i  reason: collision with root package name */
    public final C f218i;

    /* renamed from: m  reason: collision with root package name */
    public A1.m f222m;

    /* renamed from: n  reason: collision with root package name */
    public IInterface f223n;
    public final ArrayList d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f214e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public final Object f215f = new Object();

    /* renamed from: k  reason: collision with root package name */
    public final A f220k = new IBinder.DeathRecipient() { // from class: C0.A
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            d dVar = d.this;
            dVar.f212b.b("reportBinderDeath", new Object[0]);
            if (dVar.f219j.get() == null) {
                dVar.f212b.b("%s : Binder has died.", dVar.f213c);
                Iterator it = dVar.d.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).a(new RemoteException(String.valueOf(dVar.f213c).concat(" : Binder has died.")));
                }
                dVar.d.clear();
                synchronized (dVar.f215f) {
                    dVar.e();
                }
                return;
            }
            throw new ClassCastException();
        }
    };

    /* renamed from: l  reason: collision with root package name */
    public final AtomicInteger f221l = new AtomicInteger(0);

    /* renamed from: j  reason: collision with root package name */
    public final WeakReference f219j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [C0.A] */
    public d(Context context, y yVar, String str, Intent intent, C c3) {
        this.f211a = context;
        this.f212b = yVar;
        this.f213c = str;
        this.f217h = intent;
        this.f218i = c3;
    }

    public static void b(d dVar, z zVar) {
        IInterface iInterface = dVar.f223n;
        ArrayList arrayList = dVar.d;
        y yVar = dVar.f212b;
        if (iInterface == null && !dVar.f216g) {
            yVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(zVar);
            A1.m mVar = new A1.m(dVar, 1);
            dVar.f222m = mVar;
            dVar.f216g = true;
            if (!dVar.f211a.bindService(dVar.f217h, mVar, 1)) {
                yVar.b("Failed to bind to the service.", new Object[0]);
                dVar.f216g = false;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (dVar.f216g) {
            yVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(zVar);
        } else {
            zVar.run();
        }
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f210o;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f213c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f213c, 10);
                    handlerThread.start();
                    hashMap.put(this.f213c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f213c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(z zVar, TaskCompletionSource taskCompletionSource) {
        a().post(new B(this, zVar.c(), taskCompletionSource, zVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f215f) {
            this.f214e.remove(taskCompletionSource);
        }
        a().post(new C0037c(this, 1));
    }

    public final void e() {
        HashSet hashSet = this.f214e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.f213c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
