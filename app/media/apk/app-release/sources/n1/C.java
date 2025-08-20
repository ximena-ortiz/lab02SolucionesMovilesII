package n1;

import W1.C0170w;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzafm;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import com.google.protobuf.C0503x;
import f2.AbstractC0562c;
import f2.C0561b;
import io.flutter.plugins.GeneratedPluginRegistrant;
import j1.C0593a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p0.AbstractC0708h;
import x0.C0829a;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public static volatile Y1.d0 f5471a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile Y1.d0 f5472b;

    /* renamed from: c  reason: collision with root package name */
    public static volatile Y1.d0 f5473c;
    public static volatile Y1.d0 d;

    /* renamed from: e  reason: collision with root package name */
    public static volatile Y1.d0 f5474e;

    /* renamed from: f  reason: collision with root package name */
    public static C0829a f5475f;

    public static final boolean A(String str, u2.a aVar) {
        try {
            boolean booleanValue = ((Boolean) aVar.invoke()).booleanValue();
            if (!booleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return booleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static ArrayList B(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof C0170w) {
            C0170w c0170w = (C0170w) th;
            arrayList.add(c0170w.f2195a);
            arrayList.add(c0170w.getMessage());
            arrayList.add(c0170w.f2196b);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }

    public static C0829a C() {
        C0829a c0829a = f5475f;
        com.google.android.gms.common.internal.F.i(c0829a, "CameraUpdateFactory is not initialized");
        return c0829a;
    }

    public static void f(Object obj, StringBuilder sb) {
        int lastIndexOf;
        if (obj == null) {
            sb.append("null");
            return;
        }
        String simpleName = obj.getClass().getSimpleName();
        if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
            simpleName = simpleName.substring(lastIndexOf + 1);
        }
        sb.append(simpleName);
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
    }

    public static void h(int i3, String str) {
        if (i3 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i3);
    }

    public static O0.b j(String str, String str2) {
        C0593a c0593a = new C0593a(str, str2);
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(O0.r.a(C0593a.class));
        return new O0.b(null, new HashSet(hashSet), new HashSet(hashSet2), 1, new C1.x(c0593a, 3), hashSet3);
    }

    public static C0170w k(String str) {
        return new C0170w("", "channel-error", W0.z.l("Unable to establish connection on channel: ", str, "."));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [Z0.e, Z0.m] */
    public static Z0.m m(String str) {
        boolean z3;
        List list;
        boolean z4;
        int length = str.length();
        if (length >= 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Invalid path \"%s\"", z3, str);
        if (length == 2) {
            if (str.charAt(0) == 1 && str.charAt(1) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            AbstractC0708h.B("Non-empty path \"%s\" had length 2", z4, str);
            list = Collections.emptyList();
        } else {
            int length2 = str.length() - 2;
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int i3 = 0;
            while (i3 < length) {
                int indexOf = str.indexOf(1, i3);
                if (indexOf >= 0 && indexOf <= length2) {
                    int i4 = indexOf + 1;
                    char charAt = str.charAt(i4);
                    if (charAt != 1) {
                        if (charAt != 16) {
                            if (charAt == 17) {
                                sb.append(str.substring(i3, i4));
                            } else {
                                throw new IllegalArgumentException(W0.z.l("Invalid encoded resource path: \"", str, "\""));
                            }
                        } else {
                            sb.append(str.substring(i3, indexOf));
                            sb.append((char) 0);
                        }
                    } else {
                        String substring = str.substring(i3, indexOf);
                        if (sb.length() != 0) {
                            sb.append(substring);
                            substring = sb.toString();
                            sb.setLength(0);
                        }
                        arrayList.add(substring);
                    }
                    i3 = indexOf + 2;
                } else {
                    throw new IllegalArgumentException(W0.z.l("Invalid encoded resource path: \"", str, "\""));
                }
            }
            list = arrayList;
        }
        Z0.m mVar = Z0.m.f2660b;
        if (list.isEmpty()) {
            return Z0.m.f2660b;
        }
        return new Z0.e(list);
    }

    public static void n(ArrayList arrayList) {
        boolean z3;
        boolean z4;
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i3 = 0;
            if (it.hasNext()) {
                O0.b bVar = (O0.b) it.next();
                O0.h hVar = new O0.h(bVar);
                for (O0.r rVar : bVar.f1208b) {
                    if (bVar.d == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    O0.i iVar = new O0.i(rVar, !z4);
                    if (!hashMap.containsKey(iVar)) {
                        hashMap.put(iVar, new HashSet());
                    }
                    Set set = (Set) hashMap.get(iVar);
                    if (!set.isEmpty() && z4) {
                        throw new IllegalArgumentException("Multiple components provide " + rVar + ".");
                    }
                    set.add(hVar);
                }
            } else {
                for (Set<O0.h> set2 : hashMap.values()) {
                    for (O0.h hVar2 : set2) {
                        for (O0.j jVar : hVar2.f1222a.f1209c) {
                            if (jVar.f1229c == 0) {
                                if (jVar.f1228b == 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Set<O0.h> set3 = (Set) hashMap.get(new O0.i(jVar.f1227a, z3));
                                if (set3 != null) {
                                    for (O0.h hVar3 : set3) {
                                        hVar2.f1223b.add(hVar3);
                                        hVar3.f1224c.add(hVar2);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                for (Set set4 : hashMap.values()) {
                    hashSet.addAll(set4);
                }
                HashSet hashSet2 = new HashSet();
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    O0.h hVar4 = (O0.h) it2.next();
                    if (hVar4.f1224c.isEmpty()) {
                        hashSet2.add(hVar4);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    O0.h hVar5 = (O0.h) hashSet2.iterator().next();
                    hashSet2.remove(hVar5);
                    i3++;
                    Iterator it3 = hVar5.f1223b.iterator();
                    while (it3.hasNext()) {
                        O0.h hVar6 = (O0.h) it3.next();
                        hVar6.f1224c.remove(hVar5);
                        if (hVar6.f1224c.isEmpty()) {
                            hashSet2.add(hVar6);
                        }
                    }
                }
                if (i3 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    O0.h hVar7 = (O0.h) it4.next();
                    if (!hVar7.f1224c.isEmpty() && !hVar7.f1223b.isEmpty()) {
                        arrayList2.add(hVar7.f1222a);
                    }
                }
                throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
        }
    }

    public static boolean o(Method method, kotlin.jvm.internal.d dVar) {
        Class a3 = dVar.a();
        kotlin.jvm.internal.i.c(a3, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return method.getReturnType().equals(a3);
    }

    public static String p(Z0.e eVar) {
        StringBuilder sb = new StringBuilder();
        int size = eVar.f2642a.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (sb.length() > 0) {
                sb.append((char) 1);
                sb.append((char) 1);
            }
            String g3 = eVar.g(i3);
            int length = g3.length();
            for (int i4 = 0; i4 < length; i4++) {
                char charAt = g3.charAt(i4);
                if (charAt != 0) {
                    if (charAt != 1) {
                        sb.append(charAt);
                    } else {
                        sb.append((char) 1);
                        sb.append((char) 17);
                    }
                } else {
                    sb.append((char) 1);
                    sb.append((char) 16);
                }
            }
        }
        sb.append((char) 1);
        sb.append((char) 1);
        return sb.toString();
    }

    public static int q(double d3, double d4) {
        if (d3 < d4) {
            return -1;
        }
        int i3 = (d3 > d4 ? 1 : (d3 == d4 ? 0 : -1));
        if (i3 > 0) {
            return 1;
        }
        if (i3 == 0) {
            return 0;
        }
        if (!Double.isNaN(d4)) {
            return -1;
        }
        if (!Double.isNaN(d3)) {
            return 1;
        }
        return 0;
    }

    public static O0.b r(String str, J0.i iVar) {
        Class[] clsArr;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(O0.r.a(C0593a.class));
        for (Class cls : new Class[0]) {
            AbstractC0708h.d(cls, "Null interface");
            hashSet.add(O0.r.a(cls));
        }
        O0.j a3 = O0.j.a(Context.class);
        if (!hashSet.contains(a3.f1227a)) {
            hashSet2.add(a3);
            return new O0.b(null, new HashSet(hashSet), new HashSet(hashSet2), 1, new A1.g(17, str, iVar), hashSet3);
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }

    public static Y1.d0 s() {
        Y1.d0 d0Var = f5473c;
        if (d0Var == null) {
            synchronized (C.class) {
                try {
                    d0Var = f5473c;
                    if (d0Var == null) {
                        E1.b c3 = Y1.d0.c();
                        c3.d = Y1.c0.f2455b;
                        c3.f506g = Y1.d0.b("google.firestore.v1.Firestore", "RunAggregationQuery");
                        c3.f503a = true;
                        N x3 = N.x();
                        C0503x c0503x = AbstractC0562c.f4792a;
                        c3.f504b = new C0561b(x3);
                        c3.f505c = new C0561b(O.v());
                        d0Var = c3.i();
                        f5473c = d0Var;
                    }
                } finally {
                }
            }
        }
        return d0Var;
    }

    public static B.d u(String str, FirebaseAuth firebaseAuth) {
        com.google.android.gms.common.internal.F.e(str);
        com.google.android.gms.common.internal.F.h(firebaseAuth);
        if ("facebook.com".equals(str) && !zzafm.zza(firebaseAuth.f4353a)) {
            throw new IllegalArgumentException("Sign in with Facebook is not supported via this method; the Facebook TOS dictate that you must use the Facebook Android SDK for Facebook login.");
        }
        return new B.d(str, firebaseAuth);
    }

    public static void y(D1.c cVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", D1.c.class).invoke(null, cVar);
        } catch (Exception e3) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + cVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e3);
        }
    }

    public static void z(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.h()) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(com.google.android.gms.common.internal.F.l(status));
        }
    }

    public abstract Intent l(AbstractActivityC0859w abstractActivityC0859w, Intent intent);

    public d0.j t(AbstractActivityC0859w abstractActivityC0859w, Intent intent) {
        return null;
    }

    public abstract View v(int i3);

    public abstract boolean w();

    public abstract Object x(int i3, Intent intent);
}
