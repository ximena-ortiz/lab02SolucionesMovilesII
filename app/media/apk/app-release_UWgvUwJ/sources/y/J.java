package y;

import W1.C0173z;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.EnumC0336l;
import c.C0372e;
import c.InterfaceC0370c;
import com.example.ubicacion_amigos.R;
import e.InterfaceC0535d;
import f.C0556a;
import i2.C0583c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import n1.H0;
import z.AbstractC0898d;
/* loaded from: classes.dex */
public final class J {

    /* renamed from: A  reason: collision with root package name */
    public final C0583c f5975A;

    /* renamed from: B  reason: collision with root package name */
    public A1.b f5976B;

    /* renamed from: C  reason: collision with root package name */
    public A1.b f5977C;

    /* renamed from: D  reason: collision with root package name */
    public A1.b f5978D;

    /* renamed from: E  reason: collision with root package name */
    public ArrayDeque f5979E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f5980F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f5981G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f5982H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f5983I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f5984J;

    /* renamed from: K  reason: collision with root package name */
    public ArrayList f5985K;

    /* renamed from: L  reason: collision with root package name */
    public ArrayList f5986L;
    public ArrayList M;

    /* renamed from: N  reason: collision with root package name */
    public L f5987N;

    /* renamed from: O  reason: collision with root package name */
    public final a2.K f5988O;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5990b;

    /* renamed from: e  reason: collision with root package name */
    public ArrayList f5992e;

    /* renamed from: g  reason: collision with root package name */
    public c.x f5994g;

    /* renamed from: m  reason: collision with root package name */
    public final ArrayList f6000m;

    /* renamed from: n  reason: collision with root package name */
    public final C0173z f6001n;

    /* renamed from: o  reason: collision with root package name */
    public final CopyOnWriteArrayList f6002o;

    /* renamed from: p  reason: collision with root package name */
    public final C0836A f6003p;

    /* renamed from: q  reason: collision with root package name */
    public final C0836A f6004q;

    /* renamed from: r  reason: collision with root package name */
    public final C0836A f6005r;

    /* renamed from: s  reason: collision with root package name */
    public final C0836A f6006s;

    /* renamed from: t  reason: collision with root package name */
    public final C f6007t;
    public int u;

    /* renamed from: v  reason: collision with root package name */
    public C0858v f6008v;

    /* renamed from: w  reason: collision with root package name */
    public n1.C f6009w;

    /* renamed from: x  reason: collision with root package name */
    public AbstractComponentCallbacksC0856t f6010x;

    /* renamed from: y  reason: collision with root package name */
    public AbstractComponentCallbacksC0856t f6011y;

    /* renamed from: z  reason: collision with root package name */
    public final D f6012z;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5989a = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final L1.m f5991c = new L1.m(12);
    public ArrayList d = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public final z f5993f = new z(this);

    /* renamed from: h  reason: collision with root package name */
    public C0838a f5995h = null;

    /* renamed from: i  reason: collision with root package name */
    public final C0837B f5996i = new C0837B(this);

    /* renamed from: j  reason: collision with root package name */
    public final AtomicInteger f5997j = new AtomicInteger();

