package C1;

import M0.AbstractC0068s;
import M0.C0058h;
import N0.C0073e;
import N0.C0076h;
import N0.C0077i;
import N0.C0079k;
import N0.C0083o;
import N0.O;
import Q1.C0087d;
import Q1.C0094k;
import Q1.C0095l;
import Q1.C0098o;
import Q1.InterfaceC0101s;
import a.AbstractC0221a;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import n1.A0;
import n1.H0;
import org.json.JSONException;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final /* synthetic */ class x implements M1.c, O0.e, OnCompleteListener, M1.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f327a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f328b;

    public /* synthetic */ x(Object obj, int i3) {
        this.f327a = i3;
        this.f328b = obj;
    }

    @Override // M1.c
    public void b(Object obj) {
        boolean z3 = false;
        if (obj != null) {
            try {
                z3 = ((JSONObject) obj).getBoolean("handled");
            } catch (JSONException e3) {
                Log.e("KeyEventChannel", "Unable to unpack JSON message: " + e3);
            }
        }
        ((B.b) ((x) this.f328b).f328b).a(z3);
    }

    @Override // O0.e
    public Object c(N0.w wVar) {
        return this.f328b;
    }

    @Override // M1.b
    public void e(Object obj, B.d dVar) {
        Object obj2;
        Task<O> zza;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) obj;
        Q1.I i3 = (Q1.I) arrayList2.get(1);
        String str = (String) arrayList2.get(2);
        C0098o c0098o = new C0098o(arrayList, dVar, 28);
        ((C0094k) ((InterfaceC0101s) this.f328b)).getClass();
        C0076h c0076h = (C0076h) C0094k.f1435c.get((String) arrayList2.get(0));
        if (c0076h == null) {
            c0098o.a(AbstractC0822g.q(new Exception("Resolver not found")));
            return;
        }
        if (i3 != null) {
            obj2 = new M0.y(M0.u.k(i3.f1354a, i3.f1355b));
        } else {
            obj2 = (AbstractC0068s) C0094k.d.get(str);
        }
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e(c0076h.f1159c));
        firebaseAuth.getClass();
        com.google.android.gms.common.internal.F.h(obj2);
        C0077i c0077i = c0076h.f1158b;
        com.google.android.gms.common.internal.F.h(c0077i);
        boolean z3 = obj2 instanceof M0.y;
        C0073e c0073e = c0076h.f1160e;
        if (z3) {
            String str2 = c0077i.f1163b;
            com.google.android.gms.common.internal.F.e(str2);
            C0058h c0058h = new C0058h(firebaseAuth);
            zza = firebaseAuth.f4356e.zza(firebaseAuth.f4353a, c0073e, (M0.y) obj2, str2, c0058h);
        } else if (obj2 instanceof M0.B) {
            String str3 = c0077i.f1163b;
            com.google.android.gms.common.internal.F.e(str3);
            String str4 = firebaseAuth.f4362k;
            C0058h c0058h2 = new C0058h(firebaseAuth);
            zza = firebaseAuth.f4356e.zza(firebaseAuth.f4353a, c0073e, (M0.B) obj2, str3, str4, c0058h2);
        } else {
            throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
        }
        zza.continueWithTask(new C0083o(c0076h, 2)).addOnCompleteListener(new x(c0098o, 23));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [Q1.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [Q1.K, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v101, types: [java.lang.Object, Q1.H] */
    /* JADX WARN: Type inference failed for: r9v26, types: [Q1.z, java.lang.Object] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i3;
        String str;
        String str2 = null;
        Object obj = this.f328b;
        switch (this.f327a) {
            case 4:
                HashMap hashMap = C0087d.f1409i;
                C0098o c0098o = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 5:
                HashMap hashMap2 = C0087d.f1409i;
                C0098o c0098o2 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o2.b();
                    return;
                } else {
                    c0098o2.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 6:
                HashMap hashMap3 = C0087d.f1409i;
                C0098o c0098o3 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o3.c((String) task.getResult());
                    return;
                } else {
                    c0098o3.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 7:
                HashMap hashMap4 = C0087d.f1409i;
                C0098o c0098o4 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o4.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o4.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 8:
                HashMap hashMap5 = C0087d.f1409i;
                C0098o c0098o5 = (C0098o) obj;
                if (task.isSuccessful()) {
                    N0.M m3 = (N0.M) task.getResult();
                    int i4 = m3.f1125a;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            i3 = 4;
                            if (i4 != 2) {
                                if (i4 != 4) {
                                    i3 = 6;
                                    if (i4 != 5) {
                                        if (i4 != 6) {
                                            i3 = 0;
                                        } else {
                                            i3 = 7;
                                        }
                                    }
                                } else {
                                    i3 = 5;
                                }
                            }
                        } else {
                            i3 = 3;
                        }
                    } else {
                        i3 = 2;
                    }
                    E0.a aVar = m3.f1126b;
                    if ((aVar != null && i4 == 1) || i4 == 0) {
                        str2 = aVar.a();
                        str = null;
                    } else if (i4 != 2 && i4 != 5) {
                        str = null;
                    } else {
                        Objects.requireNonNull(aVar);
                        N0.L l3 = (N0.L) aVar;
                        str2 = l3.f484b;
                        str = l3.f1124c;
                    }
                    ?? obj2 = new Object();
                    obj2.f1323a = str2;
                    obj2.f1324b = str;
                    ?? obj3 = new Object();
                    if (i3 != 0) {
                        obj3.f1463a = i3;
                        obj3.f1464b = obj2;
                        c0098o5.c(obj3);
                        return;
                    }
                    throw new IllegalStateException("Nonnull field \"operation\" is null.");
                }
                c0098o5.a(AbstractC0822g.q(task.getException()));
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                HashMap hashMap6 = C0087d.f1409i;
                C0098o c0098o6 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o6.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o6.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                HashMap hashMap7 = C0087d.f1409i;
                C0098o c0098o7 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o7.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o7.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 11:
                HashMap hashMap8 = C0087d.f1409i;
                C0098o c0098o8 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o8.b();
                    return;
                } else {
                    c0098o8.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                HashMap hashMap9 = C0087d.f1409i;
                C0098o c0098o9 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o9.b();
                    return;
                } else {
                    c0098o9.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 13:
                HashMap hashMap10 = C0087d.f1409i;
                C0098o c0098o10 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o10.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o10.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 14:
                HashMap hashMap11 = C0087d.f1409i;
                C0098o c0098o11 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o11.c(((C0079k) task.getResult()).f1171a);
                    return;
                } else {
                    c0098o11.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 15:
                HashMap hashMap12 = C0087d.f1409i;
                C0098o c0098o12 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o12.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o12.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 16:
                HashMap hashMap13 = C0087d.f1409i;
                C0098o c0098o13 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o13.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o13.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                C0098o c0098o14 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o14.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o14.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                C0098o c0098o15 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o15.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o15.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 19:
                C0098o c0098o16 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o16.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o16.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 20:
                C0098o c0098o17 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o17.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                }
                Exception exception = task.getException();
                if (exception.getMessage().contains("User was not linked to an account with the given provider.")) {
                    c0098o17.a(new Q1.r("NO_SUCH_PROVIDER", "User was not linked to an account with the given provider.", null));
                    return;
                } else {
                    c0098o17.a(AbstractC0822g.q(exception));
                    return;
                }
            case 21:
                C0098o c0098o18 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o18.b();
                    return;
                } else {
                    c0098o18.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 22:
                C0098o c0098o19 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o19.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o19.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 23:
                C0098o c0098o20 = (C0098o) obj;
                if (task.isSuccessful()) {
                    c0098o20.c(AbstractC0221a.u((O) task.getResult()));
                    return;
                } else {
                    c0098o20.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 24:
                Q1.x xVar = (Q1.x) obj;
                if (task.isSuccessful()) {
                    String uuid = UUID.randomUUID().toString();
                    C0094k.f1434b.put(uuid, (C0077i) task.getResult());
                    ?? obj4 = new Object();
                    if (uuid != null) {
                        obj4.f1353a = uuid;
                        xVar.a(obj4);
                        return;
                    }
                    throw new IllegalStateException("Nonnull field \"id\" is null.");
                }
                xVar.c(AbstractC0822g.q(task.getException()));
                return;
            case 25:
                Q1.x xVar2 = (Q1.x) obj;
                if (task.isSuccessful()) {
                    xVar2.d();
                    return;
                } else {
                    xVar2.c(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 26:
                Q1.x xVar3 = (Q1.x) obj;
                if (task.isSuccessful()) {
                    xVar3.d();
                    return;
                } else {
                    xVar3.c(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 27:
                Q1.x xVar4 = (Q1.x) obj;
                if (task.isSuccessful()) {
                    xVar4.d();
                    return;
                } else {
                    xVar4.c(AbstractC0822g.q(task.getException()));
                    return;
                }
            default:
                C0098o c0098o21 = (C0098o) obj;
                if (task.isSuccessful()) {
                    N0.A a3 = (N0.A) task.getResult();
                    C0095l.f1436a.put(a3.f1098a, a3);
                    Long valueOf = Long.valueOf(a3.d);
                    Long valueOf2 = Long.valueOf(a3.f1100c);
                    Long valueOf3 = Long.valueOf(a3.f1101e);
                    ?? obj5 = new Object();
                    obj5.f1359a = valueOf;
                    obj5.f1360b = valueOf2;
                    obj5.f1361c = valueOf3;
                    obj5.d = a3.f1099b;
                    String str3 = a3.f1098a;
                    if (str3 != null) {
                        obj5.f1362e = str3;
                        c0098o21.c(obj5);
                        return;
                    }
                    throw new IllegalStateException("Nonnull field \"secretKey\" is null.");
                }
                c0098o21.a(AbstractC0822g.q(task.getException()));
                return;
        }
    }
}
