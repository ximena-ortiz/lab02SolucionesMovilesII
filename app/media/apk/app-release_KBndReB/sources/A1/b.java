package A1;

import C1.AbstractActivityC0042e;
import C1.D;
import C1.F;
import C1.G;
import C1.u;
import J0.q;
import M0.AbstractC0065o;
import M0.C0051a;
import M0.C0052b;
import M0.C0066p;
import N0.C0073e;
import W0.M;
import W0.s;
import W1.C0173z;
import W1.D0;
import W1.F0;
import W1.t0;
import W1.v0;
import Y0.B;
import Y0.C;
import Y0.C0176c;
import Y0.C0177d;
import Y0.C0178e;
import Y0.C0193u;
import Y0.C0194v;
import Y0.C0195w;
import Y0.InterfaceC0175b;
import Y0.InterfaceC0179f;
import Y0.N;
import Y0.O;
import Y0.U;
import Y0.W;
import Y1.C0212q;
import Y1.b0;
import Y1.c0;
import Y1.l0;
import Y1.m0;
import a1.AbstractC0230h;
import a1.C0226d;
import a2.C0296q;
import a2.C0301s;
import a2.C0307u;
import a2.EnumC0313w;
import a2.InterfaceC0316x;
import a2.r;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Selection;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import b1.C0344a;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.protobuf.Q;
import com.lyokone.location.FlutterLocationService;
import d1.C0514f;
import d1.EnumC0513e;
import d1.ExecutorC0516h;
import d1.InterfaceC0517i;
import e0.C0545i;
import e1.C0550d;
import i2.AbstractC0582b;
import i2.C0583c;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.ssl.SSLSocket;
import l.AbstractC0613e;
import l.ServiceConnectionC0608A;
import l.w;
import l.x;
import n0.AbstractC0644a;
import n1.C0677p;
import n1.K0;
import p0.AbstractC0708h;
import y.V;
import y0.BinderC0865E;
import y0.C0862B;
import y0.C0893z;
import y0.InterfaceC0863C;
/* loaded from: classes.dex */
public class b implements M1.m, Continuation, M1.d, InterfaceC0863C, U, B, InterfaceC0175b, C, InterfaceC0316x {
    public static b d;

    /* renamed from: a  reason: collision with root package name */
    public Object f5a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6b;

    /* renamed from: c  reason: collision with root package name */
    public Object f7c;

    public /* synthetic */ b(Object obj, Object obj2) {
        this.f5a = obj;
        this.f6b = obj2;
    }

    public static Method R(Class cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return R(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, B1.a, java.util.concurrent.ThreadFactory] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, A1.b] */
    /* JADX WARN: Type inference failed for: r3v0, types: [G1.e, java.lang.Object] */
    public static b U() {
        if (d == null) {
            Object obj = new Object();
            ?? obj2 = new Object();
            obj2.f74a = 0;
            ExecutorService newCachedThreadPool = Executors.newCachedThreadPool(obj2);
            FlutterJNI flutterJNI = new FlutterJNI();
            ?? obj3 = new Object();
            obj3.f630b = false;
            obj3.f632e = flutterJNI;
            obj3.f633f = newCachedThreadPool;
            ?? obj4 = new Object();
            obj4.f5a = obj3;
            obj4.f6b = obj;
            obj4.f7c = newCachedThreadPool;
            d = obj4;
        }
        return d;
    }

