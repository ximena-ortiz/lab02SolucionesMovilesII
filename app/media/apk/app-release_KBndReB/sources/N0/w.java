package N0;

import W0.EnumC0132e;
import Y0.W;
import c1.C0402t;
import c1.C0406x;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzagt;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class w implements O0.c {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1191a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1192b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1193c;
    public Object d;

    /* renamed from: e  reason: collision with root package name */
    public Object f1194e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f1195f;

    public w(J0.h hVar, FirebaseAuth firebaseAuth) {
        Object obj = new Object();
        this.f1191a = new Object();
        this.f1192b = new HashMap();
        this.d = hVar;
        this.f1194e = firebaseAuth;
        this.f1195f = obj;
    }

    @Override // O0.c
    public Object a(Class cls) {
        if (((Set) this.f1191a).contains(O0.r.a(cls))) {
            Object a3 = ((O0.c) this.f1195f).a(cls);
            if (!cls.equals(S0.b.class)) {
                return a3;
            }
            return new O0.l((Set) this.f1194e, (S0.b) a3);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // O0.c
    public Set b(O0.r rVar) {
        if (((Set) this.d).contains(rVar)) {
            return ((O0.c) this.f1195f).b(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Set<" + rVar + ">.");
    }

    @Override // O0.c
    public f1.b c(Class cls) {
        return e(O0.r.a(cls));
    }

    @Override // O0.c
    public O0.p d(O0.r rVar) {
        if (((Set) this.f1193c).contains(rVar)) {
            return ((O0.c) this.f1195f).d(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Deferred<" + rVar + ">.");
    }

    @Override // O0.c
    public f1.b e(O0.r rVar) {
        if (((Set) this.f1192b).contains(rVar)) {
            return ((O0.c) this.f1195f).e(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<" + rVar + ">.");
    }

    @Override // O0.c
    public Object f(O0.r rVar) {
        if (((Set) this.f1191a).contains(rVar)) {
            return ((O0.c) this.f1195f).f(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + rVar + ".");
    }

    @Override // O0.c
    public O0.p g(Class cls) {
        return d(O0.r.a(cls));
    }

    public C0406x h(int i3) {
        HashMap hashMap = (HashMap) this.f1192b;
        C0406x c0406x = (C0406x) hashMap.get(Integer.valueOf(i3));
        if (c0406x == null) {
            C0406x c0406x2 = new C0406x();
            hashMap.put(Integer.valueOf(i3), c0406x2);
            return c0406x2;
        }
        return c0406x;
    }

    public boolean i(int i3) {
        if (j(i3) != null) {
            return true;
        }
        return false;
    }

    public W j(int i3) {
        C0406x c0406x = (C0406x) ((HashMap) this.f1192b).get(Integer.valueOf(i3));
        if (c0406x != null && c0406x.f3785a != 0) {
            return null;
        }
        return (W) ((C0402t) this.f1191a).f3768f.get(Integer.valueOf(i3));
    }

    public void k(int i3, Z0.h hVar, Z0.k kVar) {
        if (!i(i3)) {
            return;
        }
        C0406x h3 = h(i3);
        boolean f3 = ((C0402t) this.f1191a).f3765b.n(i3).f1313a.f(hVar);
        HashMap hashMap = h3.f3786b;
        if (f3) {
            EnumC0132e enumC0132e = EnumC0132e.f1847a;
            h3.f3787c = true;
            hashMap.put(hVar, enumC0132e);
        } else {
            h3.f3787c = true;
            hashMap.remove(hVar);
        }
        Set set = (Set) ((HashMap) this.d).get(hVar);
        if (set == null) {
            set = new HashSet();
            ((HashMap) this.d).put(hVar, set);
        }
        set.add(Integer.valueOf(i3));
        if (kVar != null) {
            ((HashMap) this.f1193c).put(hVar, kVar);
        }
    }

    public void l(int i3) {
        boolean z3;
        HashMap hashMap = (HashMap) this.f1192b;
        if (hashMap.get(Integer.valueOf(i3)) != null && ((C0406x) hashMap.get(Integer.valueOf(i3))).f3785a == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Should only reset active targets", z3, new Object[0]);
        hashMap.put(Integer.valueOf(i3), new C0406x());
        Iterator it = ((C0402t) this.f1191a).f3765b.n(i3).iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                k(i3, (Z0.h) dVar.next(), null);
            } else {
                return;
            }
        }
    }

    public Set m(Class cls) {
        return b(O0.r.a(cls));
    }

    public Task n(String str, Boolean bool) {
        Task q3;
        if (zzae.zzc(str)) {
            str = "*";
        }
        if (!bool.booleanValue() && (q3 = q(str)) != null) {
            return q3;
        }
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f1194e;
        return firebaseAuth.f4356e.zza(firebaseAuth.f4362k, "RECAPTCHA_ENTERPRISE").continueWithTask(new B.d(this, str, 22, false));
    }

    public Task o(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        if (zzae.zzc(str)) {
            str = "*";
        }
        Task q3 = q(str);
        if (bool.booleanValue() || q3 == null) {
            q3 = n(str, bool);
        }
        return q3.continueWithTask(new C0083o(recaptchaAction, 5));
    }

    public boolean p() {
        String zzb;
        zzagt zzagtVar = (zzagt) this.f1193c;
        if (zzagtVar == null || (zzb = zzagtVar.zzb("PHONE_PROVIDER")) == null) {
            return false;
        }
        return zzb.equals("AUDIT");
    }

    public Task q(String str) {
        Task task;
        synchronized (this.f1191a) {
            task = (Task) ((HashMap) this.f1192b).get(str);
        }
        return task;
    }

    public w(O0.b bVar, O0.c cVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (O0.j jVar : bVar.f1209c) {
            int i3 = jVar.f1229c;
            boolean z3 = i3 == 0;
            int i4 = jVar.f1228b;
            O0.r rVar = jVar.f1227a;
            if (z3) {
                if (i4 == 2) {
                    hashSet4.add(rVar);
                } else {
                    hashSet.add(rVar);
                }
            } else if (i3 == 2) {
                hashSet3.add(rVar);
            } else if (i4 == 2) {
                hashSet5.add(rVar);
            } else {
                hashSet2.add(rVar);
            }
        }
        Set set = bVar.f1211f;
        if (!set.isEmpty()) {
            hashSet.add(O0.r.a(S0.b.class));
        }
        this.f1191a = Collections.unmodifiableSet(hashSet);
        this.f1192b = Collections.unmodifiableSet(hashSet2);
        this.f1193c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        Collections.unmodifiableSet(hashSet5);
        this.f1194e = set;
        this.f1195f = cVar;
    }

    public w(Z0.f fVar, C0402t c0402t) {
        this.f1192b = new HashMap();
        this.f1193c = new HashMap();
        this.d = new HashMap();
        this.f1194e = new HashMap();
        this.f1195f = fVar;
        this.f1191a = c0402t;
    }
}
