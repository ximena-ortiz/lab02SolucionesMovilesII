package androidx.lifecycle;

import android.os.Looper;
import g.C0563a;
import h.C0572a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class t extends AbstractC0337m {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3406a;

    /* renamed from: b  reason: collision with root package name */
    public C0572a f3407b;

    /* renamed from: c  reason: collision with root package name */
    public EnumC0336l f3408c;
    public final WeakReference d;

    /* renamed from: e  reason: collision with root package name */
    public int f3409e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3410f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3411g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f3412h;

    /* renamed from: i  reason: collision with root package name */
    public final E2.g f3413i;

    public t(r rVar) {
        new AtomicReference();
        this.f3406a = true;
        this.f3407b = new C0572a();
        EnumC0336l enumC0336l = EnumC0336l.f3399b;
        this.f3408c = enumC0336l;
        this.f3412h = new ArrayList();
        this.d = new WeakReference(rVar);
        this.f3413i = new E2.g(enumC0336l);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.lifecycle.s, java.lang.Object] */
    @Override // androidx.lifecycle.AbstractC0337m
    public final void a(q qVar) {
        p c0329e;
        r rVar;
        ArrayList arrayList = this.f3412h;
        Object obj = null;
        d("addObserver");
        EnumC0336l enumC0336l = this.f3408c;
        EnumC0336l enumC0336l2 = EnumC0336l.f3398a;
        if (enumC0336l != enumC0336l2) {
            enumC0336l2 = EnumC0336l.f3399b;
        }
        ?? obj2 = new Object();
        HashMap hashMap = u.f3414a;
        boolean z3 = qVar instanceof p;
        boolean z4 = qVar instanceof DefaultLifecycleObserver;
        boolean z5 = false;
        if (z3 && z4) {
            c0329e = new C0329e((DefaultLifecycleObserver) qVar, (p) qVar);
        } else if (z4) {
            c0329e = new C0329e((DefaultLifecycleObserver) qVar, null);
        } else if (z3) {
            c0329e = (p) qVar;
        } else {
            Class<?> cls = qVar.getClass();
            if (u.b(cls) == 2) {
                Object obj3 = u.f3415b.get(cls);
                kotlin.jvm.internal.i.b(obj3);
                List list = (List) obj3;
                if (list.size() != 1) {
                    int size = list.size();
                    InterfaceC0331g[] interfaceC0331gArr = new InterfaceC0331g[size];
                    if (size <= 0) {
                        c0329e = new F.a(interfaceC0331gArr, 1);
                    } else {
                        u.a((Constructor) list.get(0), qVar);
                        throw null;
                    }
                } else {
                    u.a((Constructor) list.get(0), qVar);
                    throw null;
                }
            } else {
                c0329e = new C0329e(qVar);
            }
        }
        obj2.f3405b = c0329e;
        obj2.f3404a = enumC0336l2;
        C0572a c0572a = this.f3407b;
        h.c f3 = c0572a.f(qVar);
        if (f3 != null) {
            obj = f3.f4812b;
        } else {
            HashMap hashMap2 = c0572a.f4807e;
            h.c cVar = new h.c(qVar, obj2);
            c0572a.d++;
            h.c cVar2 = c0572a.f4818b;
            if (cVar2 == null) {
                c0572a.f4817a = cVar;
                c0572a.f4818b = cVar;
            } else {
                cVar2.f4813c = cVar;
                cVar.d = cVar2;
                c0572a.f4818b = cVar;
            }
            hashMap2.put(qVar, cVar);
        }
        if (((s) obj) != null || (rVar = (r) this.d.get()) == null) {
            return;
        }
        if (this.f3409e != 0 || this.f3410f) {
            z5 = true;
        }
        EnumC0336l c3 = c(qVar);
        this.f3409e++;
        while (obj2.f3404a.compareTo(c3) < 0 && this.f3407b.f4807e.containsKey(qVar)) {
            arrayList.add(obj2.f3404a);
            C0333i c0333i = EnumC0335k.Companion;
            EnumC0336l enumC0336l3 = obj2.f3404a;
            c0333i.getClass();
            EnumC0335k a3 = C0333i.a(enumC0336l3);
            if (a3 != null) {
                obj2.a(rVar, a3);
                arrayList.remove(arrayList.size() - 1);
                c3 = c(qVar);
            } else {
                throw new IllegalStateException("no event up from " + obj2.f3404a);
            }
        }
        if (!z5) {
            h();
        }
        this.f3409e--;
    }

    @Override // androidx.lifecycle.AbstractC0337m
    public final void b(q qVar) {
        d("removeObserver");
        this.f3407b.g(qVar);
    }

    public final EnumC0336l c(q qVar) {
        h.c cVar;
        EnumC0336l enumC0336l;
        HashMap hashMap = this.f3407b.f4807e;
        EnumC0336l enumC0336l2 = null;
        if (hashMap.containsKey(qVar)) {
            cVar = ((h.c) hashMap.get(qVar)).d;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            enumC0336l = ((s) cVar.f4812b).f3404a;
        } else {
            enumC0336l = null;
        }
        ArrayList arrayList = this.f3412h;
        if (!arrayList.isEmpty()) {
            enumC0336l2 = (EnumC0336l) arrayList.get(arrayList.size() - 1);
        }
        EnumC0336l state1 = this.f3408c;
        kotlin.jvm.internal.i.e(state1, "state1");
        if (enumC0336l == null || enumC0336l.compareTo(state1) >= 0) {
            enumC0336l = state1;
        }
        if (enumC0336l2 == null || enumC0336l2.compareTo(enumC0336l) >= 0) {
            return enumC0336l;
        }
        return enumC0336l2;
    }

    public final void d(String str) {
        if (this.f3406a) {
            C0563a.M().f4794a.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(W0.z.l("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(EnumC0335k event) {
        kotlin.jvm.internal.i.e(event, "event");
        d("handleLifecycleEvent");
        f(event.a());
    }

    public final void f(EnumC0336l enumC0336l) {
        EnumC0336l enumC0336l2 = this.f3408c;
        if (enumC0336l2 == enumC0336l) {
            return;
        }
        EnumC0336l enumC0336l3 = EnumC0336l.f3399b;
        EnumC0336l enumC0336l4 = EnumC0336l.f3398a;
        if (enumC0336l2 == enumC0336l3 && enumC0336l == enumC0336l4) {
            throw new IllegalStateException(("no event down from " + this.f3408c + " in component " + this.d.get()).toString());
        }
        this.f3408c = enumC0336l;
        if (!this.f3410f && this.f3409e == 0) {
            this.f3410f = true;
            h();
            this.f3410f = false;
            if (this.f3408c == enumC0336l4) {
                this.f3407b = new C0572a();
                return;
            }
            return;
        }
        this.f3411g = true;
    }

    public final void g() {
        EnumC0336l enumC0336l = EnumC0336l.f3400c;
        d("setCurrentState");
        f(enumC0336l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
        r7.f3411g = false;
        r7.f3413i.F(r7.f3408c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.t.h():void");
    }
}