    /* renamed from: k  reason: collision with root package name */
    public final Map f5998k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l  reason: collision with root package name */
    public final Map f5999l = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v15, types: [y.A] */
    /* JADX WARN: Type inference failed for: r0v16, types: [y.A] */
    /* JADX WARN: Type inference failed for: r0v17, types: [y.A] */
    /* JADX WARN: Type inference failed for: r0v18, types: [y.A] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, i2.c] */
    public J() {
        Collections.synchronizedMap(new HashMap());
        this.f6000m = new ArrayList();
        this.f6001n = new C0173z(this);
        this.f6002o = new CopyOnWriteArrayList();
        this.f6003p = new s.a(this) { // from class: y.A

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ J f5962b;

            {
                this.f5962b = this;
            }

            @Override // s.a
            public final void accept(Object obj) {
                switch (r2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        J j3 = this.f5962b;
                        if (j3.L()) {
                            j3.i(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        J j4 = this.f5962b;
                        if (j4.L() && num.intValue() == 80) {
                            j4.m(false);
                            return;
                        }
                        return;
                    case 2:
                        l.k kVar = (l.k) obj;
                        J j5 = this.f5962b;
                        if (j5.L()) {
                            j5.n(kVar.f5363a, false);
                            return;
                        }
                        return;
                    default:
                        l.E e3 = (l.E) obj;
                        J j6 = this.f5962b;
                        if (j6.L()) {
                            j6.s(e3.f5360a, false);
                            return;
                        }
                        return;
                }
            }
        };
        this.f6004q = new s.a(this) { // from class: y.A

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ J f5962b;

            {
                this.f5962b = this;
            }

            @Override // s.a
            public final void accept(Object obj) {
                switch (r2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        J j3 = this.f5962b;
                        if (j3.L()) {
                            j3.i(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        J j4 = this.f5962b;
                        if (j4.L() && num.intValue() == 80) {
                            j4.m(false);
                            return;
                        }
                        return;
                    case 2:
                        l.k kVar = (l.k) obj;
                        J j5 = this.f5962b;
                        if (j5.L()) {
                            j5.n(kVar.f5363a, false);
                            return;
                        }
                        return;
                    default:
                        l.E e3 = (l.E) obj;
                        J j6 = this.f5962b;
                        if (j6.L()) {
                            j6.s(e3.f5360a, false);
                            return;
                        }
                        return;
                }
            }
        };
        this.f6005r = new s.a(this) { // from class: y.A

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ J f5962b;

            {
                this.f5962b = this;
            }

            @Override // s.a
            public final void accept(Object obj) {
                switch (r2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        J j3 = this.f5962b;
                        if (j3.L()) {
                            j3.i(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        J j4 = this.f5962b;
                        if (j4.L() && num.intValue() == 80) {
                            j4.m(false);
                            return;
                        }
                        return;
                    case 2:
                        l.k kVar = (l.k) obj;
                        J j5 = this.f5962b;
                        if (j5.L()) {
                            j5.n(kVar.f5363a, false);
                            return;
                        }
                        return;
                    default:
                        l.E e3 = (l.E) obj;
                        J j6 = this.f5962b;
                        if (j6.L()) {
                            j6.s(e3.f5360a, false);
                            return;
                        }
                        return;
                }
            }
        };
        this.f6006s = new s.a(this) { // from class: y.A

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ J f5962b;

            {
                this.f5962b = this;
            }

            @Override // s.a
            public final void accept(Object obj) {
                switch (r2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        J j3 = this.f5962b;
                        if (j3.L()) {
                            j3.i(false);
                            return;
                        }
                        return;
                    case 1:
                        Integer num = (Integer) obj;
                        J j4 = this.f5962b;
                        if (j4.L() && num.intValue() == 80) {
                            j4.m(false);
                            return;
                        }
                        return;
                    case 2:
                        l.k kVar = (l.k) obj;
                        J j5 = this.f5962b;
                        if (j5.L()) {
                            j5.n(kVar.f5363a, false);
                            return;
                        }
                        return;
                    default:
                        l.E e3 = (l.E) obj;
                        J j6 = this.f5962b;
                        if (j6.L()) {
                            j6.s(e3.f5360a, false);
                            return;
                        }
                        return;
                }
            }
        };
        this.f6007t = new C(this);
        this.u = -1;
        this.f6012z = new D(this);
        this.f5975A = new Object();
        this.f5979E = new ArrayDeque();
        this.f5988O = new a2.K(this, 23);
    }

    public static HashSet F(C0838a c0838a) {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < c0838a.f6057a.size(); i3++) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((P) c0838a.f6057a.get(i3)).f6043b;
            if (abstractComponentCallbacksC0856t != null && c0838a.f6062g) {
                hashSet.add(abstractComponentCallbacksC0856t);
            }
        }
        return hashSet;
    }

    public static boolean K(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        abstractComponentCallbacksC0856t.getClass();
        Iterator it = abstractComponentCallbacksC0856t.u.f5991c.i().iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = (AbstractComponentCallbacksC0856t) it.next();
            if (abstractComponentCallbacksC0856t2 != null) {
                z3 = K(abstractComponentCallbacksC0856t2);
                continue;
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (abstractComponentCallbacksC0856t == null) {
            return true;
        }
        if (abstractComponentCallbacksC0856t.f6137C && (abstractComponentCallbacksC0856t.f6168s == null || M(abstractComponentCallbacksC0856t.f6170v))) {
            return true;
        }
        return false;
    }

    public static boolean N(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (abstractComponentCallbacksC0856t == null) {
            return true;
        }
        J j3 = abstractComponentCallbacksC0856t.f6168s;
        if (abstractComponentCallbacksC0856t.equals(j3.f6011y) && N(j3.f6010x)) {
            return true;
        }
        return false;
    }

    public static void b0(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "show: " + abstractComponentCallbacksC0856t);
        }
        if (abstractComponentCallbacksC0856t.f6174z) {
            abstractComponentCallbacksC0856t.f6174z = false;
            abstractComponentCallbacksC0856t.f6143I = !abstractComponentCallbacksC0856t.f6143I;
        }
    }

    public final boolean A(boolean z3) {
        boolean z4;
        z(z3);
        boolean z5 = false;
        while (true) {
            ArrayList arrayList = this.f5985K;
            ArrayList arrayList2 = this.f5986L;
            synchronized (this.f5989a) {
                if (this.f5989a.isEmpty()) {
                    z4 = false;
                } else {
                    int size = this.f5989a.size();
                    z4 = false;
                    for (int i3 = 0; i3 < size; i3++) {
                        z4 |= ((G) this.f5989a.get(i3)).a(arrayList, arrayList2);
                    }
                    this.f5989a.clear();
                    this.f6008v.f6179i.removeCallbacks(this.f5988O);
                }
            }
            if (z4) {
                z5 = true;
                this.f5990b = true;
                try {
                    T(this.f5985K, this.f5986L);
                } finally {
                    d();
                }
            } else {
                e0();
                v();
                ((HashMap) this.f5991c.f882c).values().removeAll(Collections.singleton(null));
                return z5;
            }
        }
    }

    public final void B(ArrayList arrayList, ArrayList arrayList2, int i3, int i4) {
        ArrayList arrayList3;
        L1.m mVar;
        L1.m mVar2;
        L1.m mVar3;
        int i5;
        int i6;
        int i7;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        boolean z3 = ((C0838a) arrayList4.get(i3)).f6070o;
        ArrayList arrayList6 = this.M;
        if (arrayList6 == null) {
            this.M = new ArrayList();
        } else {
            arrayList6.clear();
        }
        ArrayList arrayList7 = this.M;
        L1.m mVar4 = this.f5991c;
        arrayList7.addAll(mVar4.m());
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6011y;
        int i8 = i3;
        boolean z4 = false;
        while (true) {
            int i9 = 1;
            if (i8 < i4) {
                C0838a c0838a = (C0838a) arrayList4.get(i8);
                if (!((Boolean) arrayList5.get(i8)).booleanValue()) {
                    ArrayList arrayList8 = this.M;
                    int i10 = 0;
                    while (true) {
                        ArrayList arrayList9 = c0838a.f6057a;
                        if (i10 < arrayList9.size()) {
                            P p3 = (P) arrayList9.get(i10);
                            int i11 = p3.f6042a;
                            if (i11 != i9) {
                                if (i11 != 2) {
                                    if (i11 != 3 && i11 != 6) {
                                        if (i11 != 7) {
                                            if (i11 == 8) {
                                                arrayList9.add(i10, new P(9, abstractComponentCallbacksC0856t, 0));
                                                p3.f6044c = true;
                                                i10++;
                                                abstractComponentCallbacksC0856t = p3.f6043b;
                                            }
                                        } else {
                                            mVar3 = mVar4;
                                            i5 = 1;
                                        }
                                    } else {
                                        arrayList8.remove(p3.f6043b);
                                        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = p3.f6043b;
                                        if (abstractComponentCallbacksC0856t2 == abstractComponentCallbacksC0856t) {
                                            arrayList9.add(i10, new P(9, abstractComponentCallbacksC0856t2));
                                            i10++;
                                            mVar3 = mVar4;
                                            i5 = 1;
                                            abstractComponentCallbacksC0856t = null;
                                        }
                                    }
                                    mVar3 = mVar4;
                                    i5 = 1;
                                } else {
                                    AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t3 = p3.f6043b;
                                    int i12 = abstractComponentCallbacksC0856t3.f6172x;
                                    int size = arrayList8.size() - 1;
                                    boolean z5 = false;
                                    while (size >= 0) {
                                        L1.m mVar5 = mVar4;
                                        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t4 = (AbstractComponentCallbacksC0856t) arrayList8.get(size);
                                        if (abstractComponentCallbacksC0856t4.f6172x == i12) {
                                            if (abstractComponentCallbacksC0856t4 == abstractComponentCallbacksC0856t3) {
                                                i6 = i12;
                                                z5 = true;
                                            } else {
                                                if (abstractComponentCallbacksC0856t4 == abstractComponentCallbacksC0856t) {
                                                    i6 = i12;
                                                    arrayList9.add(i10, new P(9, abstractComponentCallbacksC0856t4, 0));
                                                    i10++;
                                                    i7 = 0;
                                                    abstractComponentCallbacksC0856t = null;
                                                } else {
                                                    i6 = i12;
                                                    i7 = 0;
                                                }
                                                P p4 = new P(3, abstractComponentCallbacksC0856t4, i7);
                                                p4.d = p3.d;
                                                p4.f6046f = p3.f6046f;
                                                p4.f6045e = p3.f6045e;
                                                p4.f6047g = p3.f6047g;
                                                arrayList9.add(i10, p4);
                                                arrayList8.remove(abstractComponentCallbacksC0856t4);
                                                i10++;
                                                abstractComponentCallbacksC0856t = abstractComponentCallbacksC0856t;
                                            }
                                        } else {
                                            i6 = i12;
                                        }
                                        size--;
                                        i12 = i6;
                                        mVar4 = mVar5;
                                    }
                                    mVar3 = mVar4;
                                    i5 = 1;
                                    if (z5) {
                                        arrayList9.remove(i10);
                                        i10--;
                                    } else {
                                        p3.f6042a = 1;
                                        p3.f6044c = true;
                                        arrayList8.add(abstractComponentCallbacksC0856t3);
                                    }
                                }
                                i10 += i5;
                                i9 = i5;
                                mVar4 = mVar3;
                            } else {
                                mVar3 = mVar4;
                                i5 = i9;
                            }
                            arrayList8.add(p3.f6043b);
                            i10 += i5;
                            i9 = i5;
                            mVar4 = mVar3;
                        } else {
                            mVar2 = mVar4;
                        }
                    }
                } else {
                    mVar2 = mVar4;
                    int i13 = 1;
                    ArrayList arrayList10 = this.M;
                    ArrayList arrayList11 = c0838a.f6057a;
                    int size2 = arrayList11.size() - 1;
                    while (size2 >= 0) {
                        P p5 = (P) arrayList11.get(size2);
                        int i14 = p5.f6042a;
                        if (i14 != i13) {
                            if (i14 != 3) {
                                switch (i14) {
                                    case 8:
                                        abstractComponentCallbacksC0856t = null;
                                        break;
                                    case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                        abstractComponentCallbacksC0856t = p5.f6043b;
                                        break;
                                    case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                        p5.f6049i = p5.f6048h;
                                        break;
                                }
                                size2--;
                                i13 = 1;
                            }
                            arrayList10.add(p5.f6043b);
                            size2--;
                            i13 = 1;
                        }
                        arrayList10.remove(p5.f6043b);
                        size2--;
                        i13 = 1;
                    }
                }
                if (!z4 && !c0838a.f6062g) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                i8++;
                arrayList4 = arrayList;
                arrayList5 = arrayList2;
                mVar4 = mVar2;
            } else {
                L1.m mVar6 = mVar4;
                this.M.clear();
                if (!z3 && this.u >= 1) {
                    for (int i15 = i3; i15 < i4; i15++) {
                        Iterator it = ((C0838a) arrayList.get(i15)).f6057a.iterator();
                        while (it.hasNext()) {
                            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t5 = ((P) it.next()).f6043b;
                            if (abstractComponentCallbacksC0856t5 != null && abstractComponentCallbacksC0856t5.f6168s != null) {
                                mVar = mVar6;
                                mVar.p(g(abstractComponentCallbacksC0856t5));
                            } else {
                                mVar = mVar6;
                            }
                            mVar6 = mVar;
                        }
                    }
                }
                for (int i16 = i3; i16 < i4; i16++) {
                    C0838a c0838a2 = (C0838a) arrayList.get(i16);
                    if (((Boolean) arrayList2.get(i16)).booleanValue()) {
                        c0838a2.c(-1);
                        ArrayList arrayList12 = c0838a2.f6057a;
                        boolean z6 = true;
                        for (int size3 = arrayList12.size() - 1; size3 >= 0; size3--) {
                            P p6 = (P) arrayList12.get(size3);
                            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t6 = p6.f6043b;
                            if (abstractComponentCallbacksC0856t6 != null) {
                                if (abstractComponentCallbacksC0856t6.f6142H != null) {
                                    abstractComponentCallbacksC0856t6.l().f6125a = z6;
                                }
                                int i17 = c0838a2.f6061f;
                                int i18 = 8194;
                                int i19 = 4097;
                                if (i17 != 4097) {
                                    if (i17 != 8194) {
                                        i18 = 4100;
                                        i19 = 8197;
                                        if (i17 != 8197) {
                                            if (i17 != 4099) {
                                                if (i17 != 4100) {
                                                    i18 = 0;
                                                }
                                            } else {
                                                i18 = 4099;
                                            }
                                        }
                                    }
                                    i18 = i19;
                                }
                                if (abstractComponentCallbacksC0856t6.f6142H != null || i18 != 0) {
                                    abstractComponentCallbacksC0856t6.l();
                                    abstractComponentCallbacksC0856t6.f6142H.f6129f = i18;
                                }
                                abstractComponentCallbacksC0856t6.l();
                                abstractComponentCallbacksC0856t6.f6142H.getClass();
                            }
                            int i20 = p6.f6042a;
                            J j3 = c0838a2.f6071p;
                            switch (i20) {
                                case 1:
                                    abstractComponentCallbacksC0856t6.I(p6.d, p6.f6045e, p6.f6046f, p6.f6047g);
                                    z6 = true;
                                    j3.X(abstractComponentCallbacksC0856t6, true);
                                    j3.S(abstractComponentCallbacksC0856t6);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + p6.f6042a);
                                case 3:
                                    abstractComponentCallbacksC0856t6.I(p6.d, p6.f6045e, p6.f6046f, p6.f6047g);
                                    j3.a(abstractComponentCallbacksC0856t6);
                                    z6 = true;
                                    break;
                                case 4:
                                    abstractComponentCallbacksC0856t6.I(p6.d, p6.f6045e, p6.f6046f, p6.f6047g);
                                    j3.getClass();
                                    b0(abstractComponentCallbacksC0856t6);
                                    z6 = true;
                                    break;
                                case 5:
                                    abstractComponentCallbacksC0856t6.I(p6.d, p6.f6045e, p6.f6046f, p6.f6047g);
                                    j3.X(abstractComponentCallbacksC0856t6, true);
                                    j3.J(abstractComponentCallbacksC0856t6);
                                    z6 = true;
                                    break;
                                case 6:
                                    abstractComponentCallbacksC0856t6.I(p6.d, p6.f6045e, p6.f6046f, p6.f6047g);
                                    j3.c(abstractComponentCallbacksC0856t6);
                                    z6 = true;
                                    break;
                                case 7:
                                    abstractComponentCallbacksC0856t6.I(p6.d, p6.f6045e, p6.f6046f, p6.f6047g);
                                    j3.X(abstractComponentCallbacksC0856t6, true);
                                    j3.h(abstractComponentCallbacksC0856t6);
                                    z6 = true;
                                    break;
                                case 8:
                                    j3.Z(null);
                                    z6 = true;
                                    break;
                                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                    j3.Z(abstractComponentCallbacksC0856t6);
                                    z6 = true;
                                    break;
                                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                    j3.Y(abstractComponentCallbacksC0856t6, p6.f6048h);
                                    z6 = true;
                                    break;
                            }
                        }
                        continue;
                    } else {
                        c0838a2.c(1);
                        ArrayList arrayList13 = c0838a2.f6057a;
                        int size4 = arrayList13.size();
                        int i21 = 0;
                        while (i21 < size4) {
                            P p7 = (P) arrayList13.get(i21);
                            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t7 = p7.f6043b;
                            if (abstractComponentCallbacksC0856t7 != null) {
                                if (abstractComponentCallbacksC0856t7.f6142H != null) {
                                    abstractComponentCallbacksC0856t7.l().f6125a = false;
                                }
                                int i22 = c0838a2.f6061f;
                                if (abstractComponentCallbacksC0856t7.f6142H != null || i22 != 0) {
                                    abstractComponentCallbacksC0856t7.l();
                                    abstractComponentCallbacksC0856t7.f6142H.f6129f = i22;
                                }
                                abstractComponentCallbacksC0856t7.l();
                                abstractComponentCallbacksC0856t7.f6142H.getClass();
                            }
                            int i23 = p7.f6042a;
                            J j4 = c0838a2.f6071p;
                            switch (i23) {
                                case 1:
                                    arrayList3 = arrayList13;
                                    abstractComponentCallbacksC0856t7.I(p7.d, p7.f6045e, p7.f6046f, p7.f6047g);
                                    j4.X(abstractComponentCallbacksC0856t7, false);
                                    j4.a(abstractComponentCallbacksC0856t7);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + p7.f6042a);
                                case 3:
                                    arrayList3 = arrayList13;
                                    abstractComponentCallbacksC0856t7.I(p7.d, p7.f6045e, p7.f6046f, p7.f6047g);
                                    j4.S(abstractComponentCallbacksC0856t7);
                                    break;
                                case 4:
                                    arrayList3 = arrayList13;
                                    abstractComponentCallbacksC0856t7.I(p7.d, p7.f6045e, p7.f6046f, p7.f6047g);
                                    j4.J(abstractComponentCallbacksC0856t7);
                                    break;
                                case 5:
                                    arrayList3 = arrayList13;
                                    abstractComponentCallbacksC0856t7.I(p7.d, p7.f6045e, p7.f6046f, p7.f6047g);
                                    j4.X(abstractComponentCallbacksC0856t7, false);
                                    b0(abstractComponentCallbacksC0856t7);
                                    break;
                                case 6:
                                    arrayList3 = arrayList13;
                                    abstractComponentCallbacksC0856t7.I(p7.d, p7.f6045e, p7.f6046f, p7.f6047g);
                                    j4.h(abstractComponentCallbacksC0856t7);
                                    break;
                                case 7:
                                    arrayList3 = arrayList13;
                                    abstractComponentCallbacksC0856t7.I(p7.d, p7.f6045e, p7.f6046f, p7.f6047g);
                                    j4.X(abstractComponentCallbacksC0856t7, false);
                                    j4.c(abstractComponentCallbacksC0856t7);
                                    break;
                                case 8:
                                    j4.Z(abstractComponentCallbacksC0856t7);
                                    arrayList3 = arrayList13;
                                    break;
                                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                    j4.Z(null);
                                    arrayList3 = arrayList13;
                                    break;
                                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                    j4.Y(abstractComponentCallbacksC0856t7, p7.f6049i);
                                    arrayList3 = arrayList13;
                                    break;
                            }
                            i21++;
                            arrayList13 = arrayList3;
                        }
                        continue;
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i4 - 1)).booleanValue();
                ArrayList arrayList14 = this.f6000m;
                if (z4 && !arrayList14.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        linkedHashSet.addAll(F((C0838a) it2.next()));
                    }
                    if (this.f5995h == null) {
                        Iterator it3 = arrayList14.iterator();
                        while (it3.hasNext()) {
                            if (it3.next() == null) {
                                Iterator it4 = linkedHashSet.iterator();
                                if (it4.hasNext()) {
                                    AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t8 = (AbstractComponentCallbacksC0856t) it4.next();
                                    throw null;
                                }
                            } else {
                                throw new ClassCastException();
                            }
                        }
                        Iterator it5 = arrayList14.iterator();
                        while (it5.hasNext()) {
                            if (it5.next() == null) {
                                Iterator it6 = linkedHashSet.iterator();
                                if (it6.hasNext()) {
                                    AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t9 = (AbstractComponentCallbacksC0856t) it6.next();
                                    throw null;
                                }
                            } else {
                                throw new ClassCastException();
                            }
                        }
                    }
                }
                for (int i24 = i3; i24 < i4; i24++) {
                    C0838a c0838a3 = (C0838a) arrayList.get(i24);
                    if (booleanValue) {
                        for (int size5 = c0838a3.f6057a.size() - 1; size5 >= 0; size5--) {
                            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t10 = ((P) c0838a3.f6057a.get(size5)).f6043b;
                            if (abstractComponentCallbacksC0856t10 != null) {
                                g(abstractComponentCallbacksC0856t10).j();
                            }
                        }
                    } else {
                        Iterator it7 = c0838a3.f6057a.iterator();
                        while (it7.hasNext()) {
                            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t11 = ((P) it7.next()).f6043b;
                            if (abstractComponentCallbacksC0856t11 != null) {
                                g(abstractComponentCallbacksC0856t11).j();
                            }
                        }
                    }
                }
                O(this.u, true);
                int i25 = i3;
                Iterator it8 = f(arrayList, i25, i4).iterator();
                while (it8.hasNext()) {
                    C0849l c0849l = (C0849l) it8.next();
                    c0849l.d = booleanValue;
                    synchronized (c0849l.f6103b) {
                        c0849l.g();
                        ArrayList arrayList15 = c0849l.f6103b;
                        ListIterator listIterator = arrayList15.listIterator(arrayList15.size());
                        if (!listIterator.hasPrevious()) {
                            c0849l.f6105e = false;
                        } else {
                            ((U) listIterator.previous()).getClass();
                            throw null;
                        }
                    }
                    c0849l.c();
                }
                while (i25 < i4) {
                    C0838a c0838a4 = (C0838a) arrayList.get(i25);
                    if (((Boolean) arrayList2.get(i25)).booleanValue() && c0838a4.f6073r >= 0) {
                        c0838a4.f6073r = -1;
                    }
                    c0838a4.getClass();
                    i25++;
                }
                if (z4 && arrayList14.size() > 0) {
                    arrayList14.get(0).getClass();
                    throw new ClassCastException();
                }
                return;
            }
        }
    }

