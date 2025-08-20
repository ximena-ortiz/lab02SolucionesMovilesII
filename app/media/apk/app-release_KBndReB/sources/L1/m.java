package L1;

import C1.D;
import J0.q;
import N0.C0083o;
import N0.G;
import N0.w;
import Y0.C;
import Y0.InterfaceC0175b;
import Y0.InterfaceC0179f;
import Y0.x;
import Y0.z;
import Y1.P;
import Y1.m0;
import a1.AbstractC0230h;
import a1.C0226d;
import a1.C0228f;
import a1.C0231i;
import a1.C0234l;
import a2.M0;
import a2.U0;
import a2.b2;
import a2.h2;
import a2.j2;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import c1.C0385c;
import c1.C0390h;
import c1.ComponentCallbacks2C0386d;
import c1.EnumC0389g;
import com.example.ubicacion_amigos.R;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p002firebaseauthapi.zzadr;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.maps.android.ui.RotationLayout;
import d1.InterfaceC0517i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import n1.A0;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
import x1.C0834a;
import y.AbstractComponentCallbacksC0856t;
import y.L;
import y.O;
/* loaded from: classes.dex */
public final class m implements Continuation, OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f880a;

    /* renamed from: b  reason: collision with root package name */
    public Object f881b;

    /* renamed from: c  reason: collision with root package name */
    public Object f882c;
    public Object d;

    /* renamed from: g  reason: collision with root package name */
    public Object f883g;

    public /* synthetic */ m(int i3, boolean z3) {
        this.f880a = i3;
    }

    public static Q0.l c(List list, Map map, Comparator comparator) {
        boolean z3;
        m mVar = new m(list, map);
        Collections.sort(list, comparator);
        Q0.k kVar = new Q0.k(list.size());
        int i3 = kVar.f1320b - 1;
        int size = list.size();
        while (i3 >= 0) {
            if ((kVar.f1319a & (1 << i3)) == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int pow = (int) Math.pow(2.0d, i3);
            i3--;
            size -= pow;
            if (z3) {
                mVar.d(2, pow, size);
            } else {
                mVar.d(2, pow, size);
                size -= pow;
                mVar.d(1, pow, size);
            }
        }
        Q0.h hVar = (Q0.j) mVar.d;
        if (hVar == null) {
            hVar = Q0.g.f1315a;
        }
        return new Q0.l(hVar, comparator);
    }

    public void a(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (!((ArrayList) this.f881b).contains(abstractComponentCallbacksC0856t)) {
            synchronized (((ArrayList) this.f881b)) {
                ((ArrayList) this.f881b).add(abstractComponentCallbacksC0856t);
            }
            abstractComponentCallbacksC0856t.f6160k = true;
            return;
        }
        throw new IllegalStateException("Fragment already added: " + abstractComponentCallbacksC0856t);
    }

    public Q0.h b(int i3, int i4) {
        if (i4 == 0) {
            return Q0.g.f1315a;
        }
        Map map = (Map) this.f882c;
        List list = (List) this.f881b;
        if (i4 == 1) {
            Object obj = list.get(i3);
            return new Q0.f(obj, map.get(obj), null, null);
        }
        int i5 = i4 / 2;
        int i6 = i3 + i5;
        Q0.h b3 = b(i3, i5);
        Q0.h b4 = b(i6 + 1, i5);
        Object obj2 = list.get(i6);
        return new Q0.f(obj2, map.get(obj2), b3, b4);
    }

    public void d(int i3, int i4, int i5) {
        Q0.j fVar;
        Q0.h b3 = b(i5 + 1, i4 - 1);
        Object obj = ((List) this.f881b).get(i5);
        Map map = (Map) this.f882c;
        if (i3 == 1) {
            fVar = new Q0.j(obj, map.get(obj), null, b3);
        } else {
            fVar = new Q0.f(obj, map.get(obj), null, b3);
        }
        if (((Q0.j) this.d) == null) {
            this.d = fVar;
            this.f883g = fVar;
            return;
        }
        ((Q0.j) this.f883g).q(fVar);
        this.f883g = fVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, Y0.z] */
    public HashMap e(Map map, Map map2, Set set) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (Z0.k kVar : map.values()) {
            C0226d c0226d = (C0226d) map2.get(kVar.f2653a);
            Z0.h hVar = kVar.f2653a;
            if (set.contains(hVar) && (c0226d == null || (c0226d.f2691b instanceof C0234l))) {
                hashMap.put(hVar, kVar);
            } else if (c0226d != null) {
                AbstractC0230h abstractC0230h = c0226d.f2691b;
                hashMap2.put(hVar, abstractC0230h.d());
                abstractC0230h.a(kVar, abstractC0230h.d(), new q(new Date()));
            } else {
                hashMap2.put(hVar, C0228f.f2692b);
            }
        }
        hashMap2.putAll(v(hashMap));
        HashMap hashMap3 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            ?? obj = new Object();
            obj.f2397a = (Z0.k) entry.getValue();
            obj.f2398b = (C0228f) hashMap2.get(entry.getKey());
            hashMap3.put((Z0.h) entry.getKey(), obj);
        }
        return hashMap3;
    }

    public AbstractComponentCallbacksC0856t f(String str) {
        O o3 = (O) ((HashMap) this.f882c).get(str);
        if (o3 != null) {
            return o3.f6040c;
        }
        return null;
    }

    public AbstractComponentCallbacksC0856t g(String str) {
        for (O o3 : ((HashMap) this.f882c).values()) {
            if (o3 != null) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = o3.f6040c;
                if (!str.equals(abstractComponentCallbacksC0856t.f6154e)) {
                    abstractComponentCallbacksC0856t = abstractComponentCallbacksC0856t.u.f5991c.g(str);
                }
                if (abstractComponentCallbacksC0856t != null) {
                    return abstractComponentCallbacksC0856t;
                }
            }
        }
        return null;
    }

    public ArrayList h() {
        ArrayList arrayList = new ArrayList();
        for (O o3 : ((HashMap) this.f882c).values()) {
            if (o3 != null) {
                arrayList.add(o3);
            }
        }
        return arrayList;
    }

    public ArrayList i() {
        ArrayList arrayList = new ArrayList();
        for (O o3 : ((HashMap) this.f882c).values()) {
            if (o3 != null) {
                arrayList.add(o3.f6040c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public Q0.c j(Iterable iterable) {
        return n(((C) this.f881b).D(iterable), new HashSet());
    }

    public Q0.c k(W0.C c3, Z0.b bVar, D d) {
        HashMap x3 = ((InterfaceC0175b) this.d).x(c3.f1776f, bVar.f2637c);
        HashMap l3 = ((C) this.f881b).l(c3, bVar, x3.keySet(), d);
        for (Map.Entry entry : x3.entrySet()) {
            if (!l3.containsKey(entry.getKey())) {
                l3.put((Z0.h) entry.getKey(), Z0.k.g((Z0.h) entry.getKey()));
            }
        }
        Q0.c cVar = Z0.g.f2645a;
        for (Map.Entry entry2 : l3.entrySet()) {
            C0226d c0226d = (C0226d) x3.get(entry2.getKey());
            if (c0226d != null) {
                C0228f c0228f = C0228f.f2692b;
                q qVar = new q(new Date());
                c0226d.f2691b.a((Z0.k) entry2.getValue(), c0228f, qVar);
            }
            if (c3.g((Z0.k) entry2.getValue())) {
                cVar = cVar.l((Z0.h) entry2.getKey(), (Z0.k) entry2.getValue());
            }
        }
        return cVar;
    }

    public Q0.c l(W0.C c3, Z0.b bVar, D d) {
        Z0.k m3;
        boolean e3 = c3.e();
        Z0.m mVar = c3.f1776f;
        if (e3) {
            Q0.b bVar2 = Z0.g.f2645a;
            Z0.h hVar = new Z0.h(mVar);
            C0226d v3 = ((InterfaceC0175b) this.d).v(hVar);
            if (v3 != null && !(v3.f2691b instanceof C0234l)) {
                m3 = Z0.k.g(hVar);
            } else {
                m3 = ((C) this.f881b).m(hVar);
            }
            if (v3 != null) {
                v3.f2691b.a(m3, C0228f.f2692b, new q(new Date()));
            }
            if (m3.d()) {
                return bVar2.l(m3.f2653a, m3);
            }
            return bVar2;
        }
        String str = c3.f1777g;
        if (str != null) {
            AbstractC0708h.B("Currently we only support collection group queries at the root.", mVar.h(), new Object[0]);
            Q0.c cVar = Z0.g.f2645a;
            for (Z0.m mVar2 : ((InterfaceC0179f) this.f883g).b(str)) {
                for (Map.Entry entry : k(new W0.C((Z0.m) mVar2.b(str), null, c3.f1775e, c3.f1772a, c3.f1778h, c3.f1779i, c3.f1780j, c3.f1781k), bVar, d)) {
                    cVar = cVar.l((Z0.h) entry.getKey(), (Z0.k) entry.getValue());
                }
            }
            return cVar;
        }
        return k(c3, bVar, d);
    }

    public List m() {
        ArrayList arrayList;
        if (((ArrayList) this.f881b).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.f881b)) {
            arrayList = new ArrayList((ArrayList) this.f881b);
        }
        return arrayList;
    }

    public Q0.c n(Map map, HashSet hashSet) {
        HashMap hashMap = new HashMap();
        s(hashMap, map.keySet());
        Q0.c cVar = Z0.g.f2645a;
        for (Map.Entry entry : e(map, hashMap, hashSet).entrySet()) {
            cVar = cVar.l((Z0.h) entry.getKey(), ((z) entry.getValue()).f2397a);
        }
        return cVar;
    }

    public boolean o() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) this.f881b).getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        String message;
        boolean isSuccessful = task.isSuccessful();
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f882c;
        if (isSuccessful && task.getResult() != null && !TextUtils.isEmpty(((IntegrityTokenResponse) task.getResult()).token())) {
            taskCompletionSource.setResult(new G(null, ((IntegrityTokenResponse) task.getResult()).token(), null));
            return;
        }
        if (task.getException() == null) {
            message = "";
        } else {
            message = task.getException().getMessage();
        }
        Log.e("o", "Play Integrity Token fetch failed, falling back to Recaptcha" + message);
        ((C0083o) this.f881b).getClass();
        C0083o.b((FirebaseAuth) this.d, (Activity) this.f883g, taskCompletionSource);
    }

    public void p(O o3) {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = o3.f6040c;
        String str = abstractComponentCallbacksC0856t.f6154e;
        HashMap hashMap = (HashMap) this.f882c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(abstractComponentCallbacksC0856t.f6154e, o3);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + abstractComponentCallbacksC0856t);
        }
    }

    public void q(O o3) {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = o3.f6040c;
        if (abstractComponentCallbacksC0856t.f6136B) {
            ((L) this.f883g).e(abstractComponentCallbacksC0856t);
        }
        HashMap hashMap = (HashMap) this.f882c;
        if (hashMap.get(abstractComponentCallbacksC0856t.f6154e) == o3 && ((O) hashMap.put(abstractComponentCallbacksC0856t.f6154e, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + abstractComponentCallbacksC0856t);
        }
    }

    public void r(m0 m0Var) {
        synchronized (this.f881b) {
            try {
                if (((m0) this.d) != null) {
                    return;
                }
                this.d = m0Var;
                boolean isEmpty = ((HashSet) this.f882c).isEmpty();
                if (isEmpty) {
                    ((U0) this.f883g).f2925H.e(m0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s(Map map, Set set) {
        TreeSet treeSet = new TreeSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            if (!map.containsKey(hVar)) {
                treeSet.add(hVar);
            }
        }
        map.putAll(((InterfaceC0175b) this.d).n(treeSet));
    }

    public void t(boolean z3) {
        EnumC0389g enumC0389g;
        synchronized (((ArrayList) this.f883g)) {
            try {
                Iterator it = ((ArrayList) this.f883g).iterator();
                while (it.hasNext()) {
                    InterfaceC0517i interfaceC0517i = (InterfaceC0517i) it.next();
                    if (z3) {
                        enumC0389g = EnumC0389g.f3721b;
                    } else {
                        enumC0389g = EnumC0389g.f3720a;
                    }
                    interfaceC0517i.accept(enumC0389g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f880a) {
            case 1:
                RecaptchaAction recaptchaAction = (RecaptchaAction) this.f882c;
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.d;
                String str = (String) this.f881b;
                C0083o c0083o = (C0083o) this.f883g;
                if (task.isSuccessful()) {
                    return Tasks.forResult(task.getResult());
                }
                Exception exception = task.getException();
                F.h(exception);
                if (zzadr.zzd(exception)) {
                    if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
                        Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(recaptchaAction)));
                    }
                    if (firebaseAuth.n() == null) {
                        w wVar = new w(firebaseAuth.f4353a, firebaseAuth);
                        synchronized (firebaseAuth) {
                            firebaseAuth.f4363l = wVar;
                        }
                    }
                    w n3 = firebaseAuth.n();
                    Task o3 = n3.o(str, Boolean.FALSE, recaptchaAction);
                    return o3.continueWithTask(c0083o).continueWithTask(new m(str, n3, recaptchaAction, c0083o, 2));
                }
                String valueOf = String.valueOf(recaptchaAction);
                String message = exception.getMessage();
                Log.e("RecaptchaCallWrapper", "Initial task failed for action " + valueOf + "with exception - " + message);
                return Tasks.forException(exception);
            default:
                if (!task.isSuccessful()) {
                    Exception exception2 = task.getException();
                    F.h(exception2);
                    if (zzadr.zzc(exception2)) {
                        boolean isLoggable = Log.isLoggable("RecaptchaCallWrapper", 4);
                        String str2 = (String) this.f881b;
                        if (isLoggable) {
                            Log.i("RecaptchaCallWrapper", "Invalid token - Refreshing Recaptcha Enterprise config and fetching new token for tenant " + str2);
                        }
                        return ((w) this.f882c).o(str2, Boolean.TRUE, (RecaptchaAction) this.d).continueWithTask((C0083o) this.f883g);
                    }
                    return task;
                }
                return task;
        }
    }

    public void u() {
        AbstractC0832d.s(1, "AndroidConnectivityMonitor", "App has entered the foreground.", new Object[0]);
        if (o()) {
            t(true);
        }
    }

    public HashMap v(Map map) {
        C0228f c0228f;
        ArrayList i3 = ((x) this.f882c).i(map.keySet());
        HashMap hashMap = new HashMap();
        TreeMap treeMap = new TreeMap();
        Iterator it = i3.iterator();
        while (it.hasNext()) {
            C0231i c0231i = (C0231i) it.next();
            Iterator it2 = c0231i.b().iterator();
            while (it2.hasNext()) {
                Z0.h hVar = (Z0.h) it2.next();
                Z0.k kVar = (Z0.k) map.get(hVar);
                if (kVar != null) {
                    if (hashMap.containsKey(hVar)) {
                        c0228f = (C0228f) hashMap.get(hVar);
                    } else {
                        c0228f = C0228f.f2692b;
                    }
                    hashMap.put(hVar, c0231i.a(kVar, c0228f));
                    int i4 = c0231i.f2699a;
                    if (!treeMap.containsKey(Integer.valueOf(i4))) {
                        treeMap.put(Integer.valueOf(i4), new HashSet());
                    }
                    ((Set) treeMap.get(Integer.valueOf(i4))).add(hVar);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : treeMap.descendingMap().entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Z0.h hVar2 : (Set) entry.getValue()) {
                if (!hashSet.contains(hVar2)) {
                    AbstractC0230h c3 = AbstractC0230h.c((Z0.k) map.get(hVar2), (C0228f) hashMap.get(hVar2));
                    if (c3 != null) {
                        hashMap2.put(hVar2, c3);
                    }
                    hashSet.add(hVar2);
                }
            }
            ((InterfaceC0175b) this.d).b(((Integer) entry.getKey()).intValue(), hashMap2);
        }
        return hashMap;
    }

    public void w(Drawable drawable) {
        ViewGroup viewGroup = (ViewGroup) this.f882c;
        viewGroup.setBackgroundDrawable(drawable);
        Rect rect = new Rect();
        drawable.getPadding(rect);
        viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public Bundle x(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f880a = i3;
        this.f881b = obj;
        this.f882c = obj2;
        this.d = obj3;
        this.f883g = obj4;
    }

    public m(int i3) {
        this.f880a = i3;
        switch (i3) {
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                this.f881b = new ArrayList();
                this.f882c = new HashMap();
                this.d = new HashMap();
                return;
            default:
                h2 h2Var = h2.f3171b;
                this.f882c = b2.n();
                this.d = b2.n();
                this.f883g = b2.n();
                this.f881b = h2Var;
                return;
        }
    }

    public m(C0390h c0390h, ArrayList arrayList, List list, TaskCompletionSource taskCompletionSource) {
        this.f880a = 10;
        this.f883g = c0390h;
        this.f881b = arrayList;
        this.f882c = list;
        this.d = taskCompletionSource;
    }

    public m(Context context, int i3) {
        this.f880a = i3;
        switch (i3) {
            case 11:
                this.f881b = context;
                C0834a c0834a = new C0834a(context);
                ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.amu_text_bubble, (ViewGroup) null);
                this.f882c = viewGroup;
                RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
                this.d = rotationLayout;
                this.f883g = (TextView) rotationLayout.findViewById(R.id.amu_text);
                c0834a.f5946c = -1;
                w(c0834a);
                TextView textView = (TextView) this.f883g;
                if (textView != null) {
                    textView.setTextAppearance(context, 2131558411);
                    return;
                }
                return;
            default:
                this.f883g = new ArrayList();
                AbstractC0708h.B("Context must be non-null", context != null, new Object[0]);
                this.f881b = context;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                this.f882c = connectivityManager;
                Application application = (Application) context.getApplicationContext();
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                application.registerActivityLifecycleCallbacks(new C0385c(this, atomicBoolean));
                application.registerComponentCallbacks(new ComponentCallbacks2C0386d(atomicBoolean));
                if (Build.VERSION.SDK_INT >= 24 && connectivityManager != null) {
                    Z1.a aVar = new Z1.a(this, 1);
                    connectivityManager.registerDefaultNetworkCallback(aVar);
                    this.d = new E.g(26, this, aVar);
                    return;
                }
                Z1.b bVar = new Z1.b(this, 1);
                context.registerReceiver(bVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.d = new E.g(27, this, bVar);
                return;
        }
    }

    public m(j2 j2Var, M0 m0) {
        this.f880a = 6;
        this.f883g = j2Var;
        this.f881b = m0;
        String str = (String) j2Var.f3194c;
        Y1.O c3 = ((P) j2Var.f3193b).c(str);
        this.d = c3;
        if (c3 != null) {
            this.f882c = c3.d(m0);
            return;
        }
        throw new IllegalStateException(W0.z.l("Could not find policy '", str, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
    }

    public m(List list, Map map) {
        this.f880a = 4;
        this.f881b = list;
        this.f882c = map;
    }

    public m(String str, String[] strArr, String str2, p pVar) {
        this.f880a = 0;
        this.f881b = str;
        this.d = strArr;
        this.f882c = str2;
        this.f883g = pVar;
    }

    public m(U0 u02) {
        this.f880a = 8;
        this.f883g = u02;
        this.f881b = new Object();
        this.f882c = new HashSet();
    }
}