    public static void a0(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    @Override // Y0.B
    public void A(Z0.h hVar) {
        ((HashSet) this.f7c).add(hVar);
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [W1.p0, java.lang.Object] */
    @Override // y0.InterfaceC0863C
    public C0893z B(int i3, int i4, int i5) {
        F0 f02 = new F0(this, i3, i4, i5);
        int i6 = f02.d;
        C0893z c0893z = InterfaceC0863C.f6198f;
        int i7 = f02.f1937b;
        Long valueOf = Long.valueOf(i7);
        int i8 = f02.f1938c;
        Long valueOf2 = Long.valueOf(i8);
        ?? obj = new Object();
        obj.f2143a = valueOf;
        obj.f2144b = valueOf2;
        ((Handler) this.f7c).post(new E.g(21, f02, obj));
        try {
            f02.f1936a.await();
            try {
                t0 t0Var = f02.f1939e;
                if (t0Var == null) {
                    Log.e("TileProviderController", String.format("Did not receive tile data for tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i6)));
                } else {
                    c0893z = new C0893z(t0Var.f2178c, t0Var.f2176a.intValue(), t0Var.f2177b.intValue());
                }
            } catch (Exception e3) {
                Log.e("TileProviderController", "Can't parse tile data", e3);
            }
        } catch (InterruptedException e4) {
            Log.e("TileProviderController", String.format("countDownLatch: can't get tile: x = %d, y= %d, zoom = %d", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i6)), e4);
        }
        return c0893z;
    }

    @Override // a2.InterfaceC0316x
    public void C(m0 m0Var, EnumC0313w enumC0313w, b0 b0Var) {
        AbstractC0582b.c();
        try {
            C0583c c0583c = ((C0307u) this.f7c).f3282b;
            AbstractC0582b.a();
            I(m0Var, b0Var);
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [O0.a, java.lang.Object] */
    @Override // Y0.C
    public HashMap D(Iterable iterable) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            arrayList.add(n1.C.p(hVar.f2648a));
            hashMap.put(hVar, Z0.k.g(hVar));
        }
        ?? obj = new Object();
        obj.f1202a = 0;
        obj.f1204c = (O) this.f5a;
        obj.f1203b = "SELECT contents, read_time_seconds, read_time_nanos FROM remote_documents WHERE path IN (";
        obj.f1205e = Collections.emptyList();
        obj.d = ") ORDER BY path";
        obj.f1206f = arrayList.iterator();
        ExecutorC0516h executorC0516h = new ExecutorC0516h();
        while (((Iterator) obj.f1206f).hasNext()) {
            Cursor k02 = obj.p().k0();
            while (k02.moveToNext()) {
                try {
                    f0(executorC0516h, hashMap, k02, null);
                } catch (Throwable th) {
                    if (k02 != null) {
                        try {
                            k02.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            k02.close();
        }
        executorC0516h.a();
        return hashMap;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, A1.b, y0.C] */
    public void E(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j1.c cVar = new j1.c(12);
            String z3 = AbstractC0644a.z((v0) it.next(), cVar);
            ?? obj = new Object();
            obj.f7c = new Handler(Looper.getMainLooper());
            obj.f5a = z3;
            obj.f6b = (C0173z) this.f6b;
            C0862B c0862b = (C0862B) cVar.f5300b;
            c0862b.f6194a = new BinderC0865E(obj);
            ((HashMap) this.f5a).put(z3, new D0(((C0173z) this.f7c).h(c0862b)));
        }
    }

    public void F(Object... objArr) {
        this.f7c = new N(objArr);
    }

    public void G() {
        ((C0514f) this.f7c).d();
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f6b;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            b0();
        }
    }

    public void H(Activity activity) {
        ReentrantLock reentrantLock = (ReentrantLock) this.f6b;
        reentrantLock.lock();
        try {
            ((WeakHashMap) this.f7c).put(activity, null);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void I(m0 m0Var, b0 b0Var) {
        C0307u c0307u = (C0307u) this.f7c;
        C0212q c0212q = c0307u.f3288i.f2458a;
        c0307u.f3285f.getClass();
        if (c0212q == null) {
            c0212q = null;
        }
        b0 b0Var2 = b0Var;
        b0Var2 = b0Var;
        if (m0Var.f2535a == l0.CANCELLED && c0212q != null) {
            b0Var2 = b0Var;
            if (c0212q.a()) {
                j1.c cVar = new j1.c(14);
                c0307u.f3289j.e(cVar);
                m0 m0Var2 = m0.f2526h;
                m0Var = m0Var2.a("ClientCall was cancelled at or after deadline. " + cVar);
                b0Var2 = new Object();
            }
        }
        AbstractC0582b.b();
        c0307u.f3283c.execute(new r(this, m0Var, b0Var2));
    }

    public C0226d J(byte[] bArr, int i3) {
        try {
            return new C0226d(i3, ((C0173z) ((D1.i) this.f6b).f393b).q(K0.P(bArr)));
        } catch (Q e3) {
            AbstractC0708h.r("Overlay failed to parse: %s", e3);
            throw null;
        }
    }

    public void K(int i3, io.flutter.view.d dVar) {
        ((FlutterJNI) this.f6b).dispatchSemanticsAction(i3, dVar);
    }

    public void L(int i3, io.flutter.view.d dVar, Serializable serializable) {
        ((FlutterJNI) this.f6b).dispatchSemanticsAction(i3, dVar, serializable);
    }

    public synchronized void M() {
        boolean z3;
        if (((s) this.f6b) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            this.f6b = (s) ((T0.C) this.f5a).apply((C0514f) this.f7c);
        }
    }

    public Object N(d1.o oVar) {
        Cursor k02 = k0();
        try {
            if (k02.moveToFirst()) {
                Object apply = oVar.apply(k02);
                k02.close();
                return apply;
            }
            k02.close();
            return null;
        } catch (Throwable th) {
            if (k02 != null) {
                try {
                    k02.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public int O(InterfaceC0517i interfaceC0517i) {
        Cursor k02 = k0();
        int i3 = 0;
        while (k02.moveToNext()) {
            try {
                i3++;
                interfaceC0517i.accept(k02);
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        return i3;
    }

    public HashMap P(List list, Z0.b bVar, int i3, g gVar, D d3) {
        q qVar = bVar.f2635a.f2662a;
        StringBuilder i4 = d1.r.i("SELECT contents, read_time_seconds, read_time_nanos, path FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) ", list.size(), " UNION ");
        i4.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        boolean z3 = true;
        Object[] objArr = new Object[(list.size() * 9) + 1];
        Iterator it = list.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Z0.m mVar = (Z0.m) it.next();
            String p3 = n1.C.p(mVar);
            int i6 = i5 + 1;
            objArr[i5] = p3;
            int i7 = i5 + 2;
            StringBuilder sb = new StringBuilder(p3);
            int length = sb.length() - (z3 ? 1 : 0);
            char charAt = sb.charAt(length);
            Iterator it2 = it;
            if (charAt != z3) {
                z3 = false;
            }
            AbstractC0708h.B("successor may only operate on paths generated by encode", z3, new Object[0]);
            sb.setCharAt(length, (char) (charAt + 1));
            objArr[i6] = sb.toString();
            objArr[i7] = Integer.valueOf(mVar.f2642a.size() + 1);
            long j3 = qVar.f780a;
            objArr[i5 + 3] = Long.valueOf(j3);
            objArr[i5 + 4] = Long.valueOf(j3);
            int i8 = qVar.f781b;
            objArr[i5 + 5] = Integer.valueOf(i8);
            objArr[i5 + 6] = Long.valueOf(j3);
            int i9 = i5 + 8;
            objArr[i5 + 7] = Integer.valueOf(i8);
            i5 += 9;
            objArr[i9] = n1.C.p(bVar.f2636b.f2648a);
            it = it2;
            z3 = true;
        }
        objArr[i5] = Integer.valueOf(i3);
        ExecutorC0516h executorC0516h = new ExecutorC0516h();
        HashMap hashMap = new HashMap();
        b p02 = ((O) this.f5a).p0(i4.toString());
        p02.F(objArr);
        Cursor k02 = p02.k0();
        while (k02.moveToNext()) {
            try {
                f0(executorC0516h, hashMap, k02, gVar);
                if (d3 != null) {
                    d3.f244a++;
                }
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        executorC0516h.a();
        return hashMap;
    }

    public Method Q(Class cls) {
        Class cls2;
        Method R2 = R(cls, (String) this.f6b, (Class[]) this.f7c);
        if (R2 != null && (cls2 = (Class) this.f5a) != null && !cls2.isAssignableFrom(R2.getReturnType())) {
            return null;
        }
        return R2;
    }

    public File S(Context context) {
        ((C0550d) this.f6b).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("flutter"));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, C1.E] */
    public boolean T(KeyEvent keyEvent) {
        if (((HashSet) this.f6b).remove(keyEvent)) {
            return false;
        }
        F[] fArr = (F[]) this.f5a;
        if (fArr.length > 0) {
            ?? obj = new Object();
            obj.d = this;
            obj.f246b = ((F[]) this.f5a).length;
            obj.f245a = false;
            obj.f247c = keyEvent;
            for (F f3 : fArr) {
                f3.a(keyEvent, new B.b(obj));
            }
            return true;
        }
        c0(keyEvent);
        return true;
    }

    public Object V(SSLSocket sSLSocket, Object... objArr) {
        Method Q2 = Q(sSLSocket.getClass());
        if (Q2 != null) {
            try {
                return Q2.invoke(sSLSocket, objArr);
            } catch (IllegalAccessException e3) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + Q2);
                assertionError.initCause(e3);
                throw assertionError;
            }
        }
        throw new AssertionError("Method " + ((String) this.f6b) + " not supported for object " + sSLSocket);
    }

    public void W(String str, Object obj, L1.i iVar) {
        M1.a aVar;
        ByteBuffer a3 = ((M1.n) this.f7c).a(new B.d(18, str, obj));
        if (iVar == null) {
            aVar = null;
        } else {
            aVar = new M1.a(1, this, iVar);
        }
        ((M1.f) this.f5a).h((String) this.f6b, a3, aVar);
    }

    public void X(SSLSocket sSLSocket, Object... objArr) {
        try {
            Method Q2 = Q(sSLSocket.getClass());
            if (Q2 != null) {
                try {
                    Q2.invoke(sSLSocket, objArr);
                } catch (IllegalAccessException unused) {
                }
            }
        } catch (InvocationTargetException e3) {
            Throwable targetException = e3.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object Y(SSLSocket sSLSocket, Object... objArr) {
        try {
            return V(sSLSocket, objArr);
        } catch (InvocationTargetException e3) {
            Throwable targetException = e3.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public boolean Z(Z0.h hVar) {
        C0194v c0194v = (C0194v) this.f6b;
        if (c0194v.f2387g.f2393b.n(hVar)) {
            return true;
        }
        for (C0193u c0193u : c0194v.d.values()) {
            c0193u.getClass();
            boolean z3 = false;
            Q0.d g3 = c0193u.f2381b.g(new C0177d(hVar, 0));
            if (((Iterator) g3.f1312b).hasNext()) {
                z3 = ((C0177d) g3.next()).f2328a.equals(hVar);
                continue;
            }
            if (z3) {
                return true;
            }
        }
        C0173z c0173z = (C0173z) this.f5a;
        if (c0173z != null && c0173z.n(hVar)) {
            return true;
        }
        return false;
    }

    @Override // Y0.C
    public void a(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Q0.c cVar = Z0.g.f2645a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            arrayList2.add(n1.C.p(hVar.f2648a));
            cVar = cVar.l(hVar, Z0.k.h(hVar, Z0.n.f2661b));
        }
        List emptyList = Collections.emptyList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ArrayList arrayList3 = new ArrayList(emptyList);
            for (int i3 = 0; it2.hasNext() && i3 < 900 - emptyList.size(); i3++) {
                arrayList3.add(it2.next());
            }
            Object[] array = arrayList3.toArray();
            ((O) this.f5a).o0("DELETE FROM remote_documents WHERE path IN (" + ((Object) d1.r.i("?", array.length, ", ")) + ")", array);
        }
        ((InterfaceC0179f) this.f7c).h(cVar);
    }

    @Override // Y0.InterfaceC0175b
    public void b(int i3, HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            Z0.h hVar = (Z0.h) entry.getKey();
            AbstractC0230h abstractC0230h = (AbstractC0230h) entry.getValue();
            if (abstractC0230h != null) {
                Z0.m mVar = hVar.f2648a;
                String g3 = mVar.g(mVar.f2642a.size() - 2);
                Z0.m mVar2 = hVar.f2648a;
                ((O) this.f5a).o0("INSERT OR REPLACE INTO document_overlays (uid, collection_group, collection_path, document_id, largest_batch_id, overlay_mutation) VALUES (?, ?, ?, ?, ?, ?)", (String) this.f7c, g3, n1.C.p((Z0.m) mVar2.k()), mVar2.f(), Integer.valueOf(i3), ((C0173z) ((D1.i) this.f6b).f393b).M(abstractC0230h).d());
            } else {
                Locale locale = Locale.US;
                throw new NullPointerException("null value for key: " + hVar);
            }
        }
    }

    public void b0() {
        boolean z3;
        if (((ScheduledFuture) this.f6b) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Caller should have verified scheduledFuture is non-null.", z3, new Object[0]);
        this.f6b = null;
        AbstractC0708h.B("Delayed task not found.", ((C0514f) this.f7c).f4648b.remove(this), new Object[0]);
    }

    @Override // Y0.C
    public void c(Z0.k kVar, Z0.n nVar) {
        AbstractC0708h.B("Cannot add document to the RemoteDocumentCache with a read time of zero", !nVar.equals(Z0.n.f2661b), new Object[0]);
        C0344a E3 = b1.b.E();
        boolean e3 = kVar.e();
        C0173z c0173z = (C0173z) ((D1.i) this.f6b).f393b;
        Z0.h hVar = kVar.f2653a;
        if (e3) {
            b1.c A3 = b1.d.A();
            String L3 = c0173z.L(hVar);
            A3.d();
            b1.d.v((b1.d) A3.f4420b, L3);
            com.google.protobuf.F0 P2 = C0173z.P(kVar.f2655c.f2662a);
            A3.d();
            b1.d.w((b1.d) A3.f4420b, P2);
            E3.d();
            b1.b.w((b1.b) E3.f4420b, (b1.d) A3.b());
        } else if (kVar.d()) {
            C0677p C3 = n1.r.C();
            String L4 = c0173z.L(hVar);
            C3.d();
            n1.r.v((n1.r) C3.f4420b, L4);
            Map y3 = kVar.f2656e.b().N().y();
            C3.d();
            n1.r.w((n1.r) C3.f4420b).putAll(y3);
            com.google.protobuf.F0 P3 = C0173z.P(kVar.f2655c.f2662a);
            C3.d();
            n1.r.x((n1.r) C3.f4420b, P3);
            E3.d();
            b1.b.x((b1.b) E3.f4420b, (n1.r) C3.b());
        } else if (V.c(kVar.f2654b, 4)) {
            b1.h A4 = b1.i.A();
            String L5 = c0173z.L(hVar);
            A4.d();
            b1.i.v((b1.i) A4.f4420b, L5);
            com.google.protobuf.F0 P4 = C0173z.P(kVar.f2655c.f2662a);
            A4.d();
            b1.i.w((b1.i) A4.f4420b, P4);
            E3.d();
            b1.b.y((b1.b) E3.f4420b, (b1.i) A4.b());
        } else {
            AbstractC0708h.r("Cannot encode invalid document %s", kVar);
            throw null;
        }
        boolean c3 = V.c(kVar.f2657f, 2);
        E3.d();
        b1.b.v((b1.b) E3.f4420b, c3);
        String p3 = n1.C.p(hVar.f2648a);
        Integer valueOf = Integer.valueOf(hVar.f2648a.f2642a.size());
        q qVar = nVar.f2662a;
        ((O) this.f5a).o0("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, contents) VALUES (?, ?, ?, ?, ?)", p3, valueOf, Long.valueOf(qVar.f780a), Integer.valueOf(qVar.f781b), ((b1.b) E3.b()).d());
        ((InterfaceC0179f) this.f7c).u(hVar.d());
    }

    public void c0(KeyEvent keyEvent) {
        InputConnection inputConnection;
        G g3 = (G) this.f7c;
        if (g3 != null) {
            io.flutter.plugin.editing.j jVar = ((u) g3).f314k;
            boolean z3 = false;
            if (jVar.f5041b.isAcceptingText() && (inputConnection = jVar.f5048j) != null) {
                if (inputConnection instanceof io.flutter.plugin.editing.c) {
                    io.flutter.plugin.editing.c cVar = (io.flutter.plugin.editing.c) inputConnection;
                    if (keyEvent.getAction() == 0) {
                        if (keyEvent.getKeyCode() == 21) {
                            z3 = cVar.d(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 22) {
                            z3 = cVar.d(false, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 19) {
                            z3 = cVar.e(true, keyEvent.isShiftPressed());
                        } else if (keyEvent.getKeyCode() == 20) {
                            z3 = cVar.e(false, keyEvent.isShiftPressed());
                        } else {
                            if (keyEvent.getKeyCode() == 66 || keyEvent.getKeyCode() == 160) {
                                EditorInfo editorInfo = cVar.f5006e;
                                if ((editorInfo.inputType & 131072) == 0) {
                                    cVar.performEditorAction(editorInfo.imeOptions & 255);
                                    z3 = true;
                                }
                            }
                            io.flutter.plugin.editing.f fVar = cVar.d;
                            int selectionStart = Selection.getSelectionStart(fVar);
                            int selectionEnd = Selection.getSelectionEnd(fVar);
                            int unicodeChar = keyEvent.getUnicodeChar();
                            if (selectionStart >= 0 && selectionEnd >= 0 && unicodeChar != 0) {
                                int min = Math.min(selectionStart, selectionEnd);
                                int max = Math.max(selectionStart, selectionEnd);
                                cVar.beginBatchEdit();
                                if (min != max) {
                                    fVar.delete(min, max);
                                }
                                fVar.insert(min, (CharSequence) String.valueOf((char) unicodeChar));
                                int i3 = min + 1;
                                cVar.setSelection(i3, i3);
                                cVar.endBatchEdit();
                                z3 = true;
                            }
                        }
                    }
                } else {
                    z3 = inputConnection.sendKeyEvent(keyEvent);
                }
            }
            if (!z3) {
                HashSet hashSet = (HashSet) this.f6b;
                hashSet.add(keyEvent);
                ((u) g3).getRootView().dispatchKeyEvent(keyEvent);
                if (hashSet.remove(keyEvent)) {
                    Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
                }
            }
        }
    }

    @Override // Y0.B
    public void d(W w3) {
        int i3 = w3.f2320b;
        C0195w c0195w = ((C0194v) this.f6b).f2387g;
        Iterator it = c0195w.f2393b.f0(i3).iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                ((HashSet) this.f7c).add((Z0.h) dVar.next());
            } else {
                c0195w.f2392a.remove(w3.f2319a);
                c0195w.f2393b.g0(w3.f2320b);
                return;
            }
        }
    }

    public void d0(Activity activity, N.k kVar) {
        kotlin.jvm.internal.i.e(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f6b;
        reentrantLock.lock();
        WeakHashMap weakHashMap = (WeakHashMap) this.f7c;
        try {
            if (kVar.equals((N.k) weakHashMap.get(activity))) {
                return;
            }
            N.k kVar2 = (N.k) weakHashMap.put(activity, kVar);
            reentrantLock.unlock();
            Iterator it = ((Q.l) ((C0545i) this.f5a).f4759b).f1304b.iterator();
            while (it.hasNext()) {
                Q.k kVar3 = (Q.k) it.next();
                if (kVar3.f1299a.equals(activity)) {
                    kVar3.f1301c = kVar;
                    kVar3.f1300b.accept(kVar);
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // a2.InterfaceC0316x
    public void e(b0 b0Var) {
        C0307u c0307u = (C0307u) this.f7c;
        AbstractC0582b.c();
        try {
            C0583c c0583c = c0307u.f3282b;
            AbstractC0582b.a();
            AbstractC0582b.b();
            c0307u.f3283c.execute(new C0296q(this, b0Var));
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void e0(ExecutorC0516h executorC0516h, Map map, Cursor cursor) {
        byte[] blob = cursor.getBlob(0);
        int i3 = cursor.getInt(1);
        Executor executor = executorC0516h;
        if (cursor.isLast()) {
            executor = d1.m.f4666b;
        }
        executor.execute(new S1.f(this, blob, i3, map));
    }

    @Override // a2.InterfaceC0316x
    public void f() {
        C0307u c0307u = (C0307u) this.f7c;
        c0 c0Var = (c0) c0307u.f3281a.f2467c;
        c0Var.getClass();
        if (c0Var != c0.f2454a && c0Var != c0.f2455b) {
            AbstractC0582b.c();
            try {
                AbstractC0582b.a();
                AbstractC0582b.b();
                c0307u.f3283c.execute(new C0301s(this));
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th) {
                try {
                    AbstractC0582b.f4952a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public void f0(ExecutorC0516h executorC0516h, final HashMap hashMap, Cursor cursor, final g gVar) {
        final byte[] blob = cursor.getBlob(0);
        final int i3 = cursor.getInt(1);
        final int i4 = cursor.getInt(2);
        Executor executor = executorC0516h;
        if (cursor.isLast()) {
            executor = d1.m.f4666b;
        }
        executor.execute(new Runnable() { // from class: Y0.P
            @Override // java.lang.Runnable
            public final void run() {
                A1.b bVar = A1.b.this;
                byte[] bArr = blob;
                int i5 = i3;
                int i6 = i4;
                A1.g gVar2 = gVar;
                HashMap hashMap2 = hashMap;
                bVar.getClass();
                try {
                    Z0.k j3 = ((D1.i) bVar.f6b).j(b1.b.F(bArr));
                    j3.d = new Z0.n(new J0.q(i6, i5));
                    if (gVar2 == null || ((Boolean) gVar2.apply(j3)).booleanValue()) {
                        synchronized (hashMap2) {
                            hashMap2.put(j3.f2653a, j3);
                        }
                    }
                } catch (com.google.protobuf.Q e3) {
                    AbstractC0708h.r("MaybeDocument failed to parse: %s", e3);
                    throw null;
                }
            }
        });
    }

    @Override // Y0.U
    public void g() {
        b bVar = (b) this.f5a;
        if (bVar != null) {
            bVar.G();
        }
    }

    public void g0(HashMap hashMap, ExecutorC0516h executorC0516h, Z0.m mVar, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        O0.a aVar = new O0.a((O) this.f5a, "SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id IN (", Arrays.asList((String) this.f7c, n1.C.p(mVar)), arrayList, ")");
        while (((Iterator) aVar.f1206f).hasNext()) {
            Cursor k02 = aVar.p().k0();
            while (k02.moveToNext()) {
                try {
                    e0(executorC0516h, hashMap, k02);
                } catch (Throwable th) {
                    if (k02 != null) {
                        try {
                            k02.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            k02.close();
        }
    }

    @Override // Y0.InterfaceC0175b
    public void h(int i3) {
        ((O) this.f5a).o0("DELETE FROM document_overlays WHERE uid = ? AND largest_batch_id = ?", (String) this.f7c, Integer.valueOf(i3));
    }

    public void h0(Serializable serializable, M1.c cVar) {
        M1.a aVar;
        ByteBuffer c3 = ((M1.l) this.f7c).c(serializable);
        if (cVar == null) {
            aVar = null;
        } else {
            aVar = new M1.a(0, this, cVar);
        }
        ((M1.f) this.f5a).h((String) this.f6b, c3, aVar);
    }

    @Override // M1.m
    public void i(B.d dVar, L1.i iVar) {
        Integer num;
        boolean c3;
        String str = (String) dVar.f59b;
        str.getClass();
        j2.i iVar2 = null;
        char c4 = 65535;
        switch (str.hashCode()) {
            case -972798202:
                if (str.equals("isBackgroundModeEnabled")) {
                    c4 = 0;
                    break;
                }
                break;
            case -724480940:
                if (str.equals("enableBackgroundMode")) {
                    c4 = 1;
                    break;
                }
                break;
            case -316023509:
                if (str.equals("getLocation")) {
                    c4 = 2;
                    break;
                }
                break;
            case 128007462:
                if (str.equals("requestService")) {
                    c4 = 3;
                    break;
                }
                break;
            case 171850761:
                if (str.equals("hasPermission")) {
                    c4 = 4;
                    break;
                }
                break;
            case 473496931:
                if (str.equals("changeNotificationOptions")) {
                    c4 = 5;
                    break;
                }
                break;
            case 646862540:
                if (str.equals("serviceEnabled")) {
                    c4 = 6;
                    break;
                }
                break;
            case 746581438:
                if (str.equals("requestPermission")) {
                    c4 = 7;
                    break;
                }
                break;
            case 1149076467:
                if (str.equals("changeSettings")) {
                    c4 = '\b';
                    break;
                }
                break;
        }
        switch (c4) {
            case 0:
                FlutterLocationService flutterLocationService = (FlutterLocationService) this.f6b;
                if (flutterLocationService != null) {
                    iVar.c(Integer.valueOf(flutterLocationService.f4597b ? 1 : 0));
                    return;
                } else {
                    iVar.c(0);
                    return;
                }
            case 1:
                Boolean bool = (Boolean) dVar.h("enable");
                FlutterLocationService flutterLocationService2 = (FlutterLocationService) this.f6b;
                if (flutterLocationService2 != null && bool != null) {
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 29) {
                        AbstractActivityC0042e abstractActivityC0042e = flutterLocationService2.f4598c;
                        if (abstractActivityC0042e != null) {
                            if (m.h.checkSelfPermission(abstractActivityC0042e, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
                                c3 = true;
                            }
                            c3 = false;
                        } else {
                            throw new ActivityNotFoundException();
                        }
                    } else {
                        k kVar = flutterLocationService2.f4599e;
                        if (kVar != null) {
                            c3 = kVar.c();
                        }
                        c3 = false;
                    }
                    if (c3) {
                        if (bool.booleanValue()) {
                            ((FlutterLocationService) this.f6b).c();
                            iVar.c(1);
                            return;
                        }
                        FlutterLocationService flutterLocationService3 = (FlutterLocationService) this.f6b;
                        flutterLocationService3.getClass();
                        Log.d("FlutterLocationService", "Stop service in foreground.");
                        if (i3 >= 24) {
                            c.t(flutterLocationService3);
                        } else {
                            flutterLocationService3.stopForeground(true);
                        }
                        flutterLocationService3.f4597b = false;
                        iVar.c(0);
                        return;
                    } else if (bool.booleanValue()) {
                        FlutterLocationService flutterLocationService4 = (FlutterLocationService) this.f6b;
                        flutterLocationService4.f4600f = iVar;
                        if (i3 >= 29) {
                            AbstractActivityC0042e abstractActivityC0042e2 = flutterLocationService4.f4598c;
                            if (abstractActivityC0042e2 != null) {
                                AbstractC0613e.a(abstractActivityC0042e2, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"}, 641);
                                iVar2 = j2.i.f5311a;
                            }
                            if (iVar2 == null) {
                                throw new ActivityNotFoundException();
                            }
                            return;
                        }
                        k kVar2 = flutterLocationService4.f4599e;
                        if (kVar2 != null) {
                            kVar2.f26n = iVar;
                        }
                        if (kVar2 != null) {
                            kVar2.g();
                        }
                        flutterLocationService4.f4600f = null;
                        return;
                    } else {
                        FlutterLocationService flutterLocationService5 = (FlutterLocationService) this.f6b;
                        flutterLocationService5.getClass();
                        Log.d("FlutterLocationService", "Stop service in foreground.");
                        if (i3 >= 24) {
                            c.t(flutterLocationService5);
                        } else {
                            flutterLocationService5.stopForeground(true);
                        }
                        flutterLocationService5.f4597b = false;
                        iVar.c(0);
                        return;
                    }
                }
                iVar.c(0);
                return;
            case 2:
                k kVar3 = (k) this.f5a;
                kVar3.f28p = iVar;
                if (!kVar3.c()) {
                    ((k) this.f5a).g();
                    return;
                } else {
                    ((k) this.f5a).i();
                    return;
                }
            case 3:
                k kVar4 = (k) this.f5a;
                if (kVar4.f14a != null) {
                    try {
                        if (kVar4.d()) {
                            iVar.c(1);
                            return;
                        }
                        kVar4.f27o = iVar;
                        kVar4.f16c.checkLocationSettings(kVar4.f17e).addOnFailureListener(kVar4.f14a, new g(0, kVar4, iVar));
                        return;
                    } catch (Exception unused) {
                        iVar.a(null, "SERVICE_STATUS_ERROR", "Location service status couldn't be determined");
                        return;
                    }
                }
                iVar.a(null, "MISSING_ACTIVITY", "You should not requestService activation outside of an activity.");
                throw new ActivityNotFoundException();
            case 4:
                if (((k) this.f5a).c()) {
                    iVar.c(1);
                    return;
                } else {
                    iVar.c(0);
                    return;
                }
            case 5:
                try {
                    String str2 = (String) dVar.h("channelName");
                    if (str2 == null) {
                        str2 = "Location background service";
                    }
                    String str3 = str2;
                    String str4 = (String) dVar.h("title");
                    if (str4 == null) {
                        str4 = "Location background service running";
                    }
                    String str5 = str4;
                    String str6 = (String) dVar.h("iconName");
                    if (str6 == null) {
                        str6 = "navigation_empty_icon";
                    }
                    String str7 = str6;
                    String str8 = (String) dVar.h("subtitle");
                    String str9 = (String) dVar.h("description");
                    Boolean bool2 = (Boolean) dVar.h("onTapBringToFront");
                    if (bool2 == null) {
                        bool2 = Boolean.FALSE;
                    }
                    String str10 = (String) dVar.h("color");
                    if (str10 != null) {
                        num = Integer.valueOf(Color.parseColor(str10));
                    } else {
                        num = null;
                    }
                    iVar.c(((FlutterLocationService) this.f6b).a(new o(str3, str5, str7, str8, str9, num, bool2.booleanValue())));
                    return;
                } catch (Exception e3) {
                    iVar.a(null, "CHANGE_NOTIFICATION_OPTIONS_ERROR", "An unexpected error happened during notification options change:" + e3.getMessage());
                    return;
                }
            case 6:
                try {
                    iVar.c(Integer.valueOf(((k) this.f5a).d() ? 1 : 0));
                    return;
                } catch (Exception unused2) {
                    iVar.a(null, "SERVICE_STATUS_ERROR", "Location service status couldn't be determined");
                    return;
                }
            case 7:
                k kVar5 = (k) this.f5a;
                kVar5.f26n = iVar;
                kVar5.g();
                return;
            case '\b':
                try {
                    Long l3 = new Long(((Integer) dVar.h("interval")).intValue());
                    Float f3 = new Float(((Double) dVar.h("distanceFilter")).doubleValue());
                    k kVar6 = (k) this.f5a;
                    kVar6.f23k = (Integer) ((k) this.f5a).f30r.get(((Integer) dVar.h("accuracy")).intValue());
                    kVar6.f21i = l3.longValue();
                    kVar6.f22j = l3.longValue() / 2;
                    kVar6.f24l = f3.floatValue();
                    kVar6.e();
                    kVar6.f();
                    ArrayList arrayList = new ArrayList();
                    LocationRequest locationRequest = kVar6.d;
                    if (locationRequest != null) {
                        arrayList.add(locationRequest);
                    }
                    kVar6.f17e = new v0.l(arrayList, false, false);
                    kVar6.i();
                    iVar.c(1);
                    return;
                } catch (Exception e4) {
                    iVar.a(null, "CHANGE_SETTINGS_ERROR", "An unexcepted error happened during location settings change:" + e4.getMessage());
                    return;
                }
            default:
                iVar.b();
                return;
        }
    }

    public void i0(M1.b bVar) {
        B.d dVar;
        if (bVar == null) {
            dVar = null;
        } else {
            dVar = new B.d(this, bVar, 17, false);
        }
        ((M1.f) this.f5a).f((String) this.f6b, dVar);
    }

    @Override // Y0.C
    public Map j(String str, Z0.b bVar, int i3) {
        List<Z0.m> b3 = ((InterfaceC0179f) this.f7c).b(str);
        ArrayList arrayList = new ArrayList(b3.size());
        for (Z0.m mVar : b3) {
            arrayList.add((Z0.m) mVar.b(str));
        }
        if (arrayList.isEmpty()) {
            return Collections.emptyMap();
        }
        if (arrayList.size() * 9 < 900) {
            return P(arrayList, bVar, i3, null, null);
        }
        HashMap hashMap = new HashMap();
        int i4 = 0;
        while (i4 < arrayList.size()) {
            int i5 = i4 + 100;
            hashMap.putAll(P(arrayList.subList(i4, Math.min(arrayList.size(), i5)), bVar, i3, null, null));
            i4 = i5;
        }
        C0176c c0176c = Z0.b.f2634e;
        X1.b bVar2 = d1.r.f4677a;
        if (hashMap.size() > i3) {
            ArrayList arrayList2 = new ArrayList(hashMap.entrySet());
            Collections.sort(arrayList2, new M(c0176c, 2));
            hashMap = new HashMap();
            for (int i6 = 0; i6 < i3; i6++) {
                hashMap.put(((Map.Entry) arrayList2.get(i6)).getKey(), ((Map.Entry) arrayList2.get(i6)).getValue());
            }
        }
        return hashMap;
    }

    public void j0(M1.m mVar) {
        B.d dVar;
        if (mVar == null) {
            dVar = null;
        } else {
            dVar = new B.d(this, mVar, 19, false);
        }
        ((M1.f) this.f5a).f((String) this.f6b, dVar);
    }

    @Override // Y0.B
    public void k(Z0.h hVar) {
        ((HashSet) this.f7c).remove(hVar);
    }

    public Cursor k0() {
        N n3 = (N) this.f7c;
        String str = (String) this.f6b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f5a;
        if (n3 != null) {
            return sQLiteDatabase.rawQueryWithFactory(n3, str, null, null);
        }
        return sQLiteDatabase.rawQuery(str, null);
    }

    @Override // Y0.C
    public HashMap l(W0.C c3, Z0.b bVar, Set set, D d3) {
        return P(Collections.singletonList(c3.f1776f), bVar, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, new g(14, c3, set), d3);
    }

    public synchronized Task l0() {
        Task d3;
        M();
        d3 = ((s) this.f6b).d();
        ((C0514f) this.f7c).f4647a.f4634a.setCorePoolSize(0);
        return d3;
    }

    @Override // Y0.C
    public Z0.k m(Z0.h hVar) {
        return (Z0.k) D(Collections.singletonList(hVar)).get(hVar);
    }

    public void m0() {
        Integer num;
        c.h hVar = (c.h) this.f7c;
        ArrayList arrayList = hVar.d;
        String str = (String) this.f5a;
        if (!arrayList.contains(str) && (num = (Integer) hVar.f3613b.remove(str)) != null) {
            hVar.f3612a.remove(num);
        }
        hVar.f3615e.remove(str);
        HashMap hashMap = hVar.f3616f;
        if (hashMap.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + hashMap.get(str));
            hashMap.remove(str);
        }
        Bundle bundle = hVar.f3617g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
            bundle.remove(str);
        }
        if (hVar.f3614c.get(str) == null) {
            return;
        }
        throw new ClassCastException();
    }

    @Override // Y0.InterfaceC0175b
    public HashMap n(TreeSet treeSet) {
        boolean z3;
        if (treeSet.comparator() == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("getOverlays() requires natural order", z3, new Object[0]);
        HashMap hashMap = new HashMap();
        ExecutorC0516h executorC0516h = new ExecutorC0516h();
        Z0.m mVar = Z0.m.f2660b;
        ArrayList arrayList = new ArrayList();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            if (!mVar.equals(hVar.d())) {
                g0(hashMap, executorC0516h, mVar, arrayList);
                mVar = hVar.d();
                arrayList.clear();
            }
            arrayList.add(hVar.f2648a.f());
        }
        g0(hashMap, executorC0516h, mVar, arrayList);
        executorC0516h.a();
        return hashMap;
    }

    public void n0(String str) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            l.B b3 = new l.B((Context) this.f5a);
            a.r();
            NotificationChannel d3 = a.d(str);
            d3.setLockscreenVisibility(0);
            if (i3 >= 26) {
                w.a(b3.f5359a, d3);
            }
        }
    }

    @Override // Y0.B
    public long o() {
        return -1L;
    }

    public void o0(o oVar, boolean z3) {
        Intent intent;
        PendingIntent pendingIntent;
        Intent intent2;
        String str = oVar.f40c;
        Context context = (Context) this.f5a;
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        if (identifier == 0) {
            Context context2 = (Context) this.f5a;
            identifier = context2.getResources().getIdentifier("navigation_empty_icon", "drawable", context2.getPackageName());
        }
        l.m mVar = (l.m) this.f7c;
        String str2 = oVar.f39b;
        mVar.getClass();
        mVar.f5373e = l.m.b(str2);
        mVar.f5387s.icon = identifier;
        mVar.f5374f = l.m.b(oVar.d);
        mVar.f5379k = l.m.b(oVar.f41e);
        this.f7c = mVar;
        Integer num = oVar.f42f;
        if (num != null) {
            mVar.f5384p = num.intValue();
            mVar.f5381m = true;
            mVar.f5382n = true;
        } else {
            mVar.f5384p = 0;
            mVar.f5381m = false;
            mVar.f5382n = true;
        }
        this.f7c = mVar;
        if (oVar.f43g) {
            Context context3 = (Context) this.f5a;
            Intent launchIntentForPackage = context3.getPackageManager().getLaunchIntentForPackage(context3.getPackageName());
            if (launchIntentForPackage != null && (intent2 = launchIntentForPackage.setPackage(null)) != null) {
                intent = intent2.setFlags(270532608);
            } else {
                intent = null;
            }
            if (intent != null) {
                pendingIntent = PendingIntent.getActivity(context3, 0, intent, 67108864);
            } else {
                pendingIntent = null;
            }
            mVar.f5375g = pendingIntent;
        } else {
            mVar.f5375g = null;
        }
        this.f7c = mVar;
        if (z3) {
            Context context4 = (Context) this.f5a;
            l.B b3 = new l.B(context4);
            Notification a3 = ((l.m) this.f7c).a();
            Bundle bundle = a3.extras;
            if (bundle != null && bundle.getBoolean("android.support.useSideChannel")) {
                x xVar = new x(context4.getPackageName(), a3);
                synchronized (l.B.f5357e) {
                    try {
                        if (l.B.f5358f == null) {
                            l.B.f5358f = new ServiceConnectionC0608A(context4.getApplicationContext());
                        }
                        l.B.f5358f.f5353b.obtainMessage(0, xVar).sendToTarget();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                b3.f5359a.cancel(null, 75418);
                return;
            }
            b3.f5359a.notify(null, 75418, a3);
        }
    }

    @Override // a2.InterfaceC0316x
    public void p(C0545i c0545i) {
        C0307u c0307u = (C0307u) this.f7c;
        AbstractC0582b.c();
        try {
            C0583c c0583c = c0307u.f3282b;
            AbstractC0582b.a();
            AbstractC0582b.b();
            c0307u.f3283c.execute(new C0296q(this, c0545i));
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Y0.InterfaceC0175b
    public HashMap q(int i3, int i4, String str) {
        final HashMap hashMap = new HashMap();
        final String[] strArr = new String[1];
        final String[] strArr2 = new String[1];
        final int[] iArr = new int[1];
        final ExecutorC0516h executorC0516h = new ExecutorC0516h();
        O o3 = (O) this.f5a;
        b p02 = o3.p0("SELECT overlay_mutation, largest_batch_id, collection_path, document_id  FROM document_overlays WHERE uid = ? AND collection_group = ? AND largest_batch_id > ? ORDER BY largest_batch_id, collection_path, document_id LIMIT ?");
        p02.F((String) this.f7c, str, Integer.valueOf(i3), Integer.valueOf(i4));
        p02.O(new InterfaceC0517i() { // from class: Y0.D
            @Override // d1.InterfaceC0517i
            public final void accept(Object obj) {
                Cursor cursor = (Cursor) obj;
                A1.b bVar = A1.b.this;
                bVar.getClass();
                iArr[0] = cursor.getInt(1);
                strArr[0] = cursor.getString(2);
                strArr2[0] = cursor.getString(3);
                bVar.e0(executorC0516h, hashMap, cursor);
            }
        });
        if (strArr[0] == null) {
            return hashMap;
        }
        b p03 = o3.p0("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_group = ? AND (collection_path > ? OR (collection_path = ? AND document_id > ?)) AND largest_batch_id = ?");
        String str2 = strArr[0];
        p03.F((String) this.f7c, str, str2, str2, strArr2[0], Integer.valueOf(iArr[0]));
        Cursor k02 = p03.k0();
        while (k02.moveToNext()) {
            try {
                e0(executorC0516h, hashMap, k02);
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        executorC0516h.a();
        return hashMap;
    }

    @Override // Y0.B
    public void r() {
        C0194v c0194v = (C0194v) this.f6b;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((HashSet) this.f7c).iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            if (!Z(hVar)) {
                arrayList.add(hVar);
            }
        }
        c0194v.f2389i.a(arrayList);
        this.f7c = null;
    }

    @Override // Y0.C
    public void s(InterfaceC0179f interfaceC0179f) {
        this.f7c = interfaceC0179f;
    }

    @Override // Y0.U
    public void start() {
        long j3 = C0178e.f2330f;
        this.f5a = ((C0514f) this.f6b).b(EnumC0513e.f4645l, j3, new G1.b(this, 4));
    }

    @Override // Y0.B
    public void t(C0173z c0173z) {
        this.f5a = c0173z;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e(((C0073e) ((AbstractC0065o) this.f7c)).f1144c));
        String str = ((C0066p) task.getResult()).f1021a;
        com.google.android.gms.common.internal.F.h(str);
        firebaseAuth.getClass();
        com.google.android.gms.common.internal.F.e(str);
        String str2 = (String) this.f5a;
        com.google.android.gms.common.internal.F.e(str2);
        C0052b c0052b = (C0052b) this.f6b;
        if (c0052b == null) {
            c0052b = new C0052b(new C0051a());
        }
        String str3 = firebaseAuth.f4360i;
        if (str3 != null) {
            c0052b.f1001j = str3;
        }
        return firebaseAuth.f4356e.zza(str, str2, c0052b);
    }

    @Override // Y0.B
    public void u(Z0.h hVar) {
        if (Z(hVar)) {
            ((HashSet) this.f7c).remove(hVar);
        } else {
            ((HashSet) this.f7c).add(hVar);
        }
    }

    @Override // Y0.InterfaceC0175b
    public C0226d v(Z0.h hVar) {
        String p3 = n1.C.p((Z0.m) hVar.f2648a.k());
        String f3 = hVar.f2648a.f();
        b p02 = ((O) this.f5a).p0("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id = ?");
        p02.F((String) this.f7c, p3, f3);
        Cursor k02 = p02.k0();
        try {
            if (k02.moveToFirst()) {
                C0226d J3 = J(k02.getBlob(0), k02.getInt(1));
                k02.close();
                return J3;
            }
            k02.close();
            return null;
        } catch (Throwable th) {
            if (k02 != null) {
                try {
                    k02.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // Y0.B
    public void w() {
        this.f7c = new HashSet();
    }

    @Override // Y0.InterfaceC0175b
    public HashMap x(Z0.m mVar, int i3) {
        HashMap hashMap = new HashMap();
        ExecutorC0516h executorC0516h = new ExecutorC0516h();
        b p02 = ((O) this.f5a).p0("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND largest_batch_id > ?");
        p02.F((String) this.f7c, n1.C.p(mVar), Integer.valueOf(i3));
        Cursor k02 = p02.k0();
        while (k02.moveToNext()) {
            try {
                e0(executorC0516h, hashMap, k02);
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        executorC0516h.a();
        return hashMap;
    }

    @Override // M1.d
    public void y(ByteBuffer byteBuffer, E1.f fVar) {
        M1.i iVar = (M1.i) this.f7c;
        String str = (String) iVar.f1051c.e(byteBuffer).f59b;
        boolean equals = str.equals("listen");
        AtomicReference atomicReference = (AtomicReference) this.f6b;
        String str2 = iVar.f1050b;
        M1.n nVar = iVar.f1051c;
        M1.h hVar = (M1.h) this.f5a;
        if (equals) {
            M1.g gVar = new M1.g(this);
            if (((M1.g) atomicReference.getAndSet(gVar)) != null) {
                try {
                    hVar.b();
                } catch (RuntimeException e3) {
                    Log.e("EventChannel#" + str2, "Failed to close existing event stream", e3);
                }
            }
            try {
                hVar.a(gVar);
                fVar.a(nVar.d(null));
            } catch (RuntimeException e4) {
                atomicReference.set(null);
                Log.e("EventChannel#" + str2, "Failed to open event stream", e4);
                fVar.a(nVar.h(null, "error", e4.getMessage()));
            }
        } else if (str.equals("cancel")) {
            if (((M1.g) atomicReference.getAndSet(null)) != null) {
                try {
                    hVar.b();
                    fVar.a(nVar.d(null));
                    return;
                } catch (RuntimeException e5) {
                    Log.e("EventChannel#" + str2, "Failed to close event stream", e5);
                    fVar.a(nVar.h(null, "error", e5.getMessage()));
                    return;
                }
            }
            fVar.a(nVar.h(null, "error", "No active stream to cancel"));
        } else {
            fVar.a(null);
        }
    }

    @Override // Y0.B
    public void z(Z0.h hVar) {
        ((HashSet) this.f7c).add(hVar);
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3) {
        this.f5a = obj;
        this.f6b = obj2;
        this.f7c = obj3;
    }

    public /* synthetic */ b(Object obj, Object obj2, boolean z3) {
        this.f7c = obj;
        this.f5a = obj2;
    }

    public /* synthetic */ b(Object obj, String str, Object obj2) {
        this.f5a = str;
        this.f6b = obj2;
        this.f7c = obj;
    }

    public b(M1.f fVar, String str) {
        this((Object) fVar, (Object) str, (Object) M1.s.f1059b);
    }

    public b(int i3) {
        switch (i3) {
            case 13:
                Object obj = new Object();
                T0.U u = new T0.U(6);
                this.f5a = new HashSet();
                this.f6b = obj;
                this.f7c = u;
                return;
            default:
                this.f5a = new ConcurrentLinkedQueue();
                return;
        }
    }

    public b(C0545i c0545i) {
        this.f5a = c0545i;
        this.f6b = new ReentrantLock();
        this.f7c = new WeakHashMap();
    }
}
