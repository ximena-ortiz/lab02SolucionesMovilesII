package W1;

import W0.AbstractC0139l;
import W0.C0130c;
import W0.C0131d;
import W0.C0138k;
import W0.EnumC0137j;
import Y0.C0177d;
import Y0.InterfaceC0174a;
import Y0.InterfaceC0179f;
import Y1.C0196a;
import Y1.C0197b;
import a1.AbstractC0225c;
import a1.AbstractC0230h;
import a1.C0223a;
import a1.C0224b;
import a1.C0227e;
import a1.C0228f;
import a1.C0229g;
import a1.C0232j;
import a1.C0233k;
import a1.C0234l;
import a1.C0235m;
import a1.C0236n;
import a1.C0237o;
import a1.InterfaceC0238p;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import b2.C0357m;
import b2.EnumC0358n;
import com.example.ubicacion_amigos.R;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.internal.maps.zzal;
import com.google.android.gms.internal.maps.zzam;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.model.CameraPosition;
import d2.EnumC0521a;
import e0.C0540d;
import e0.C0545i;
import e2.C0555a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import m1.C0632a;
import m1.C0634c;
import m1.EnumC0633b;
import n1.C0648a0;
import n1.C0650b0;
import n1.C0651c;
import n1.C0652c0;
import n1.C0653d;
import n1.C0656e0;
import n1.C0660g0;
import n1.C0664i0;
import n1.C0666j0;
import n1.C0668k0;
import n1.C0670l0;
import n1.C0673n;
import n1.C0674n0;
import n1.C0675o;
import n1.C0676o0;
import n1.C0677p;
import n1.C0678p0;
import n1.C0682u;
import n1.C0683v;
import n1.C0685x;
import n1.C0687z;
import n1.EnumC0654d0;
import n1.EnumC0658f0;
import n1.EnumC0662h0;
import n1.EnumC0686y;
import n1.H0;
import n1.I0;
import n1.K0;
import n1.P0;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
import x0.C0830b;
import x0.C0831c;
import y.AbstractActivityC0859w;
import y.AbstractComponentCallbacksC0856t;
import y0.C0861A;
import y0.C0862B;
/* renamed from: W1.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0173z implements Y0.C, InterfaceC0174a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2206a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2207b;

    /* renamed from: c  reason: collision with root package name */
    public Object f2208c;

    public /* synthetic */ C0173z(int i3, Object obj, Object obj2) {
        this.f2206a = i3;
        this.f2207b = obj;
        this.f2208c = obj2;
    }

    public static C0674n0 K(AbstractC0139l abstractC0139l) {
        EnumC0654d0 enumC0654d0;
        n1.s0 s0Var;
        n1.s0 s0Var2;
        EnumC0662h0 enumC0662h0;
        if (abstractC0139l instanceof C0138k) {
            C0138k c0138k = (C0138k) abstractC0139l;
            EnumC0137j enumC0137j = c0138k.f1872a;
            EnumC0137j enumC0137j2 = EnumC0137j.EQUAL;
            Z0.j jVar = c0138k.f1874c;
            H0 h02 = c0138k.f1873b;
            if (enumC0137j == enumC0137j2 || enumC0137j == EnumC0137j.NOT_EQUAL) {
                n1.r0 A3 = n1.t0.A();
                C0666j0 y3 = C0668k0.y();
                String c3 = jVar.c();
                y3.d();
                C0668k0.v((C0668k0) y3.f4420b, c3);
                A3.d();
                n1.t0.w((n1.t0) A3.f4420b, (C0668k0) y3.b());
                H0 h03 = Z0.o.f2663a;
                if (h02 != null && Double.isNaN(h02.K())) {
                    if (enumC0137j == enumC0137j2) {
                        s0Var2 = n1.s0.IS_NAN;
                    } else {
                        s0Var2 = n1.s0.IS_NOT_NAN;
                    }
                    A3.d();
                    n1.t0.v((n1.t0) A3.f4420b, s0Var2);
                    C0670l0 D3 = C0674n0.D();
                    D3.d();
                    C0674n0.w((C0674n0) D3.f4420b, (n1.t0) A3.b());
                    return (C0674n0) D3.b();
                } else if (h02 != null && h02.R() == 1) {
                    if (enumC0137j == enumC0137j2) {
                        s0Var = n1.s0.IS_NULL;
                    } else {
                        s0Var = n1.s0.IS_NOT_NULL;
                    }
                    A3.d();
                    n1.t0.v((n1.t0) A3.f4420b, s0Var);
                    C0670l0 D4 = C0674n0.D();
                    D4.d();
                    C0674n0.w((C0674n0) D4.f4420b, (n1.t0) A3.b());
                    return (C0674n0) D4.b();
                }
            }
            C0660g0 C3 = C0664i0.C();
            C0666j0 y4 = C0668k0.y();
            String c4 = jVar.c();
            y4.d();
            C0668k0.v((C0668k0) y4.f4420b, c4);
            C3.d();
            C0664i0.v((C0664i0) C3.f4420b, (C0668k0) y4.b());
            switch (enumC0137j.ordinal()) {
                case 0:
                    enumC0662h0 = EnumC0662h0.LESS_THAN;
                    break;
                case 1:
                    enumC0662h0 = EnumC0662h0.LESS_THAN_OR_EQUAL;
                    break;
                case 2:
                    enumC0662h0 = EnumC0662h0.EQUAL;
                    break;
                case 3:
                    enumC0662h0 = EnumC0662h0.NOT_EQUAL;
                    break;
                case 4:
                    enumC0662h0 = EnumC0662h0.GREATER_THAN;
                    break;
                case 5:
                    enumC0662h0 = EnumC0662h0.GREATER_THAN_OR_EQUAL;
                    break;
                case 6:
                    enumC0662h0 = EnumC0662h0.ARRAY_CONTAINS;
                    break;
                case 7:
                    enumC0662h0 = EnumC0662h0.ARRAY_CONTAINS_ANY;
                    break;
                case 8:
                    enumC0662h0 = EnumC0662h0.IN;
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    enumC0662h0 = EnumC0662h0.NOT_IN;
                    break;
                default:
                    AbstractC0708h.r("Unknown operator %d", enumC0137j);
                    throw null;
            }
            C3.d();
            C0664i0.w((C0664i0) C3.f4420b, enumC0662h0);
            C3.d();
            C0664i0.x((C0664i0) C3.f4420b, h02);
            C0670l0 D5 = C0674n0.D();
            D5.d();
            C0674n0.v((C0674n0) D5.f4420b, (C0664i0) C3.b());
            return (C0674n0) D5.b();
        } else if (abstractC0139l instanceof C0131d) {
            C0131d c0131d = (C0131d) abstractC0139l;
            ArrayList arrayList = new ArrayList(Collections.unmodifiableList(c0131d.f1844a).size());
            for (AbstractC0139l abstractC0139l2 : Collections.unmodifiableList(c0131d.f1844a)) {
                arrayList.add(K(abstractC0139l2));
            }
            if (arrayList.size() == 1) {
                return (C0674n0) arrayList.get(0);
            }
            C0652c0 A4 = C0656e0.A();
            int g3 = y.V.g(c0131d.f1845b);
            if (g3 != 0) {
                if (g3 == 1) {
                    enumC0654d0 = EnumC0654d0.OR;
                } else {
                    AbstractC0708h.r("Unrecognized composite filter type.", new Object[0]);
                    throw null;
                }
            } else {
                enumC0654d0 = EnumC0654d0.AND;
            }
            A4.d();
            C0656e0.v((C0656e0) A4.f4420b, enumC0654d0);
            A4.d();
            C0656e0.w((C0656e0) A4.f4420b, arrayList);
            C0670l0 D6 = C0674n0.D();
            D6.d();
            C0674n0.x((C0674n0) D6.f4420b, (C0656e0) A4.b());
            return (C0674n0) D6.b();
        } else {
            AbstractC0708h.r("Unrecognized filter type %s", abstractC0139l.toString());
            throw null;
        }
    }

    public static String O(Z0.f fVar, Z0.m mVar) {
        Z0.e eVar;
        List asList = Arrays.asList("projects", fVar.f2643a, "databases", fVar.f2644b);
        Z0.m mVar2 = Z0.m.f2660b;
        if (asList.isEmpty()) {
            eVar = Z0.m.f2660b;
        } else {
            eVar = new Z0.e(asList);
        }
        return ((Z0.m) ((Z0.m) eVar.b("documents")).a(mVar)).c();
    }

    public static com.google.protobuf.F0 P(J0.q qVar) {
        com.google.protobuf.E0 A3 = com.google.protobuf.F0.A();
        A3.f(qVar.f780a);
        A3.d();
        com.google.protobuf.F0.w((com.google.protobuf.F0) A3.f4420b, qVar.f781b);
        return (com.google.protobuf.F0) A3.b();
    }

    public static Z0.m Q(Z0.m mVar) {
        boolean z3;
        if (mVar.f2642a.size() > 4 && mVar.g(4).equals("documents")) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Tried to deserialize invalid key %s", z3, mVar);
        return (Z0.m) mVar.j();
    }

    public static boolean Y(Z0.m mVar) {
        if (mVar.f2642a.size() < 4 || !mVar.g(0).equals("projects") || !mVar.g(2).equals("databases")) {
            return false;
        }
        return true;
    }

    public static String m0(L2.d dVar) {
        long j3 = dVar.f910b;
        if (j3 <= 64) {
            return dVar.k().c();
        }
        return dVar.l((int) Math.min(j3, 64L)).c() + "...";
    }

    public static AbstractC0139l o(C0674n0 c0674n0) {
        int i3 = 1;
        int ordinal = c0674n0.B().ordinal();
        if (ordinal != 0) {
            EnumC0137j enumC0137j = EnumC0137j.NOT_EQUAL;
            EnumC0137j enumC0137j2 = EnumC0137j.EQUAL;
            if (ordinal != 1) {
                if (ordinal == 2) {
                    n1.t0 C3 = c0674n0.C();
                    Z0.j l3 = Z0.j.l(C3.y().x());
                    int ordinal2 = C3.z().ordinal();
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                if (ordinal2 == 4) {
                                    return C0138k.e(l3, enumC0137j, Z0.o.f2664b);
                                }
                                AbstractC0708h.r("Unrecognized UnaryFilter.operator %d", C3.z());
                                throw null;
                            }
                            return C0138k.e(l3, enumC0137j, Z0.o.f2663a);
                        }
                        return C0138k.e(l3, enumC0137j2, Z0.o.f2664b);
                    }
                    return C0138k.e(l3, enumC0137j2, Z0.o.f2663a);
                }
                AbstractC0708h.r("Unrecognized Filter.filterType %d", c0674n0.B());
                throw null;
            }
            C0664i0 A3 = c0674n0.A();
            Z0.j l4 = Z0.j.l(A3.z().x());
            EnumC0662h0 A4 = A3.A();
            switch (A4.ordinal()) {
                case 1:
                    enumC0137j = EnumC0137j.LESS_THAN;
                    break;
                case 2:
                    enumC0137j = EnumC0137j.LESS_THAN_OR_EQUAL;
                    break;
                case 3:
                    enumC0137j = EnumC0137j.GREATER_THAN;
                    break;
                case 4:
                    enumC0137j = EnumC0137j.GREATER_THAN_OR_EQUAL;
                    break;
                case 5:
                    enumC0137j = enumC0137j2;
                    break;
                case 6:
                    break;
                case 7:
                    enumC0137j = EnumC0137j.ARRAY_CONTAINS;
                    break;
                case 8:
                    enumC0137j = EnumC0137j.IN;
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    enumC0137j = EnumC0137j.ARRAY_CONTAINS_ANY;
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    enumC0137j = EnumC0137j.NOT_IN;
                    break;
                default:
                    AbstractC0708h.r("Unhandled FieldFilter.operator %d", A4);
                    throw null;
            }
            return C0138k.e(l4, enumC0137j, A3.B());
        }
        C0656e0 y3 = c0674n0.y();
        ArrayList arrayList = new ArrayList();
        for (C0674n0 c0674n02 : y3.y()) {
            arrayList.add(o(c0674n02));
        }
        int ordinal3 = y3.z().ordinal();
        if (ordinal3 != 1) {
            if (ordinal3 == 2) {
                i3 = 2;
            } else {
                AbstractC0708h.r("Only AND and OR composite filter types are supported.", new Object[0]);
                throw null;
            }
        }
        return new C0131d(i3, arrayList);
    }

    public static C0232j r(P0 p02, Z0.n nVar) {
        Z0.n u = u(p02.x());
        if (!Z0.n.f2661b.equals(u)) {
            nVar = u;
        }
        int w3 = p02.w();
        ArrayList arrayList = new ArrayList(w3);
        for (int i3 = 0; i3 < w3; i3++) {
            arrayList.add(p02.v(i3));
        }
        return new C0232j(nVar, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static W0.I t(java.lang.String r13, n1.u0 r14) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.C0173z.t(java.lang.String, n1.u0):W0.I");
    }

    public static Z0.n u(com.google.protobuf.F0 f02) {
        if (f02.z() == 0 && f02.y() == 0) {
            return Z0.n.f2661b;
        }
        return new Z0.n(new J0.q(f02.y(), f02.z()));
    }

    public void A(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.A(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void B(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        y.J j3 = (y.J) this.f2207b;
        AbstractActivityC0859w abstractActivityC0859w = j3.f6008v.f6178h;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = j3.f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.B(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void C(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.C(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    @Override // Y0.C
    public HashMap D(Iterable iterable) {
        HashMap hashMap = new HashMap();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            hashMap.put(hVar, m(hVar));
        }
        return hashMap;
    }

    public void E(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.E(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void F(AbstractComponentCallbacksC0856t f3, Bundle bundle, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.F(f3, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void G(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.G(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void H(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.H(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void I(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.I(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void J() {
        Y0.S s2 = new Y0.S(this, 0);
        Cursor rawQuery = ((SQLiteDatabase) this.f2207b).rawQuery("SELECT target_id, target_proto FROM targets", null);
        while (rawQuery.moveToNext()) {
            try {
                s2.accept(rawQuery);
            } catch (Throwable th) {
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        rawQuery.close();
    }

    public String L(Z0.h hVar) {
        return O((Z0.f) this.f2207b, hVar.f2648a);
    }

    public K0 M(AbstractC0230h abstractC0230h) {
        boolean z3;
        n1.L l3;
        com.google.protobuf.G b3;
        I0 N2 = K0.N();
        if (abstractC0230h instanceof C0237o) {
            Z0.h hVar = abstractC0230h.f2696a;
            Z0.l lVar = ((C0237o) abstractC0230h).d;
            C0677p C3 = n1.r.C();
            String L3 = L(hVar);
            C3.d();
            n1.r.v((n1.r) C3.f4420b, L3);
            Map y3 = lVar.b().N().y();
            C3.d();
            n1.r.w((n1.r) C3.f4420b).putAll(y3);
            N2.d();
            K0.x((K0) N2.f4420b, (n1.r) C3.b());
        } else if (abstractC0230h instanceof C0234l) {
            Z0.h hVar2 = abstractC0230h.f2696a;
            Z0.l lVar2 = ((C0234l) abstractC0230h).d;
            C0677p C4 = n1.r.C();
            String L4 = L(hVar2);
            C4.d();
            n1.r.v((n1.r) C4.f4420b, L4);
            Map y4 = lVar2.b().N().y();
            C4.d();
            n1.r.w((n1.r) C4.f4420b).putAll(y4);
            N2.d();
            K0.x((K0) N2.f4420b, (n1.r) C4.b());
            C0682u z4 = C0683v.z();
            Iterator it = ((C0234l) abstractC0230h).f2705e.f2693a.iterator();
            while (it.hasNext()) {
                String c3 = ((Z0.j) it.next()).c();
                z4.d();
                C0683v.v((C0683v) z4.f4420b, c3);
            }
            N2.d();
            K0.v((K0) N2.f4420b, (C0683v) z4.b());
        } else if (abstractC0230h instanceof C0227e) {
            String L5 = L(abstractC0230h.f2696a);
            N2.d();
            K0.z((K0) N2.f4420b, L5);
        } else if (abstractC0230h instanceof a1.q) {
            String L6 = L(abstractC0230h.f2696a);
            N2.d();
            K0.A((K0) N2.f4420b, L6);
        } else {
            AbstractC0708h.r("unknown mutation type %s", abstractC0230h.getClass());
            throw null;
        }
        for (C0229g c0229g : abstractC0230h.f2698c) {
            InterfaceC0238p interfaceC0238p = c0229g.f2695b;
            boolean z5 = interfaceC0238p instanceof C0236n;
            Z0.j jVar = c0229g.f2694a;
            if (z5) {
                C0685x G3 = C0687z.G();
                String c4 = jVar.c();
                G3.d();
                C0687z.w((C0687z) G3.f4420b, c4);
                G3.d();
                C0687z.y((C0687z) G3.f4420b);
                b3 = G3.b();
            } else if (interfaceC0238p instanceof C0224b) {
                C0685x G4 = C0687z.G();
                String c5 = jVar.c();
                G4.d();
                C0687z.w((C0687z) G4.f4420b, c5);
                C0651c B3 = C0653d.B();
                B3.d();
                C0653d.w((C0653d) B3.f4420b, ((C0224b) interfaceC0238p).f2689a);
                G4.d();
                C0687z.v((C0687z) G4.f4420b, (C0653d) B3.b());
                b3 = G4.b();
            } else if (interfaceC0238p instanceof C0223a) {
                C0685x G5 = C0687z.G();
                String c6 = jVar.c();
                G5.d();
                C0687z.w((C0687z) G5.f4420b, c6);
                C0651c B4 = C0653d.B();
                B4.d();
                C0653d.w((C0653d) B4.f4420b, ((C0223a) interfaceC0238p).f2689a);
                G5.d();
                C0687z.x((C0687z) G5.f4420b, (C0653d) B4.b());
                b3 = G5.b();
            } else if (interfaceC0238p instanceof C0233k) {
                C0685x G6 = C0687z.G();
                String c7 = jVar.c();
                G6.d();
                C0687z.w((C0687z) G6.f4420b, c7);
                H0 h02 = ((C0233k) interfaceC0238p).f2704a;
                G6.d();
                C0687z.z((C0687z) G6.f4420b, h02);
                b3 = G6.b();
            } else {
                AbstractC0708h.r("Unknown transform: %s", interfaceC0238p);
                throw null;
            }
            N2.d();
            K0.w((K0) N2.f4420b, (C0687z) b3);
        }
        C0235m c0235m = abstractC0230h.f2697b;
        Z0.n nVar = c0235m.f2707a;
        Boolean bool = c0235m.f2708b;
        if (nVar != null || bool != null) {
            if (nVar == null && bool == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0708h.B("Can't serialize an empty precondition", true ^ z3, new Object[0]);
            n1.K B5 = n1.L.B();
            Z0.n nVar2 = c0235m.f2707a;
            if (nVar2 != null) {
                com.google.protobuf.F0 P2 = P(nVar2.f2662a);
                B5.d();
                n1.L.w((n1.L) B5.f4420b, P2);
                l3 = (n1.L) B5.b();
            } else if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                B5.d();
                n1.L.v((n1.L) B5.f4420b, booleanValue);
                l3 = (n1.L) B5.b();
            } else {
                AbstractC0708h.r("Unknown Precondition", new Object[0]);
                throw null;
            }
            N2.d();
            K0.y((K0) N2.f4420b, l3);
        }
        return (K0) N2.b();
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, java.lang.Iterable] */
    public n1.z0 N(W0.I i3) {
        boolean z3;
        boolean z4;
        n1.y0 A3 = n1.z0.A();
        n1.Z O2 = n1.u0.O();
        Z0.m mVar = i3.d;
        Z0.f fVar = (Z0.f) this.f2207b;
        String str = i3.f1807e;
        if (str != null) {
            if (mVar.f2642a.size() % 2 == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            AbstractC0708h.B("Collection Group queries should be within a document path or root.", z4, new Object[0]);
            String O3 = O(fVar, mVar);
            A3.d();
            n1.z0.w((n1.z0) A3.f4420b, O3);
            C0648a0 z5 = C0650b0.z();
            z5.d();
            C0650b0.v((C0650b0) z5.f4420b, str);
            z5.d();
            C0650b0.w((C0650b0) z5.f4420b);
            O2.d();
            n1.u0.v((n1.u0) O2.f4420b, (C0650b0) z5.b());
        } else {
            if (mVar.f2642a.size() % 2 != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0708h.B("Document queries with filters are not supported.", z3, new Object[0]);
            String O4 = O(fVar, (Z0.m) mVar.k());
            A3.d();
            n1.z0.w((n1.z0) A3.f4420b, O4);
            C0648a0 z6 = C0650b0.z();
            String f3 = mVar.f();
            z6.d();
            C0650b0.v((C0650b0) z6.f4420b, f3);
            O2.d();
            n1.u0.v((n1.u0) O2.f4420b, (C0650b0) z6.b());
        }
        List list = i3.f1806c;
        if (list.size() > 0) {
            C0674n0 K3 = K(new C0131d(1, list));
            O2.d();
            n1.u0.w((n1.u0) O2.f4420b, K3);
        }
        for (W0.A a3 : i3.f1805b) {
            C0676o0 z7 = C0678p0.z();
            if (y.V.c(a3.f1766a, 1)) {
                EnumC0658f0 enumC0658f0 = EnumC0658f0.ASCENDING;
                z7.d();
                C0678p0.w((C0678p0) z7.f4420b, enumC0658f0);
            } else {
                EnumC0658f0 enumC0658f02 = EnumC0658f0.DESCENDING;
                z7.d();
                C0678p0.w((C0678p0) z7.f4420b, enumC0658f02);
            }
            C0666j0 y3 = C0668k0.y();
            String c3 = a3.f1767b.c();
            y3.d();
            C0668k0.v((C0668k0) y3.f4420b, c3);
            z7.d();
            C0678p0.v((C0678p0) z7.f4420b, (C0668k0) y3.b());
            O2.d();
            n1.u0.x((n1.u0) O2.f4420b, (C0678p0) z7.b());
        }
        if (i3.e()) {
            com.google.protobuf.H y4 = com.google.protobuf.I.y();
            int i4 = (int) i3.f1808f;
            y4.d();
            com.google.protobuf.I.v((com.google.protobuf.I) y4.f4420b, i4);
            O2.d();
            n1.u0.A((n1.u0) O2.f4420b, (com.google.protobuf.I) y4.b());
        }
        C0130c c0130c = i3.f1809g;
        if (c0130c != null) {
            C0673n z8 = C0675o.z();
            ?? r5 = c0130c.f1843b;
            z8.d();
            C0675o.v((C0675o) z8.f4420b, r5);
            z8.d();
            C0675o.w((C0675o) z8.f4420b, c0130c.f1842a);
            O2.d();
            n1.u0.y((n1.u0) O2.f4420b, (C0675o) z8.b());
        }
        C0130c c0130c2 = i3.f1810h;
        if (c0130c2 != null) {
            C0673n z9 = C0675o.z();
            ?? r3 = c0130c2.f1843b;
            z9.d();
            C0675o.v((C0675o) z9.f4420b, r3);
            z9.d();
            C0675o.w((C0675o) z9.f4420b, !c0130c2.f1842a);
            O2.d();
            n1.u0.z((n1.u0) O2.f4420b, (C0675o) z9.b());
        }
        A3.d();
        n1.z0.v((n1.z0) A3.f4420b, (n1.u0) O2.b());
        return (n1.z0) A3.b();
    }

    public CameraPosition R() {
        try {
            x0.f fVar = (x0.f) this.f2207b;
            Parcel zzJ = fVar.zzJ(1, fVar.zza());
            CameraPosition cameraPosition = (CameraPosition) zzc.zza(zzJ, CameraPosition.CREATOR);
            zzJ.recycle();
            return cameraPosition;
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public j1.c S() {
        zza zzaVar;
        try {
            x0.f fVar = (x0.f) this.f2207b;
            Parcel zzJ = fVar.zzJ(26, fVar.zza());
            IBinder readStrongBinder = zzJ.readStrongBinder();
            if (readStrongBinder == null) {
                zzaVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
                if (queryLocalInterface instanceof C0830b) {
                    zzaVar = (C0830b) queryLocalInterface;
                } else {
                    zzaVar = new zza(readStrongBinder, "com.google.android.gms.maps.internal.IProjectionDelegate");
                }
            }
            zzJ.recycle();
            return new j1.c(zzaVar, 20);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public String T(String str) {
        Resources resources = (Resources) this.f2207b;
        int identifier = resources.getIdentifier(str, "string", (String) this.f2208c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public D1.i U() {
        zza zzaVar;
        try {
            if (((D1.i) this.f2208c) == null) {
                x0.f fVar = (x0.f) this.f2207b;
                Parcel zzJ = fVar.zzJ(25, fVar.zza());
                IBinder readStrongBinder = zzJ.readStrongBinder();
                if (readStrongBinder == null) {
                    zzaVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof C0831c) {
                        zzaVar = (C0831c) queryLocalInterface;
                    } else {
                        zzaVar = new zza(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    }
                }
                zzJ.recycle();
                this.f2208c = new D1.i(zzaVar, 21);
            }
            return (D1.i) this.f2208c;
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public void V(String str, String str2) {
        int i3 = 0;
        d0.j jVar = (d0.j) this.f2208c;
        jVar.getClass();
        if (!str.isEmpty()) {
            int length = str.length();
            for (int i4 = 0; i4 < length; i4++) {
                char charAt = str.charAt(i4);
                if (charAt <= 31 || charAt >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i4), str));
                }
            }
            if (str2 != null) {
                int length2 = str2.length();
                for (int i5 = 0; i5 < length2; i5++) {
                    char charAt2 = str2.charAt(i5);
                    if (charAt2 <= 31 || charAt2 >= 127) {
                        throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(charAt2), Integer.valueOf(i5), str2));
                    }
                }
                while (true) {
                    ArrayList arrayList = (ArrayList) jVar.f4627b;
                    if (i3 < arrayList.size()) {
                        if (str.equalsIgnoreCase((String) arrayList.get(i3))) {
                            arrayList.remove(i3);
                            arrayList.remove(i3);
                            i3 -= 2;
                        }
                        i3 += 2;
                    } else {
                        arrayList.add(str);
                        arrayList.add(str2.trim());
                        return;
                    }
                }
            } else {
                throw new IllegalArgumentException("value == null");
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    public void W(String[] strArr, Runnable runnable) {
        String str;
        String h3 = W0.z.h(new StringBuilder("["), TextUtils.join(", ", strArr), "]");
        boolean z3 = false;
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str2 = strArr[i3];
            boolean l02 = l0(str2);
            if (i3 == 0) {
                z3 = l02;
            } else if (l02 != z3) {
                String l3 = W0.z.l("Expected all of ", h3, " to either exist or not, but ");
                if (z3) {
                    str = l3 + strArr[0] + " exists and " + str2 + " does not";
                } else {
                    str = l3 + strArr[0] + " does not exist and " + str2 + " does";
                }
                throw new IllegalStateException(str);
            }
        }
        if (!z3) {
            runnable.run();
        } else {
            AbstractC0832d.s(1, "SQLiteSchema", W0.z.l("Skipping migration because all of ", h3, " already exist"), new Object[0]);
        }
    }

    public boolean X() {
        return ((Logger) this.f2207b).isLoggable((Level) this.f2208c);
    }

    public void Z(int i3, int i4, L2.d dVar, int i5, boolean z3) {
        if (X()) {
            ((Logger) this.f2207b).log((Level) this.f2208c, W0.z.q(i3) + " DATA: streamId=" + i4 + " endStream=" + z3 + " length=" + i5 + " bytes=" + m0(dVar));
        }
    }

    @Override // Y0.C
    public void a(ArrayList arrayList) {
        boolean z3;
        if (((InterfaceC0179f) this.f2208c) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("setIndexManager() not called", z3, new Object[0]);
        Q0.c cVar = Z0.g.f2645a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            this.f2207b = ((Q0.c) this.f2207b).n(hVar);
            cVar = cVar.l(hVar, Z0.k.h(hVar, Z0.n.f2661b));
        }
        ((InterfaceC0179f) this.f2208c).h(cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object, L2.d] */
    public void a0(int i3, int i4, EnumC0521a enumC0521a, L2.f fVar) {
        if (X()) {
            StringBuilder sb = new StringBuilder();
            sb.append(W0.z.q(i3));
            sb.append(" GO_AWAY: lastStreamId=");
            sb.append(i4);
            sb.append(" errorCode=");
            sb.append(enumC0521a);
            sb.append(" length=");
            sb.append(fVar.b());
            sb.append(" bytes=");
            ?? obj = new Object();
            fVar.l(obj, fVar.b());
            sb.append(m0(obj));
            ((Logger) this.f2207b).log((Level) this.f2208c, sb.toString());
        }
    }

    @Override // Y0.InterfaceC0174a
    public V0.e b(String str) {
        A1.b p02 = ((Y0.O) this.f2207b).p0("SELECT schema_version, create_time_seconds, create_time_nanos, total_documents,  total_bytes FROM bundles WHERE bundle_id = ?");
        p02.F(str);
        return (V0.e) p02.N(new C0172y(str));
    }

    public void b0(int i3, long j3) {
        if (X()) {
            ((Logger) this.f2207b).log((Level) this.f2208c, W0.z.q(i3) + " PING: ack=false bytes=" + j3);
        }
    }

    @Override // Y0.C
    public void c(Z0.k kVar, Z0.n nVar) {
        boolean z3;
        if (((InterfaceC0179f) this.f2208c) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("setIndexManager() not called", z3, new Object[0]);
        AbstractC0708h.B("Cannot add document to the RemoteDocumentCache with a read time of zero", !nVar.equals(Z0.n.f2661b), new Object[0]);
        Z0.k f3 = kVar.f();
        f3.d = nVar;
        Z0.h hVar = kVar.f2653a;
        this.f2207b = ((Q0.c) this.f2207b).l(hVar, f3);
        ((InterfaceC0179f) this.f2208c).u(hVar.d());
    }

    public void c0(int i3, int i4, EnumC0521a enumC0521a) {
        if (X()) {
            ((Logger) this.f2207b).log((Level) this.f2208c, W0.z.q(i3) + " RST_STREAM: streamId=" + i4 + " errorCode=" + enumC0521a);
        }
    }

    @Override // Y0.InterfaceC0174a
    public V0.i d(String str) {
        A1.b p02 = ((Y0.O) this.f2207b).p0("SELECT read_time_seconds, read_time_nanos, bundled_query_proto FROM named_queries WHERE name = ?");
        p02.F(str);
        return (V0.i) p02.N(new A1.g(13, this, str));
    }

    public void d0(int i3, C1.J j3) {
        EnumC0358n[] values;
        if (X()) {
            StringBuilder sb = new StringBuilder();
            sb.append(W0.z.q(i3));
            sb.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(EnumC0358n.class);
            for (EnumC0358n enumC0358n : EnumC0358n.values()) {
                if (j3.a(enumC0358n.f3573a)) {
                    enumMap.put((EnumMap) enumC0358n, (EnumC0358n) Integer.valueOf(((int[]) j3.f252c)[enumC0358n.f3573a]));
                }
            }
            sb.append(enumMap.toString());
            ((Logger) this.f2207b).log((Level) this.f2208c, sb.toString());
        }
    }

    @Override // Y0.InterfaceC0174a
    public void e(V0.e eVar) {
        Integer valueOf = Integer.valueOf(eVar.f1742b);
        J0.q qVar = eVar.f1743c.f2662a;
        ((Y0.O) this.f2207b).o0("INSERT OR REPLACE INTO bundles (bundle_id, schema_version, create_time_seconds, create_time_nanos, total_documents, total_bytes) VALUES (?, ?, ?, ?, ?, ?)", eVar.f1741a, valueOf, Long.valueOf(qVar.f780a), Integer.valueOf(qVar.f781b), Integer.valueOf(eVar.d), Long.valueOf(eVar.f1744e));
    }

    public void e0(long j3, int i3, int i4) {
        if (X()) {
            ((Logger) this.f2207b).log((Level) this.f2208c, W0.z.q(i3) + " WINDOW_UPDATE: streamId=" + i4 + " windowSizeIncrement=" + j3);
        }
    }

    @Override // Y0.InterfaceC0174a
    public void f(V0.i iVar) {
        EnumC0633b enumC0633b;
        V0.h hVar = iVar.f1756b;
        n1.z0 N2 = ((C0173z) ((D1.i) this.f2208c).f393b).N(hVar.f1753a);
        C0632a B3 = C0634c.B();
        if (y.V.c(hVar.f1754b, 1)) {
            enumC0633b = EnumC0633b.FIRST;
        } else {
            enumC0633b = EnumC0633b.LAST;
        }
        B3.d();
        C0634c.x((C0634c) B3.f4420b, enumC0633b);
        String y3 = N2.y();
        B3.d();
        C0634c.v((C0634c) B3.f4420b, y3);
        n1.u0 z3 = N2.z();
        B3.d();
        C0634c.w((C0634c) B3.f4420b, z3);
        J0.q qVar = iVar.f1757c.f2662a;
        ((Y0.O) this.f2207b).o0("INSERT OR REPLACE INTO named_queries (name, read_time_seconds, read_time_nanos, bundled_query_proto) VALUES (?, ?, ?, ?)", iVar.f1755a, Long.valueOf(qVar.f780a), Integer.valueOf(qVar.f781b), ((C0634c) B3.b()).d());
    }

    public Q0.e f0(int i3) {
        Q0.d g3 = ((Q0.e) this.f2208c).g(new C0177d(Z0.h.b(), i3));
        Q0.e eVar = Z0.h.f2647c;
        while (((Iterator) g3.f1312b).hasNext()) {
            C0177d c0177d = (C0177d) g3.next();
            if (c0177d.f2329b != i3) {
                break;
            }
            eVar = eVar.f(c0177d.f2328a);
        }
        return eVar;
    }

    public void g(Object obj, String str) {
        ((ArrayList) this.f2207b).add(W0.z.g(str, "=", String.valueOf(obj)));
    }

    public Q0.e g0(int i3) {
        Q0.d g3 = ((Q0.e) this.f2208c).g(new C0177d(Z0.h.b(), i3));
        Q0.e eVar = Z0.h.f2647c;
        while (((Iterator) g3.f1312b).hasNext()) {
            C0177d c0177d = (C0177d) g3.next();
            if (c0177d.f2329b != i3) {
                break;
            }
            eVar = eVar.f(c0177d.f2328a);
            this.f2207b = ((Q0.e) this.f2207b).h(c0177d);
            this.f2208c = ((Q0.e) this.f2208c).h(c0177d);
        }
        return eVar;
    }

    public C0861A h(C0862B c0862b) {
        try {
            x0.f fVar = (x0.f) this.f2207b;
            Parcel zza = fVar.zza();
            zzc.zzd(zza, c0862b);
            Parcel zzJ = fVar.zzJ(13, zza);
            zzam zzb = zzal.zzb(zzJ.readStrongBinder());
            zzJ.recycle();
            if (zzb != null) {
                return new C0861A(zzb);
            }
            return null;
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    /*  JADX ERROR: Type inference failed with exception
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, boolean], vars: [r11v0 ??, r11v2 ??, r11v4 ??, r11v3 ??, r11v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.tryToFixIncompatiblePrimitives(TypeInferenceVisitor.java:884)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:109)
        */
    public void h0(int r26) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W1.C0173z.h0(int):void");
    }

    public C0197b i() {
        if (((IdentityHashMap) this.f2208c) != null) {
            for (Map.Entry entry : ((C0197b) this.f2207b).f2442a.entrySet()) {
                if (!((IdentityHashMap) this.f2208c).containsKey(entry.getKey())) {
                    ((IdentityHashMap) this.f2208c).put((C0196a) entry.getKey(), entry.getValue());
                }
            }
            this.f2207b = new C0197b((IdentityHashMap) this.f2208c);
            this.f2208c = null;
        }
        return (C0197b) this.f2207b;
    }

    public void i0(C0196a c0196a, Object obj) {
        if (((IdentityHashMap) this.f2208c) == null) {
            this.f2208c = new IdentityHashMap(1);
        }
        ((IdentityHashMap) this.f2208c).put(c0196a, obj);
    }

    @Override // Y0.C
    public Map j(String str, Z0.b bVar, int i3) {
        throw new UnsupportedOperationException("getAll(String, IndexOffset, int) is not supported.");
    }

    public void j0(boolean z3) {
        try {
            x0.f fVar = (x0.f) this.f2207b;
            Parcel zza = fVar.zza();
            int i3 = zzc.zza;
            zza.writeInt(z3 ? 1 : 0);
            fVar.zzc(18, zza);
        } catch (RemoteException e3) {
            throw new RuntimeException(e3);
        }
    }

    public void k() {
        ((Y1.r0) this.f2207b).f2560b = true;
        ((ScheduledFuture) this.f2208c).cancel(false);
    }

    public boolean k0(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = ((SQLiteDatabase) this.f2207b).rawQuery("PRAGMA table_info(" + str + ")", null);
            int columnIndex = cursor.getColumnIndex("name");
            while (cursor.moveToNext()) {
                arrayList.add(cursor.getString(columnIndex));
            }
            cursor.close();
            if (arrayList.indexOf(str2) != -1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    @Override // Y0.C
    public HashMap l(W0.C c3, Z0.b bVar, Set set, C1.D d) {
        HashMap hashMap = new HashMap();
        Z0.m mVar = c3.f1776f;
        Iterator m3 = ((Q0.c) this.f2207b).m(new Z0.h((Z0.m) mVar.b("")));
        while (m3.hasNext()) {
            Map.Entry entry = (Map.Entry) m3.next();
            Z0.k kVar = (Z0.k) entry.getValue();
            Z0.h hVar = (Z0.h) entry.getKey();
            if (!mVar.i(hVar.f2648a)) {
                break;
            } else if (hVar.f2648a.f2642a.size() <= mVar.f2642a.size() + 1 && Z0.b.b(kVar).compareTo(bVar) > 0) {
                Z0.h hVar2 = kVar.f2653a;
                if (set.contains(hVar2) || c3.g(kVar)) {
                    hashMap.put(hVar2, kVar.f());
                }
            }
        }
        return hashMap;
    }

    public boolean l0(String str) {
        Cursor rawQueryWithFactory = ((SQLiteDatabase) this.f2207b).rawQueryWithFactory(new Y0.N(new Object[]{str}), "SELECT 1=1 FROM sqlite_master WHERE tbl_name = ?", null, null);
        try {
            boolean z3 = !rawQueryWithFactory.moveToFirst();
            rawQueryWithFactory.close();
            return !z3;
        } catch (Throwable th) {
            if (rawQueryWithFactory != null) {
                try {
                    rawQueryWithFactory.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // Y0.C
    public Z0.k m(Z0.h hVar) {
        Z0.k kVar = (Z0.k) ((Q0.c) this.f2207b).g(hVar);
        if (kVar != null) {
            return kVar.f();
        }
        return Z0.k.g(hVar);
    }

    public boolean n(Z0.h hVar) {
        Q0.d g3 = ((Q0.e) this.f2207b).g(new C0177d(hVar, 0));
        if (!((Iterator) g3.f1312b).hasNext()) {
            return false;
        }
        return ((C0177d) g3.next()).f2328a.equals(hVar);
    }

    public Z0.h p(String str) {
        Z0.m l3 = Z0.m.l(str);
        AbstractC0708h.B("Tried to deserialize invalid key %s", Y(l3), l3);
        String g3 = l3.g(1);
        Z0.f fVar = (Z0.f) this.f2207b;
        AbstractC0708h.B("Tried to deserialize key from different project.", g3.equals(fVar.f2643a), new Object[0]);
        AbstractC0708h.B("Tried to deserialize key from different database.", l3.g(3).equals(fVar.f2644b), new Object[0]);
        return new Z0.h(Q(l3));
    }

    public AbstractC0230h q(K0 k02) {
        C0235m c0235m;
        boolean z3;
        C0229g c0229g;
        if (k02.J()) {
            n1.L B3 = k02.B();
            int g3 = y.V.g(B3.x());
            if (g3 != 0) {
                if (g3 != 1) {
                    if (g3 == 2) {
                        c0235m = C0235m.f2706c;
                    } else {
                        AbstractC0708h.r("Unknown precondition", new Object[0]);
                        throw null;
                    }
                } else {
                    c0235m = new C0235m(u(B3.A()), null);
                }
            } else {
                c0235m = C0235m.a(B3.z());
            }
        } else {
            c0235m = C0235m.f2706c;
        }
        C0235m c0235m2 = c0235m;
        ArrayList arrayList = new ArrayList();
        for (C0687z c0687z : k02.H()) {
            int g4 = y.V.g(c0687z.F());
            if (g4 != 0) {
                if (g4 != 1) {
                    if (g4 != 4) {
                        if (g4 == 5) {
                            c0229g = new C0229g(Z0.j.l(c0687z.B()), new AbstractC0225c(c0687z.D().a()));
                        } else {
                            AbstractC0708h.r("Unknown FieldTransform proto: %s", c0687z);
                            throw null;
                        }
                    } else {
                        c0229g = new C0229g(Z0.j.l(c0687z.B()), new AbstractC0225c(c0687z.A().a()));
                    }
                } else {
                    c0229g = new C0229g(Z0.j.l(c0687z.B()), new C0233k(c0687z.C()));
                }
            } else {
                if (c0687z.E() == EnumC0686y.REQUEST_TIME) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("Unknown transform setToServerValue: %s", z3, c0687z.E());
                c0229g = new C0229g(Z0.j.l(c0687z.B()), C0236n.f2709a);
            }
            arrayList.add(c0229g);
        }
        int ordinal = k02.D().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return new AbstractC0230h(p(k02.I()), c0235m2);
                }
                AbstractC0708h.r("Unknown mutation operation: %d", k02.D());
                throw null;
            }
            return new AbstractC0230h(p(k02.C()), c0235m2);
        } else if (k02.M()) {
            Z0.h p3 = p(k02.F().A());
            Z0.l e3 = Z0.l.e(k02.F().z());
            C0683v G3 = k02.G();
            int y3 = G3.y();
            HashSet hashSet = new HashSet(y3);
            for (int i3 = 0; i3 < y3; i3++) {
                hashSet.add(Z0.j.l(G3.x(i3)));
            }
            return new C0234l(p3, e3, new C0228f(hashSet), c0235m2, arrayList);
        } else {
            return new C0237o(p(k02.F().A()), Z0.l.e(k02.F().z()), c0235m2, arrayList);
        }
    }

    @Override // Y0.C
    public void s(InterfaceC0179f interfaceC0179f) {
        this.f2208c = interfaceC0179f;
    }

    public String toString() {
        switch (this.f2206a) {
            case 13:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f2208c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f2207b;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    sb.append((String) arrayList.get(i3));
                    if (i3 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return "Request{url=" + ((C0555a) this.f2207b) + '}';
            default:
                return super.toString();
        }
    }

    public void v(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.v(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void w(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        y.J j3 = (y.J) this.f2207b;
        AbstractActivityC0859w abstractActivityC0859w = j3.f6008v.f6178h;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = j3.f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.w(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void x(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.x(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void y(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.y(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public void z(AbstractComponentCallbacksC0856t f3, boolean z3) {
        kotlin.jvm.internal.i.e(f3, "f");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((y.J) this.f2207b).f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            abstractComponentCallbacksC0856t.o().f6001n.z(f3, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f2208c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z3) {
                    throw null;
                }
                throw null;
            }
            throw new ClassCastException();
        }
    }

    public /* synthetic */ C0173z(int i3, boolean z3) {
        this.f2206a = i3;
    }

    public C0173z(Context context) {
        this.f2206a = 14;
        com.google.android.gms.common.internal.F.h(context);
        Resources resources = context.getResources();
        this.f2207b = resources;
        this.f2208c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public /* synthetic */ C0173z(Object obj) {
        this.f2206a = 13;
        com.google.android.gms.common.internal.F.h(obj);
        this.f2208c = obj;
        this.f2207b = new ArrayList();
    }

    public C0173z(x0.f fVar) {
        this.f2206a = 22;
        new HashMap();
        new HashMap();
        com.google.android.gms.common.internal.F.h(fVar);
        this.f2207b = fVar;
    }

    public C0173z(String str) {
        this.f2206a = 12;
        this.f2208c = "LibraryVersion";
        this.f2207b = (str == null || str.length() <= 0) ? null : str;
    }

    public C0173z(y.J fragmentManager) {
        this.f2206a = 24;
        kotlin.jvm.internal.i.e(fragmentManager, "fragmentManager");
        this.f2207b = fragmentManager;
        this.f2208c = new CopyOnWriteArrayList();
    }

    public C0173z(C0173z c0173z) {
        this.f2206a = 17;
        this.f2207b = (C0555a) c0173z.f2207b;
        d0.j jVar = (d0.j) c0173z.f2208c;
        jVar.getClass();
        this.f2208c = new C0545i(jVar);
    }

    public C0173z(View view, InputMethodManager inputMethodManager, D1.i iVar) {
        this.f2206a = 20;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f2208c = view;
        this.f2207b = inputMethodManager;
        iVar.f393b = this;
    }

    public C0173z(Level level) {
        this.f2206a = 10;
        Logger logger = Logger.getLogger(C0357m.class.getName());
        AbstractC0832d.h(level, "level");
        this.f2208c = level;
        AbstractC0832d.h(logger, "logger");
        this.f2207b = logger;
    }

    public C0173z(int i3) {
        this.f2206a = i3;
        switch (i3) {
            case 15:
                C0540d c0540d = C0540d.d;
                this.f2207b = new SparseIntArray();
                this.f2208c = c0540d;
                return;
            case 19:
                this.f2207b = new AtomicLong();
                this.f2208c = new AtomicLong();
                return;
            default:
                this.f2207b = new Q0.e(Collections.emptyList(), C0177d.f2327c);
                this.f2208c = new Q0.e(Collections.emptyList(), C0177d.d);
                return;
        }
    }

    public C0173z(Y1.m0 m0Var, Object obj) {
        this.f2206a = 8;
        AbstractC0832d.h(m0Var, "status");
        this.f2207b = m0Var;
        this.f2208c = obj;
    }

    public C0173z(Z0.f fVar) {
        this.f2206a = 11;
        this.f2207b = fVar;
        List asList = Arrays.asList("projects", fVar.f2643a, "databases", fVar.f2644b);
        Z0.m mVar = Z0.m.f2660b;
        this.f2208c = (asList.isEmpty() ? Z0.m.f2660b : new Z0.e(asList)).c();
    }

    public C0173z(Animation animation) {
        this.f2206a = 23;
        this.f2207b = animation;
        this.f2208c = null;
    }

    public C0173z(Animator animator) {
        this.f2206a = 23;
        this.f2207b = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2208c = animatorSet;
        animatorSet.play(animator);
    }

    public C0173z(C0197b c0197b) {
        this.f2206a = 7;
        this.f2207b = c0197b;
    }

    public C0173z(Y1.r0 r0Var, ScheduledFuture scheduledFuture) {
        this.f2206a = 9;
        this.f2207b = r0Var;
        AbstractC0832d.h(scheduledFuture, "future");
        this.f2208c = scheduledFuture;
    }

    public C0173z(M1.f fVar, String str) {
        this.f2206a = 0;
        this.f2207b = fVar;
        this.f2208c = str.isEmpty() ? "" : ".".concat(str);
    }
}