    public final AbstractComponentCallbacksC0856t C(int i3) {
        L1.m mVar = this.f5991c;
        ArrayList arrayList = (ArrayList) mVar.f881b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) arrayList.get(size);
            if (abstractComponentCallbacksC0856t != null && abstractComponentCallbacksC0856t.f6171w == i3) {
                return abstractComponentCallbacksC0856t;
            }
        }
        for (O o3 : ((HashMap) mVar.f882c).values()) {
            if (o3 != null) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = o3.f6040c;
                if (abstractComponentCallbacksC0856t2.f6171w == i3) {
                    return abstractComponentCallbacksC0856t2;
                }
            }
        }
        return null;
    }

    public final AbstractComponentCallbacksC0856t D(String str) {
        L1.m mVar = this.f5991c;
        ArrayList arrayList = (ArrayList) mVar.f881b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) arrayList.get(size);
            if (abstractComponentCallbacksC0856t != null && str.equals(abstractComponentCallbacksC0856t.f6173y)) {
                return abstractComponentCallbacksC0856t;
            }
        }
        for (O o3 : ((HashMap) mVar.f882c).values()) {
            if (o3 != null) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = o3.f6040c;
                if (str.equals(abstractComponentCallbacksC0856t2.f6173y)) {
                    return abstractComponentCallbacksC0856t2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            C0849l c0849l = (C0849l) it.next();
            if (c0849l.f6105e) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                c0849l.f6105e = false;
                c0849l.c();
            }
        }
    }

    public final ViewGroup G(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        ViewGroup viewGroup = abstractComponentCallbacksC0856t.f6139E;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (abstractComponentCallbacksC0856t.f6172x > 0 && this.f6009w.w()) {
            View v3 = this.f6009w.v(abstractComponentCallbacksC0856t.f6172x);
            if (v3 instanceof ViewGroup) {
                return (ViewGroup) v3;
            }
        }
        return null;
    }

    public final D H() {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            return abstractComponentCallbacksC0856t.f6168s.H();
        }
        return this.f6012z;
    }

    public final C0583c I() {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            return abstractComponentCallbacksC0856t.f6168s.I();
        }
        return this.f5975A;
    }

    public final void J(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "hide: " + abstractComponentCallbacksC0856t);
        }
        if (!abstractComponentCallbacksC0856t.f6174z) {
            abstractComponentCallbacksC0856t.f6174z = true;
            abstractComponentCallbacksC0856t.f6143I = true ^ abstractComponentCallbacksC0856t.f6143I;
            a0(abstractComponentCallbacksC0856t);
        }
    }

    public final boolean L() {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6010x;
        if (abstractComponentCallbacksC0856t == null) {
            return true;
        }
        if (abstractComponentCallbacksC0856t.r() && this.f6010x.o().L()) {
            return true;
        }
        return false;
    }

    public final void O(int i3, boolean z3) {
        HashMap hashMap;
        C0858v c0858v;
        if (this.f6008v == null && i3 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (!z3 && i3 == this.u) {
            return;
        }
        this.u = i3;
        L1.m mVar = this.f5991c;
        Iterator it = ((ArrayList) mVar.f881b).iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = (HashMap) mVar.f882c;
            if (!hasNext) {
                break;
            }
            O o3 = (O) hashMap.get(((AbstractComponentCallbacksC0856t) it.next()).f6154e);
            if (o3 != null) {
                o3.j();
            }
        }
        for (O o4 : hashMap.values()) {
            if (o4 != null) {
                o4.j();
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = o4.f6040c;
                if (abstractComponentCallbacksC0856t.f6161l && !abstractComponentCallbacksC0856t.t()) {
                    mVar.q(o4);
                }
            }
        }
        c0();
        if (this.f5980F && (c0858v = this.f6008v) != null && this.u == 7) {
            c0858v.f6181k.invalidateOptionsMenu();
            this.f5980F = false;
        }
    }

    public final void P() {
        if (this.f6008v == null) {
            return;
        }
        this.f5981G = false;
        this.f5982H = false;
        this.f5987N.f6024h = false;
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null) {
                abstractComponentCallbacksC0856t.u.P();
            }
        }
    }

    public final boolean Q() {
        A(false);
        z(true);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6011y;
        if (abstractComponentCallbacksC0856t != null && abstractComponentCallbacksC0856t.m().Q()) {
            return true;
        }
        boolean R2 = R(this.f5985K, this.f5986L, -1, 0);
        if (R2) {
            this.f5990b = true;
            try {
                T(this.f5985K, this.f5986L);
            } finally {
                d();
            }
        }
        e0();
        v();
        ((HashMap) this.f5991c.f882c).values().removeAll(Collections.singleton(null));
        return R2;
    }

    public final boolean R(ArrayList arrayList, ArrayList arrayList2, int i3, int i4) {
        boolean z3;
        if ((i4 & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i5 = -1;
        if (!this.d.isEmpty()) {
            if (i3 < 0) {
                i5 = z3 ? 0 : this.d.size() - 1;
            } else {
                int size = this.d.size() - 1;
                while (size >= 0) {
                    C0838a c0838a = (C0838a) this.d.get(size);
                    if (i3 >= 0 && i3 == c0838a.f6073r) {
                        break;
                    }
                    size--;
                }
                if (size >= 0) {
                    if (z3) {
                        while (size > 0) {
                            C0838a c0838a2 = (C0838a) this.d.get(size - 1);
                            if (i3 < 0 || i3 != c0838a2.f6073r) {
                                break;
                            }
                            size--;
                        }
                    } else if (size != this.d.size() - 1) {
                        size++;
                    }
                }
                i5 = size;
            }
        }
        if (i5 < 0) {
            return false;
        }
        for (int size2 = this.d.size() - 1; size2 >= i5; size2--) {
            arrayList.add((C0838a) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void S(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "remove: " + abstractComponentCallbacksC0856t + " nesting=" + abstractComponentCallbacksC0856t.f6167r);
        }
        boolean t2 = abstractComponentCallbacksC0856t.t();
        if (!abstractComponentCallbacksC0856t.f6135A || !t2) {
            L1.m mVar = this.f5991c;
            synchronized (((ArrayList) mVar.f881b)) {
                ((ArrayList) mVar.f881b).remove(abstractComponentCallbacksC0856t);
            }
            abstractComponentCallbacksC0856t.f6160k = false;
            if (K(abstractComponentCallbacksC0856t)) {
                this.f5980F = true;
            }
            abstractComponentCallbacksC0856t.f6161l = true;
            a0(abstractComponentCallbacksC0856t);
        }
    }

    public final void T(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == arrayList2.size()) {
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i3 < size) {
                if (!((C0838a) arrayList.get(i3)).f6070o) {
                    if (i4 != i3) {
                        B(arrayList, arrayList2, i4, i3);
                    }
                    i4 = i3 + 1;
                    if (((Boolean) arrayList2.get(i3)).booleanValue()) {
                        while (i4 < size && ((Boolean) arrayList2.get(i4)).booleanValue() && !((C0838a) arrayList.get(i4)).f6070o) {
                            i4++;
                        }
                    }
                    B(arrayList, arrayList2, i3, i4);
                    i3 = i4 - 1;
                }
                i3++;
            }
            if (i4 != size) {
                B(arrayList, arrayList2, i4, size);
                return;
            }
            return;
        }
        throw new IllegalStateException("Internal error with the back stack records");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, y.P] */
    public final void U(Bundle bundle) {
        int i3;
        C0173z c0173z;
        int i4;
        boolean z3;
        O o3;
        Bundle bundle2;
        Bundle bundle3;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle3 = bundle.getBundle(str)) != null) {
                bundle3.setClassLoader(this.f6008v.f6178h.getClassLoader());
                this.f5999l.put(str.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle2 = bundle.getBundle(str2)) != null) {
                bundle2.setClassLoader(this.f6008v.f6178h.getClassLoader());
                hashMap.put(str2.substring(9), bundle2);
            }
        }
        L1.m mVar = this.f5991c;
        HashMap hashMap2 = (HashMap) mVar.d;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        K k3 = (K) bundle.getParcelable("state");
        if (k3 == null) {
            return;
        }
        HashMap hashMap3 = (HashMap) mVar.f882c;
        hashMap3.clear();
        Iterator it = k3.f6013a.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i3 = 2;
            c0173z = this.f6001n;
            if (!hasNext) {
                break;
            }
            Bundle x3 = mVar.x((String) it.next(), null);
            if (x3 != null) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) this.f5987N.f6020c.get(((N) x3.getParcelable("state")).f6026b);
                if (abstractComponentCallbacksC0856t != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + abstractComponentCallbacksC0856t);
                    }
                    o3 = new O(c0173z, mVar, abstractComponentCallbacksC0856t, x3);
                } else {
                    o3 = new O(this.f6001n, this.f5991c, this.f6008v.f6178h.getClassLoader(), H(), x3);
                }
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = o3.f6040c;
                abstractComponentCallbacksC0856t2.f6152b = x3;
                abstractComponentCallbacksC0856t2.f6168s = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + abstractComponentCallbacksC0856t2.f6154e + "): " + abstractComponentCallbacksC0856t2);
                }
                o3.l(this.f6008v.f6178h.getClassLoader());
                mVar.p(o3);
                o3.f6041e = this.u;
            }
        }
        L l3 = this.f5987N;
        l3.getClass();
        Iterator it2 = new ArrayList(l3.f6020c.values()).iterator();
        while (it2.hasNext()) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t3 = (AbstractComponentCallbacksC0856t) it2.next();
            if (hashMap3.get(abstractComponentCallbacksC0856t3.f6154e) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + abstractComponentCallbacksC0856t3 + " that was not found in the set of active Fragments " + k3.f6013a);
                }
                this.f5987N.e(abstractComponentCallbacksC0856t3);
                abstractComponentCallbacksC0856t3.f6168s = this;
                O o4 = new O(c0173z, mVar, abstractComponentCallbacksC0856t3);
                o4.f6041e = 1;
                o4.j();
                abstractComponentCallbacksC0856t3.f6161l = true;
                o4.j();
            }
        }
        ArrayList<String> arrayList = k3.f6014b;
        ((ArrayList) mVar.f881b).clear();
        if (arrayList != null) {
            for (String str3 : arrayList) {
                AbstractComponentCallbacksC0856t f3 = mVar.f(str3);
                if (f3 != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + f3);
                    }
                    mVar.a(f3);
                } else {
                    throw new IllegalStateException(W0.z.l("No instantiated fragment for (", str3, ")"));
                }
            }
        }
        if (k3.f6015c != null) {
            this.d = new ArrayList(k3.f6015c.length);
            int i5 = 0;
            while (true) {
                C0839b[] c0839bArr = k3.f6015c;
                if (i5 >= c0839bArr.length) {
                    break;
                }
                C0839b c0839b = c0839bArr[i5];
                c0839b.getClass();
                C0838a c0838a = new C0838a(this);
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    int[] iArr = c0839b.f6074a;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    ?? obj = new Object();
                    int i8 = i6 + 1;
                    obj.f6042a = iArr[i6];
                    if (Log.isLoggable("FragmentManager", i3)) {
                        Log.v("FragmentManager", "Instantiate " + c0838a + " op #" + i7 + " base fragment #" + iArr[i8]);
                    }
                    obj.f6048h = EnumC0336l.values()[c0839b.f6076c[i7]];
                    obj.f6049i = EnumC0336l.values()[c0839b.d[i7]];
                    int i9 = i6 + 2;
                    if (iArr[i8] != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    obj.f6044c = z3;
                    int i10 = iArr[i9];
                    obj.d = i10;
                    int i11 = iArr[i6 + 3];
                    obj.f6045e = i11;
                    int i12 = i6 + 5;
                    int i13 = iArr[i6 + 4];
                    obj.f6046f = i13;
                    i6 += 6;
                    int i14 = iArr[i12];
                    obj.f6047g = i14;
                    c0838a.f6058b = i10;
                    c0838a.f6059c = i11;
                    c0838a.d = i13;
                    c0838a.f6060e = i14;
                    c0838a.b(obj);
                    i7++;
                    i3 = 2;
                }
                c0838a.f6061f = c0839b.f6077e;
                c0838a.f6063h = c0839b.f6078f;
                c0838a.f6062g = true;
                c0838a.f6064i = c0839b.f6080j;
                c0838a.f6065j = c0839b.f6081k;
                c0838a.f6066k = c0839b.f6082l;
                c0838a.f6067l = c0839b.f6083m;
                c0838a.f6068m = c0839b.f6084n;
                c0838a.f6069n = c0839b.f6085o;
                c0838a.f6070o = c0839b.f6086p;
                c0838a.f6073r = c0839b.f6079i;
                int i15 = 0;
                while (true) {
                    ArrayList arrayList2 = c0839b.f6075b;
                    if (i15 >= arrayList2.size()) {
                        break;
                    }
                    String str4 = (String) arrayList2.get(i15);
                    if (str4 != null) {
                        ((P) c0838a.f6057a.get(i15)).f6043b = mVar.f(str4);
                    }
                    i15++;
                }
                c0838a.c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    StringBuilder f4 = V.f("restoreAllState: back stack #", i5, " (index ");
                    f4.append(c0838a.f6073r);
                    f4.append("): ");
                    f4.append(c0838a);
                    Log.v("FragmentManager", f4.toString());
                    PrintWriter printWriter = new PrintWriter(new S());
                    c0838a.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(c0838a);
                i5++;
                i3 = 2;
            }
            i4 = 0;
        } else {
            i4 = 0;
            this.d = new ArrayList();
        }
        this.f5997j.set(k3.d);
        String str5 = k3.f6016e;
        if (str5 != null) {
            AbstractComponentCallbacksC0856t f5 = mVar.f(str5);
            this.f6011y = f5;
            r(f5);
        }
        ArrayList arrayList3 = k3.f6017f;
        if (arrayList3 != null) {
            for (int i16 = i4; i16 < arrayList3.size(); i16++) {
                this.f5998k.put((String) arrayList3.get(i16), (C0840c) k3.f6018i.get(i16));
            }
        }
        this.f5979E = new ArrayDeque(k3.f6019j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.os.Parcelable, y.K, java.lang.Object] */
    public final Bundle V() {
        int i3;
        ArrayList arrayList;
        C0839b[] c0839bArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.f5981G = true;
        this.f5987N.f6024h = true;
        L1.m mVar = this.f5991c;
        mVar.getClass();
        HashMap hashMap = (HashMap) mVar.f882c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            O o3 = (O) it.next();
            if (o3 != null) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = o3.f6040c;
                String str = abstractComponentCallbacksC0856t.f6154e;
                Bundle bundle3 = new Bundle();
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = o3.f6040c;
                if (abstractComponentCallbacksC0856t2.f6151a == -1 && (bundle = abstractComponentCallbacksC0856t2.f6152b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new N(abstractComponentCallbacksC0856t2));
                if (abstractComponentCallbacksC0856t2.f6151a > -1) {
                    Bundle bundle4 = new Bundle();
                    abstractComponentCallbacksC0856t2.D(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    o3.f6038a.F(abstractComponentCallbacksC0856t2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    abstractComponentCallbacksC0856t2.f6148O.j(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle V2 = abstractComponentCallbacksC0856t2.u.V();
                    if (!V2.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", V2);
                    }
                    SparseArray<? extends Parcelable> sparseArray = abstractComponentCallbacksC0856t2.f6153c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = abstractComponentCallbacksC0856t2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = abstractComponentCallbacksC0856t2.f6155f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                mVar.x(str, bundle3);
                arrayList2.add(abstractComponentCallbacksC0856t.f6154e);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Saved state of " + abstractComponentCallbacksC0856t + ": " + abstractComponentCallbacksC0856t.f6152b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.f5991c.d;
        if (hashMap2.isEmpty()) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
        } else {
            L1.m mVar2 = this.f5991c;
            synchronized (((ArrayList) mVar2.f881b)) {
                try {
                    if (((ArrayList) mVar2.f881b).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) mVar2.f881b).size());
                        Iterator it2 = ((ArrayList) mVar2.f881b).iterator();
                        while (it2.hasNext()) {
                            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t3 = (AbstractComponentCallbacksC0856t) it2.next();
                            arrayList.add(abstractComponentCallbacksC0856t3.f6154e);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + abstractComponentCallbacksC0856t3.f6154e + "): " + abstractComponentCallbacksC0856t3);
                            }
                        }
                    }
                } finally {
                }
            }
            int size = this.d.size();
            if (size > 0) {
                c0839bArr = new C0839b[size];
                for (i3 = 0; i3 < size; i3++) {
                    c0839bArr[i3] = new C0839b((C0838a) this.d.get(i3));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder f3 = V.f("saveAllState: adding back stack #", i3, ": ");
                        f3.append(this.d.get(i3));
                        Log.v("FragmentManager", f3.toString());
                    }
                }
            } else {
                c0839bArr = null;
            }
            ?? obj = new Object();
            obj.f6016e = null;
            ArrayList arrayList3 = new ArrayList();
            obj.f6017f = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            obj.f6018i = arrayList4;
            obj.f6013a = arrayList2;
            obj.f6014b = arrayList;
            obj.f6015c = c0839bArr;
            obj.d = this.f5997j.get();
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t4 = this.f6011y;
            if (abstractComponentCallbacksC0856t4 != null) {
                obj.f6016e = abstractComponentCallbacksC0856t4.f6154e;
            }
            arrayList3.addAll(this.f5998k.keySet());
            arrayList4.addAll(this.f5998k.values());
            obj.f6019j = new ArrayList(this.f5979E);
            bundle2.putParcelable("state", obj);
            for (String str2 : this.f5999l.keySet()) {
                bundle2.putBundle(V.e("result_", str2), (Bundle) this.f5999l.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(V.e("fragment_", str3), (Bundle) hashMap2.get(str3));
            }
        }
        return bundle2;
    }

    public final void W() {
        synchronized (this.f5989a) {
            try {
                if (this.f5989a.size() == 1) {
                    this.f6008v.f6179i.removeCallbacks(this.f5988O);
                    this.f6008v.f6179i.post(this.f5988O);
                    e0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void X(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t, boolean z3) {
        ViewGroup G3 = G(abstractComponentCallbacksC0856t);
        if (G3 != null && (G3 instanceof y)) {
            ((y) G3).setDrawDisappearingViewsLast(!z3);
        }
    }

    public final void Y(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t, EnumC0336l enumC0336l) {
        if (abstractComponentCallbacksC0856t.equals(this.f5991c.f(abstractComponentCallbacksC0856t.f6154e)) && (abstractComponentCallbacksC0856t.f6169t == null || abstractComponentCallbacksC0856t.f6168s == this)) {
            abstractComponentCallbacksC0856t.f6146L = enumC0336l;
            return;
        }
        throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0856t + " is not an active fragment of FragmentManager " + this);
    }

    public final void Z(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (abstractComponentCallbacksC0856t != null) {
            if (!abstractComponentCallbacksC0856t.equals(this.f5991c.f(abstractComponentCallbacksC0856t.f6154e)) || (abstractComponentCallbacksC0856t.f6169t != null && abstractComponentCallbacksC0856t.f6168s != this)) {
                throw new IllegalArgumentException("Fragment " + abstractComponentCallbacksC0856t + " is not an active fragment of FragmentManager " + this);
            }
        }
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = this.f6011y;
        this.f6011y = abstractComponentCallbacksC0856t;
        r(abstractComponentCallbacksC0856t2);
        r(this.f6011y);
    }

    public final O a(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        String str = abstractComponentCallbacksC0856t.f6145K;
        if (str != null) {
            AbstractC0898d.c(abstractComponentCallbacksC0856t, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "add: " + abstractComponentCallbacksC0856t);
        }
        O g3 = g(abstractComponentCallbacksC0856t);
        abstractComponentCallbacksC0856t.f6168s = this;
        L1.m mVar = this.f5991c;
        mVar.p(g3);
        if (!abstractComponentCallbacksC0856t.f6135A) {
            mVar.a(abstractComponentCallbacksC0856t);
            abstractComponentCallbacksC0856t.f6161l = false;
            abstractComponentCallbacksC0856t.f6143I = false;
            if (K(abstractComponentCallbacksC0856t)) {
                this.f5980F = true;
            }
        }
        return g3;
    }

    public final void a0(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        int i3;
        int i4;
        int i5;
        int i6;
        ViewGroup G3 = G(abstractComponentCallbacksC0856t);
        if (G3 != null) {
            C0855s c0855s = abstractComponentCallbacksC0856t.f6142H;
            boolean z3 = false;
            if (c0855s == null) {
                i3 = 0;
            } else {
                i3 = c0855s.f6126b;
            }
            if (c0855s == null) {
                i4 = 0;
            } else {
                i4 = c0855s.f6127c;
            }
            int i7 = i4 + i3;
            if (c0855s == null) {
                i5 = 0;
            } else {
                i5 = c0855s.d;
            }
            int i8 = i5 + i7;
            if (c0855s == null) {
                i6 = 0;
            } else {
                i6 = c0855s.f6128e;
            }
            if (i6 + i8 > 0) {
                if (G3.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    G3.setTag(R.id.visible_removing_fragment_view_tag, abstractComponentCallbacksC0856t);
                }
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = (AbstractComponentCallbacksC0856t) G3.getTag(R.id.visible_removing_fragment_view_tag);
                C0855s c0855s2 = abstractComponentCallbacksC0856t.f6142H;
                if (c0855s2 != null) {
                    z3 = c0855s2.f6125a;
                }
                if (abstractComponentCallbacksC0856t2.f6142H != null) {
                    abstractComponentCallbacksC0856t2.l().f6125a = z3;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(C0858v c0858v, n1.C c3, AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        L l3;
        String str;
        C0858v c0858v2;
        if (this.f6008v == null) {
            this.f6008v = c0858v;
            this.f6009w = c3;
            this.f6010x = abstractComponentCallbacksC0856t;
            CopyOnWriteArrayList copyOnWriteArrayList = this.f6002o;
            if (abstractComponentCallbacksC0856t != 0) {
                copyOnWriteArrayList.add(new E(abstractComponentCallbacksC0856t));
            } else if (c0858v instanceof M) {
                copyOnWriteArrayList.add(c0858v);
            }
            if (this.f6010x != null) {
                e0();
            }
            if (c0858v instanceof c.y) {
                c.x b3 = c0858v.f6181k.b();
                this.f5994g = b3;
                if (abstractComponentCallbacksC0856t != 0) {
                    c0858v2 = abstractComponentCallbacksC0856t;
                } else {
                    c0858v2 = c0858v;
                }
                b3.getClass();
                C0837B onBackPressedCallback = this.f5996i;
                kotlin.jvm.internal.i.e(onBackPressedCallback, "onBackPressedCallback");
                androidx.lifecycle.t i3 = c0858v2.i();
                if (i3.f3408c != EnumC0336l.f3398a) {
                    onBackPressedCallback.f5964b.add(new c.u(b3, i3, onBackPressedCallback));
                    b3.c();
                    onBackPressedCallback.f5965c = new c.w(0, b3, c.x.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
                }
            }
            boolean z3 = false;
            if (abstractComponentCallbacksC0856t != 0) {
                L l4 = abstractComponentCallbacksC0856t.f6168s.f5987N;
                HashMap hashMap = l4.d;
                L l5 = (L) hashMap.get(abstractComponentCallbacksC0856t.f6154e);
                if (l5 == null) {
                    l5 = new L(l4.f6022f);
                    hashMap.put(abstractComponentCallbacksC0856t.f6154e, l5);
                }
                this.f5987N = l5;
            } else if (c0858v instanceof androidx.lifecycle.N) {
                androidx.lifecycle.M store = c0858v.f6181k.g();
                kotlin.jvm.internal.i.e(store, "store");
                A.a defaultCreationExtras = A.a.f0b;
                kotlin.jvm.internal.i.e(defaultCreationExtras, "defaultCreationExtras");
                String canonicalName = L.class.getCanonicalName();
                if (canonicalName != null) {
                    String key = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
                    kotlin.jvm.internal.i.e(key, "key");
                    LinkedHashMap linkedHashMap = store.f3385a;
                    androidx.lifecycle.K k3 = (androidx.lifecycle.K) linkedHashMap.get(key);
                    if (L.class.isInstance(k3)) {
                        kotlin.jvm.internal.i.c(k3, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
                    } else {
                        ((LinkedHashMap) new A.c(defaultCreationExtras).f1a).put(androidx.lifecycle.L.f3384b, key);
                        try {
                            l3 = new L(true);
                        } catch (AbstractMethodError unused) {
                            l3 = new L(true);
                        }
                        k3 = l3;
                        androidx.lifecycle.K k4 = (androidx.lifecycle.K) linkedHashMap.put(key, k3);
                        if (k4 != null) {
                            k4.a();
                        }
                    }
                    this.f5987N = (L) k3;
                } else {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
            } else {
                this.f5987N = new L(false);
            }
            L l6 = this.f5987N;
            if (this.f5981G || this.f5982H) {
                z3 = true;
            }
            l6.f6024h = z3;
            this.f5991c.f883g = l6;
            C0858v c0858v3 = this.f6008v;
            if ((c0858v3 instanceof F.g) && abstractComponentCallbacksC0856t == 0) {
                F.e c4 = c0858v3.c();
                c4.g("android:support:fragments", new C0372e(this, 2));
                Bundle d = c4.d("android:support:fragments");
                if (d != null) {
                    U(d);
                }
            }
            C0858v c0858v4 = this.f6008v;
            if (c0858v4 instanceof InterfaceC0535d) {
                AbstractActivityC0859w abstractActivityC0859w = c0858v4.f6181k;
                if (abstractComponentCallbacksC0856t != 0) {
                    str = W0.z.h(new StringBuilder(), abstractComponentCallbacksC0856t.f6154e, ":");
                } else {
                    str = "";
                }
                String e3 = V.e("FragmentManager:", str);
                String f3 = W0.z.f(e3, "StartActivityForResult");
                C0556a c0556a = new C0556a(1);
                D1.i iVar = new D1.i(this, 22);
                c.h hVar = abstractActivityC0859w.f3637j;
                this.f5976B = hVar.c(f3, c0556a, iVar);
                this.f5977C = hVar.c(W0.z.f(e3, "StartIntentSenderForResult"), new C0556a(2), new d0.j(this, 20));
                this.f5978D = hVar.c(W0.z.f(e3, "RequestPermissions"), new C0556a(0), new j1.c(this, 21));
            }
            C0858v c0858v5 = this.f6008v;
            if (c0858v5 instanceof m.i) {
                c0858v5.d(this.f6003p);
            }
            C0858v c0858v6 = this.f6008v;
            if (c0858v6 instanceof m.j) {
                c0858v6.f6181k.f3639l.add(this.f6004q);
            }
            C0858v c0858v7 = this.f6008v;
            if (c0858v7 instanceof l.C) {
                c0858v7.f6181k.f3641n.add(this.f6005r);
            }
            C0858v c0858v8 = this.f6008v;
            if (c0858v8 instanceof l.D) {
                c0858v8.f6181k.f3642o.add(this.f6006s);
            }
            C0858v c0858v9 = this.f6008v;
            if ((c0858v9 instanceof t.b) && abstractComponentCallbacksC0856t == 0) {
                AbstractActivityC0859w abstractActivityC0859w2 = c0858v9.f6181k;
                C c5 = this.f6007t;
                t.c cVar = abstractActivityC0859w2.f3631c;
                ((CopyOnWriteArrayList) cVar.f5664b).add(c5);
                ((G1.b) cVar.f5663a).run();
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    public final void c(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "attach: " + abstractComponentCallbacksC0856t);
        }
        if (abstractComponentCallbacksC0856t.f6135A) {
            abstractComponentCallbacksC0856t.f6135A = false;
            if (!abstractComponentCallbacksC0856t.f6160k) {
                this.f5991c.a(abstractComponentCallbacksC0856t);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "add from attach: " + abstractComponentCallbacksC0856t);
                }
                if (K(abstractComponentCallbacksC0856t)) {
                    this.f5980F = true;
                }
            }
        }
    }

    public final void c0() {
        Iterator it = this.f5991c.h().iterator();
        while (it.hasNext()) {
            O o3 = (O) it.next();
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = o3.f6040c;
            if (abstractComponentCallbacksC0856t.f6140F) {
                if (this.f5990b) {
                    this.f5984J = true;
                } else {
                    abstractComponentCallbacksC0856t.f6140F = false;
                    o3.j();
                }
            }
        }
    }

    public final void d() {
        this.f5990b = false;
        this.f5986L.clear();
        this.f5985K.clear();
    }

    public final void d0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new S());
        C0858v c0858v = this.f6008v;
        if (c0858v != null) {
            try {
                c0858v.f6181k.dump("  ", null, printWriter, new String[0]);
            } catch (Exception e3) {
                Log.e("FragmentManager", "Failed dumping state", e3);
            }
        } else {
            try {
                w("  ", null, printWriter, new String[0]);
            } catch (Exception e4) {
                Log.e("FragmentManager", "Failed dumping state", e4);
            }
        }
        throw illegalStateException;
    }

    public final HashSet e() {
        C0849l c0849l;
        HashSet hashSet = new HashSet();
        Iterator it = this.f5991c.h().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((O) it.next()).f6040c.f6139E;
            if (viewGroup != null) {
                C0583c factory = I();
                kotlin.jvm.internal.i.e(factory, "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0849l) {
                    c0849l = (C0849l) tag;
                } else {
                    c0849l = new C0849l(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, c0849l);
                }
                hashSet.add(c0849l);
            }
        }
        return hashSet;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [u2.a, kotlin.jvm.internal.h] */
    /* JADX WARN: Type inference failed for: r2v6, types: [u2.a, kotlin.jvm.internal.h] */
    public final void e0() {
        int i3;
        synchronized (this.f5989a) {
            try {
                boolean z3 = true;
                if (!this.f5989a.isEmpty()) {
                    C0837B c0837b = this.f5996i;
                    c0837b.f5963a = true;
                    ?? r22 = c0837b.f5965c;
                    if (r22 != 0) {
                        r22.invoke();
                    }
                    if (Log.isLoggable("FragmentManager", 3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                int size = this.d.size();
                if (this.f5995h != null) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (size + i3 <= 0 || !N(this.f6010x)) {
                    z3 = false;
                }
                if (Log.isLoggable("FragmentManager", 3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z3);
                }
                C0837B c0837b2 = this.f5996i;
                c0837b2.f5963a = z3;
                ?? r02 = c0837b2.f5965c;
                if (r02 != 0) {
                    r02.invoke();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final HashSet f(ArrayList arrayList, int i3, int i4) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i3 < i4) {
            Iterator it = ((C0838a) arrayList.get(i3)).f6057a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = ((P) it.next()).f6043b;
                if (abstractComponentCallbacksC0856t != null && (viewGroup = abstractComponentCallbacksC0856t.f6139E) != null) {
                    hashSet.add(C0849l.e(viewGroup, this));
                }
            }
            i3++;
        }
        return hashSet;
    }

    public final O g(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        String str = abstractComponentCallbacksC0856t.f6154e;
        L1.m mVar = this.f5991c;
        O o3 = (O) ((HashMap) mVar.f882c).get(str);
        if (o3 != null) {
            return o3;
        }
        O o4 = new O(this.f6001n, mVar, abstractComponentCallbacksC0856t);
        o4.l(this.f6008v.f6178h.getClassLoader());
        o4.f6041e = this.u;
        return o4;
    }

    public final void h(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "detach: " + abstractComponentCallbacksC0856t);
        }
        if (!abstractComponentCallbacksC0856t.f6135A) {
            abstractComponentCallbacksC0856t.f6135A = true;
            if (abstractComponentCallbacksC0856t.f6160k) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "remove from detach: " + abstractComponentCallbacksC0856t);
                }
                L1.m mVar = this.f5991c;
                synchronized (((ArrayList) mVar.f881b)) {
                    ((ArrayList) mVar.f881b).remove(abstractComponentCallbacksC0856t);
                }
                abstractComponentCallbacksC0856t.f6160k = false;
                if (K(abstractComponentCallbacksC0856t)) {
                    this.f5980F = true;
                }
                a0(abstractComponentCallbacksC0856t);
            }
        }
    }

    public final void i(boolean z3) {
        if (z3 && (this.f6008v instanceof m.i)) {
            d0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null) {
                abstractComponentCallbacksC0856t.f6138D = true;
                if (z3) {
                    abstractComponentCallbacksC0856t.u.i(true);
                }
            }
        }
    }

    public final boolean j() {
        boolean z3;
        if (this.u < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null) {
                if (!abstractComponentCallbacksC0856t.f6174z) {
                    z3 = abstractComponentCallbacksC0856t.u.j();
                } else {
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean k() {
        boolean z3;
        if (this.u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z4 = false;
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null && M(abstractComponentCallbacksC0856t)) {
                if (!abstractComponentCallbacksC0856t.f6174z) {
                    z3 = abstractComponentCallbacksC0856t.u.k();
                } else {
                    z3 = false;
                }
                if (z3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(abstractComponentCallbacksC0856t);
                    z4 = true;
                }
            }
        }
        if (this.f5992e != null) {
            for (int i3 = 0; i3 < this.f5992e.size(); i3++) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = (AbstractComponentCallbacksC0856t) this.f5992e.get(i3);
                if (arrayList == null || !arrayList.contains(abstractComponentCallbacksC0856t2)) {
                    abstractComponentCallbacksC0856t2.getClass();
                }
            }
        }
        this.f5992e = arrayList;
        return z4;
    }

    public final void l() {
        boolean z3 = true;
        this.f5983I = true;
        A(true);
        x();
        C0858v c0858v = this.f6008v;
        boolean z4 = c0858v instanceof androidx.lifecycle.N;
        L1.m mVar = this.f5991c;
        if (z4) {
            z3 = ((L) mVar.f883g).f6023g;
        } else {
            AbstractActivityC0859w abstractActivityC0859w = c0858v.f6178h;
            if (abstractActivityC0859w instanceof Activity) {
                z3 = true ^ abstractActivityC0859w.isChangingConfigurations();
            }
        }
        if (z3) {
            for (C0840c c0840c : this.f5998k.values()) {
                for (String str : c0840c.f6087a) {
                    ((L) mVar.f883g).b(str, false);
                }
            }
        }
        u(-1);
        C0858v c0858v2 = this.f6008v;
        if (c0858v2 instanceof m.j) {
            AbstractActivityC0859w abstractActivityC0859w2 = c0858v2.f6181k;
            abstractActivityC0859w2.f3639l.remove(this.f6004q);
        }
        C0858v c0858v3 = this.f6008v;
        if (c0858v3 instanceof m.i) {
            c0858v3.e(this.f6003p);
        }
        C0858v c0858v4 = this.f6008v;
        if (c0858v4 instanceof l.C) {
            AbstractActivityC0859w abstractActivityC0859w3 = c0858v4.f6181k;
            abstractActivityC0859w3.f3641n.remove(this.f6005r);
        }
        C0858v c0858v5 = this.f6008v;
        if (c0858v5 instanceof l.D) {
            AbstractActivityC0859w abstractActivityC0859w4 = c0858v5.f6181k;
            abstractActivityC0859w4.f3642o.remove(this.f6006s);
        }
        C0858v c0858v6 = this.f6008v;
        if ((c0858v6 instanceof t.b) && this.f6010x == null) {
            AbstractActivityC0859w abstractActivityC0859w5 = c0858v6.f6181k;
            C c3 = this.f6007t;
            t.c cVar = abstractActivityC0859w5.f3631c;
            ((CopyOnWriteArrayList) cVar.f5664b).remove(c3);
            if (((HashMap) cVar.f5665c).remove(c3) == null) {
                ((G1.b) cVar.f5663a).run();
            } else {
                throw new ClassCastException();
            }
        }
        this.f6008v = null;
        this.f6009w = null;
        this.f6010x = null;
        if (this.f5994g != null) {
            Iterator it = this.f5996i.f5964b.iterator();
            while (it.hasNext()) {
                ((InterfaceC0370c) it.next()).cancel();
            }
            this.f5994g = null;
        }
        A1.b bVar = this.f5976B;
        if (bVar != null) {
            bVar.m0();
            this.f5977C.m0();
            this.f5978D.m0();
        }
    }

    public final void m(boolean z3) {
        if (z3 && (this.f6008v instanceof m.j)) {
            d0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null) {
                abstractComponentCallbacksC0856t.f6138D = true;
                if (z3) {
                    abstractComponentCallbacksC0856t.u.m(true);
                }
            }
        }
    }

    public final void n(boolean z3, boolean z4) {
        if (z4 && (this.f6008v instanceof l.C)) {
            d0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null && z4) {
                abstractComponentCallbacksC0856t.u.n(z3, true);
            }
        }
    }

    public final void o() {
        Iterator it = this.f5991c.i().iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) it.next();
            if (abstractComponentCallbacksC0856t != null) {
                abstractComponentCallbacksC0856t.s();
                abstractComponentCallbacksC0856t.u.o();
            }
        }
    }

    public final boolean p() {
        boolean z3;
        if (this.u < 1) {
            return false;
        }
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null) {
                if (!abstractComponentCallbacksC0856t.f6174z) {
                    z3 = abstractComponentCallbacksC0856t.u.p();
                } else {
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.u < 1) {
            return;
        }
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null && !abstractComponentCallbacksC0856t.f6174z) {
                abstractComponentCallbacksC0856t.u.q();
            }
        }
    }

    public final void r(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        if (abstractComponentCallbacksC0856t != null) {
            if (abstractComponentCallbacksC0856t.equals(this.f5991c.f(abstractComponentCallbacksC0856t.f6154e))) {
                abstractComponentCallbacksC0856t.f6168s.getClass();
                boolean N2 = N(abstractComponentCallbacksC0856t);
                Boolean bool = abstractComponentCallbacksC0856t.f6159j;
                if (bool == null || bool.booleanValue() != N2) {
                    abstractComponentCallbacksC0856t.f6159j = Boolean.valueOf(N2);
                    J j3 = abstractComponentCallbacksC0856t.u;
                    j3.e0();
                    j3.r(j3.f6011y);
                }
            }
        }
    }

    public final void s(boolean z3, boolean z4) {
        if (z4 && (this.f6008v instanceof l.D)) {
            d0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null && z4) {
                abstractComponentCallbacksC0856t.u.s(z3, true);
            }
        }
    }

    public final boolean t() {
        boolean z3;
        if (this.u < 1) {
            return false;
        }
        boolean z4 = false;
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : this.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null && M(abstractComponentCallbacksC0856t)) {
                if (!abstractComponentCallbacksC0856t.f6174z) {
                    z3 = abstractComponentCallbacksC0856t.u.t();
                } else {
                    z3 = false;
                }
                if (z3) {
                    z4 = true;
                }
            }
        }
        return z4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6010x;
        if (abstractComponentCallbacksC0856t != null) {
            sb.append(abstractComponentCallbacksC0856t.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f6010x)));
            sb.append("}");
        } else {
            C0858v c0858v = this.f6008v;
            if (c0858v != null) {
                sb.append(c0858v.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f6008v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i3) {
        try {
            this.f5990b = true;
            for (O o3 : ((HashMap) this.f5991c.f882c).values()) {
                if (o3 != null) {
                    o3.f6041e = i3;
                }
            }
            O(i3, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0849l) it.next()).d();
            }
            this.f5990b = false;
            A(true);
        } catch (Throwable th) {
            this.f5990b = false;
            throw th;
        }
    }

    public final void v() {
        if (this.f5984J) {
            this.f5984J = false;
            c0();
        }
    }

    public final void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String f3 = W0.z.f(str, "    ");
        L1.m mVar = this.f5991c;
        mVar.getClass();
        String str2 = str + "    ";
        HashMap hashMap = (HashMap) mVar.f882c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (O o3 : hashMap.values()) {
                printWriter.print(str);
                if (o3 != null) {
                    AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = o3.f6040c;
                    printWriter.println(abstractComponentCallbacksC0856t);
                    abstractComponentCallbacksC0856t.k(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) mVar.f881b;
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i3 = 0; i3 < size2; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(((AbstractComponentCallbacksC0856t) arrayList.get(i3)).toString());
            }
        }
        ArrayList arrayList2 = this.f5992e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i4 = 0; i4 < size; i4++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(((AbstractComponentCallbacksC0856t) this.f5992e.get(i4)).toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i5 = 0; i5 < size3; i5++) {
                C0838a c0838a = (C0838a) this.d.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(c0838a.toString());
                c0838a.f(f3, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f5997j.get());
        synchronized (this.f5989a) {
            try {
                int size4 = this.f5989a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i6 = 0; i6 < size4; i6++) {
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i6);
                        printWriter.print(": ");
                        printWriter.println((G) this.f5989a.get(i6));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f6008v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f6009w);
        if (this.f6010x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f6010x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f5981G);
        printWriter.print(" mStopped=");
        printWriter.print(this.f5982H);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f5983I);
        if (this.f5980F) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f5980F);
        }
    }

    public final void x() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0849l) it.next()).d();
        }
    }

    public final void y(G g3, boolean z3) {
        if (!z3) {
            if (this.f6008v == null) {
                if (this.f5983I) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (this.f5981G || this.f5982H) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f5989a) {
            try {
                if (this.f6008v == null) {
                    if (z3) {
                        return;
                    }
                    throw new IllegalStateException("Activity has been destroyed");
                }
                this.f5989a.add(g3);
                W();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(boolean z3) {
        if (!this.f5990b) {
            if (this.f6008v == null) {
                if (this.f5983I) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (Looper.myLooper() == this.f6008v.f6179i.getLooper()) {
                if (!z3 && (this.f5981G || this.f5982H)) {
                    throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
                }
                if (this.f5985K == null) {
                    this.f5985K = new ArrayList();
                    this.f5986L = new ArrayList();
                    return;
                }
                return;
            } else {
                throw new IllegalStateException("Must be called from main thread of fragment host");
            }
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }
}
