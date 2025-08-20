package e0;

import M1.s;
import M1.t;
import N0.A;
import W0.C0133f;
import W0.EnumC0132e;
import W0.I;
import W0.K;
import W0.z;
import W1.InterfaceC0165q;
import Y0.InterfaceC0179f;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Parcel;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.internal.p002firebaseauthapi.zzahs;
import com.google.android.gms.internal.p002firebaseauthapi.zzahy;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import g0.C0565a;
import g0.C0567c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import n1.A0;
import n1.H0;
import o0.InterfaceC0689a;
import o0.InterfaceC0694f;
import p0.AbstractC0708h;
import w0.C0825j;
import y.C0858v;
/* renamed from: e0.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0545i implements M1.d, M1.b, M1.m, Continuation, InterfaceC0165q, InterfaceC0179f, InterfaceC0433u {

    /* renamed from: c  reason: collision with root package name */
    public static C0545i f4757c;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4758a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4759b;

    public /* synthetic */ C0545i(Object obj, int i3) {
        this.f4758a = i3;
        this.f4759b = obj;
    }

    public static final m B(PackageInfo packageInfo, m... mVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            n nVar = new n(packageInfo.signatures[0].toByteArray());
            for (int i3 = 0; i3 < mVarArr.length; i3++) {
                if (mVarArr[i3].equals(nVar)) {
                    return mVarArr[i3];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean C(android.content.pm.PackageInfo r4, boolean r5) {
        /*
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L27
            if (r4 == 0) goto L29
            java.lang.String r2 = "com.android.vending"
            java.lang.String r3 = r4.packageName
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1a
            java.lang.String r2 = r4.packageName
            java.lang.String r3 = "com.google.android.gms"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L27
        L1a:
            android.content.pm.ApplicationInfo r5 = r4.applicationInfo
            if (r5 != 0) goto L20
        L1e:
            r5 = r1
            goto L27
        L20:
            int r5 = r5.flags
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 == 0) goto L1e
            r5 = r0
        L27:
            r2 = r4
            goto L2a
        L29:
            r2 = 0
        L2a:
            if (r4 == 0) goto L48
            android.content.pm.Signature[] r4 = r2.signatures
            if (r4 == 0) goto L48
            if (r5 == 0) goto L39
            e0.m[] r4 = e0.o.f4769a
            e0.m r4 = B(r2, r4)
            goto L45
        L39:
            e0.m[] r4 = e0.o.f4769a
            r4 = r4[r1]
            e0.m[] r5 = new e0.m[r0]
            r5[r1] = r4
            e0.m r4 = B(r2, r5)
        L45:
            if (r4 == 0) goto L48
            return r0
        L48:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0545i.C(android.content.pm.PackageInfo, boolean):boolean");
    }

    public static C0545i w(Context context) {
        F.h(context);
        synchronized (C0545i.class) {
            try {
                if (f4757c == null) {
                    p.a(context);
                    f4757c = new C0545i(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4757c;
    }

    public void A(t.c cVar) {
        C0825j c0825j = (C0825j) this.f4759b;
        c0825j.f5928a = cVar;
        Iterator it = c0825j.f5930c.iterator();
        while (it.hasNext()) {
            ((InterfaceC0694f) it.next()).b();
        }
        c0825j.f5930c.clear();
        c0825j.f5929b = null;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
    public void accept(Object obj, Object obj2) {
        C0565a c0565a = (C0565a) ((C0567c) obj).getService();
        Parcel zaa = c0565a.zaa();
        zac.zad(zaa, (v) this.f4759b);
        c0565a.zad(1, zaa);
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // Y0.InterfaceC0179f
    public List b(String str) {
        HashSet hashSet = (HashSet) ((HashMap) ((d0.j) this.f4759b).f4627b).get(str);
        if (hashSet != null) {
            return new ArrayList(hashSet);
        }
        return Collections.emptyList();
    }

    @Override // Y0.InterfaceC0179f
    public Z0.b d(String str) {
        return Z0.b.d;
    }

    @Override // M1.b
    public void e(Object obj, B.d dVar) {
        A1.b bVar = (A1.b) this.f4759b;
        if (((io.flutter.view.a) bVar.f7c) == null) {
            dVar.b(null);
            return;
        }
        HashMap hashMap = (HashMap) obj;
        String str = (String) hashMap.get("type");
        HashMap hashMap2 = (HashMap) hashMap.get("data");
        str.getClass();
        char c3 = 65535;
        switch (str.hashCode()) {
            case -1140076541:
                if (str.equals("tooltip")) {
                    c3 = 0;
                    break;
                }
                break;
            case -649620375:
                if (str.equals("announce")) {
                    c3 = 1;
                    break;
                }
                break;
            case 114595:
                if (str.equals("tap")) {
                    c3 = 2;
                    break;
                }
                break;
            case 97604824:
                if (str.equals("focus")) {
                    c3 = 3;
                    break;
                }
                break;
            case 114203431:
                if (str.equals("longPress")) {
                    c3 = 4;
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                String str2 = (String) hashMap2.get("message");
                if (str2 != null) {
                    io.flutter.view.a aVar = (io.flutter.view.a) bVar.f7c;
                    if (Build.VERSION.SDK_INT >= 28) {
                        aVar.getClass();
                        break;
                    } else {
                        io.flutter.view.j jVar = (io.flutter.view.j) aVar.f5130a;
                        AccessibilityEvent d = jVar.d(0, 32);
                        d.getText().add(str2);
                        jVar.h(d);
                        break;
                    }
                }
                break;
            case 1:
                String str3 = (String) hashMap2.get("message");
                if (str3 != null) {
                    ((io.flutter.view.j) ((io.flutter.view.a) bVar.f7c).f5130a).f5211a.announceForAccessibility(str3);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) hashMap.get("nodeId");
                if (num != null) {
                    ((io.flutter.view.j) ((io.flutter.view.a) bVar.f7c).f5130a).g(num.intValue(), 1);
                    break;
                }
                break;
            case 3:
                Integer num2 = (Integer) hashMap.get("nodeId");
                if (num2 != null) {
                    ((io.flutter.view.j) ((io.flutter.view.a) bVar.f7c).f5130a).g(num2.intValue(), 8);
                    break;
                }
                break;
            case 4:
                Integer num3 = (Integer) hashMap.get("nodeId");
                if (num3 != null) {
                    ((io.flutter.view.j) ((io.flutter.view.a) bVar.f7c).f5130a).g(num3.intValue(), 2);
                    break;
                }
                break;
        }
        dVar.b(null);
    }

    @Override // Y0.InterfaceC0179f
    public Z0.b f(I i3) {
        return Z0.b.d;
    }

    @Override // W1.InterfaceC0165q
    public void g(ArrayList arrayList) {
        ((u1.b) this.f4759b).f5832a = arrayList;
        if (!arrayList.isEmpty()) {
            return;
        }
        throw new IllegalArgumentException("No input points.");
    }

    @Override // M1.m
    public void i(B.d dVar, L1.i iVar) {
        String str = (String) dVar.f59b;
        str.getClass();
        L1.j jVar = (L1.j) this.f4759b;
        if (!str.equals("get")) {
            if (!str.equals("put")) {
                iVar.b();
                return;
            }
            jVar.f871b = (byte[]) dVar.f60c;
            iVar.c(null);
            return;
        }
        jVar.f874f = true;
        if (!jVar.f873e && jVar.f870a) {
            jVar.d = iVar;
        } else {
            iVar.c(L1.j.a(jVar.f871b));
        }
    }

    @Override // Y0.InterfaceC0179f
    public int l(I i3) {
        return 1;
    }

    @Override // W1.InterfaceC0165q
    public void m(K k3) {
        ((u1.b) this.f4759b).f5834c = k3;
    }

    @Override // W1.InterfaceC0165q
    public void n(int i3) {
        ((u1.b) this.f4759b).f5833b = i3;
        if (i3 >= 10 && i3 <= 50) {
            return;
        }
        throw new IllegalArgumentException("Radius not within bounds.");
    }

    @Override // Y0.InterfaceC0179f
    public List o(I i3) {
        return null;
    }

    @Override // W1.InterfaceC0165q
    public void q(double d) {
        ((u1.b) this.f4759b).f5835e = d;
    }

    @Override // Y0.InterfaceC0179f
    public Collection r() {
        return Collections.emptyList();
    }

    @Override // W1.InterfaceC0165q
    public void s(double d) {
        ((u1.b) this.f4759b).d = d;
        if (d >= 0.0d && d <= 1.0d) {
            return;
        }
        throw new IllegalArgumentException("Opacity must be in range [0, 1]");
    }

    @Override // Y0.InterfaceC0179f
    public String t() {
        return null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            F.h(exception);
            return Tasks.forException(exception);
        }
        zzahs zzahsVar = (zzahs) task.getResult();
        if (zzahsVar instanceof zzahy) {
            zzahy zzahyVar = (zzahy) zzahsVar;
            String zzf = zzahyVar.zzf();
            F.e(zzf);
            String zze = zzahyVar.zze();
            F.e(zze);
            int zzc = zzahyVar.zzc();
            int zzb = zzahyVar.zzb();
            long zzd = zzahyVar.zzd();
            String zza = zzahyVar.zza();
            F.e(zza);
            return Tasks.forResult(new A(zzf, zze, zzc, zzb, zzd, zza, (FirebaseAuth) this.f4759b));
        }
        throw new IllegalArgumentException(z.l("Response should be an instance of StartTotpMfaEnrollmentResponse but was ", zzahsVar.getClass().getName(), "."));
    }

    public String toString() {
        String str;
        switch (this.f4758a) {
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                StringBuilder sb = new StringBuilder();
                String[] strArr = (String[]) this.f4759b;
                int length = strArr.length / 2;
                for (int i3 = 0; i3 < length; i3++) {
                    int i4 = i3 * 2;
                    String str2 = null;
                    if (i4 >= 0 && i4 < strArr.length) {
                        str = strArr[i4];
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append(": ");
                    int i5 = i4 + 1;
                    if (i5 >= 0 && i5 < strArr.length) {
                        str2 = strArr[i5];
                    }
                    sb.append(str2);
                    sb.append("\n");
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // Y0.InterfaceC0179f
    public void u(Z0.m mVar) {
        ((d0.j) this.f4759b).o(mVar);
    }

    public void v(C0133f c0133f) {
        Z0.k kVar = c0133f.f1852b;
        Z0.h hVar = kVar.f2653a;
        TreeMap treeMap = (TreeMap) this.f4759b;
        C0133f c0133f2 = (C0133f) treeMap.get(hVar);
        if (c0133f2 == null) {
            treeMap.put(hVar, c0133f);
            return;
        }
        EnumC0132e enumC0132e = EnumC0132e.f1848b;
        EnumC0132e enumC0132e2 = EnumC0132e.d;
        EnumC0132e enumC0132e3 = c0133f2.f1851a;
        EnumC0132e enumC0132e4 = c0133f.f1851a;
        if (enumC0132e4 != enumC0132e && enumC0132e3 == enumC0132e2) {
            treeMap.put(hVar, c0133f);
            return;
        }
        EnumC0132e enumC0132e5 = EnumC0132e.f1847a;
        if (enumC0132e4 == enumC0132e2 && enumC0132e3 != enumC0132e5) {
            treeMap.put(hVar, new C0133f(enumC0132e3, kVar));
            return;
        }
        EnumC0132e enumC0132e6 = EnumC0132e.f1849c;
        if (enumC0132e4 == enumC0132e6 && enumC0132e3 == enumC0132e6) {
            treeMap.put(hVar, new C0133f(enumC0132e6, kVar));
        } else if (enumC0132e4 == enumC0132e6 && enumC0132e3 == enumC0132e) {
            treeMap.put(hVar, new C0133f(enumC0132e, kVar));
        } else if (enumC0132e4 == enumC0132e5 && enumC0132e3 == enumC0132e) {
            treeMap.remove(hVar);
        } else if (enumC0132e4 == enumC0132e5 && enumC0132e3 == enumC0132e6) {
            treeMap.put(hVar, new C0133f(enumC0132e5, c0133f2.f1852b));
        } else if (enumC0132e4 == enumC0132e && enumC0132e3 == enumC0132e5) {
            treeMap.put(hVar, new C0133f(enumC0132e6, kVar));
        } else {
            AbstractC0708h.r("Unsupported combination of changes %s after %s", enumC0132e4, enumC0132e3);
            throw null;
        }
    }

    public InputStream x() {
        InputStream inputStream = (InputStream) this.f4759b;
        this.f4759b = null;
        return inputStream;
    }

    @Override // M1.d
    public void y(ByteBuffer byteBuffer, E1.f fVar) {
        t.f1062b.getClass();
        t.a(byteBuffer);
        ((E1.b) this.f4759b).getClass();
    }

    public void z() {
        ((C0858v) this.f4759b).f6180j.P();
    }

    public C0545i(Context context) {
        this.f4758a = 0;
        this.f4759b = context.getApplicationContext();
    }

    public C0545i(InterfaceC0689a interfaceC0689a) {
        this.f4758a = 20;
        F.h(interfaceC0689a);
        this.f4759b = interfaceC0689a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [M1.m, java.lang.Object] */
    public C0545i(E1.b bVar, int i3) {
        this.f4758a = i3;
        switch (i3) {
            case 8:
                new A1.b((Object) bVar, (Object) "flutter/spellcheck", (Object) s.f1059b).j0(new d0.j(this, 6));
                return;
            default:
                ?? obj = new Object();
                A1.b bVar2 = new A1.b((Object) bVar, (Object) "flutter/navigation", (Object) M1.k.f1055b);
                this.f4759b = bVar2;
                bVar2.j0(obj);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [u1.b, java.lang.Object] */
    public C0545i(int i3) {
        this.f4758a = i3;
        switch (i3) {
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                ?? obj = new Object();
                obj.f5833b = 20;
                obj.f5834c = u1.c.f5836m;
                obj.d = 0.7d;
                obj.f5835e = 0.0d;
                this.f4759b = obj;
                return;
            case 13:
                this.f4759b = new d0.j(11);
                return;
            case 14:
            default:
                this.f4759b = new TreeMap();
                return;
            case 15:
                return;
        }
    }

    public C0545i(d0.j jVar) {
        this.f4758a = 17;
        ArrayList arrayList = (ArrayList) jVar.f4627b;
        this.f4759b = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public C0545i(M1.f fVar) {
        this.f4758a = 5;
        new A1.b((Object) fVar, (Object) "flutter/keyboard", (Object) s.f1059b).j0(new B.d(this));
    }

    @Override // Y0.InterfaceC0179f
    public void k() {
    }

    @Override // Y0.InterfaceC0179f
    public void start() {
    }

    @Override // Y0.InterfaceC0179f
    public void c(I i3) {
    }

    @Override // Y0.InterfaceC0179f
    public void h(Q0.c cVar) {
    }

    @Override // Y0.InterfaceC0179f
    public void j(Z0.a aVar) {
    }

    @Override // Y0.InterfaceC0179f
    public void p(Z0.a aVar) {
    }

    @Override // Y0.InterfaceC0179f
    public void a(String str, Z0.b bVar) {
    }
}
