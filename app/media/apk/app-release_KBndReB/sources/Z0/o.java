package Z0;

import W0.z;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import com.google.protobuf.E0;
import com.google.protobuf.F0;
import d1.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import n1.C;
import n1.C0653d;
import n1.G0;
import n1.H;
import n1.H0;
import n1.InterfaceC0655e;
import n1.J;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import y.V;
import z1.C0900a;
import z1.C0901b;
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final H0 f2663a;

    /* renamed from: b  reason: collision with root package name */
    public static final H0 f2664b;

    /* renamed from: c  reason: collision with root package name */
    public static final H0 f2665c;
    public static final H0 d;

    /* renamed from: e  reason: collision with root package name */
    public static final H0 f2666e;

    /* renamed from: f  reason: collision with root package name */
    public static final H0 f2667f;

    /* renamed from: g  reason: collision with root package name */
    public static final H0 f2668g;

    /* renamed from: h  reason: collision with root package name */
    public static final H0 f2669h;

    /* renamed from: i  reason: collision with root package name */
    public static final H0 f2670i;

    /* renamed from: j  reason: collision with root package name */
    public static final H0 f2671j;

    /* renamed from: k  reason: collision with root package name */
    public static final H0 f2672k;

    /* renamed from: l  reason: collision with root package name */
    public static final H0 f2673l;

    /* renamed from: m  reason: collision with root package name */
    public static final H0 f2674m;

    /* renamed from: n  reason: collision with root package name */
    public static final H0 f2675n;

    /* renamed from: o  reason: collision with root package name */
    public static final H0 f2676o;

    /* renamed from: p  reason: collision with root package name */
    public static final H0 f2677p;

    static {
        G0 S = H0.S();
        S.g(Double.NaN);
        f2663a = (H0) S.b();
        G0 S2 = H0.S();
        S2.d();
        H0.C((H0) S2.f4420b);
        H0 h02 = (H0) S2.b();
        f2664b = h02;
        f2665c = h02;
        G0 S3 = H0.S();
        S3.k("__max__");
        H0 h03 = (H0) S3.b();
        d = h03;
        G0 S4 = H0.S();
        H B3 = J.B();
        B3.f("__type__", h03);
        S4.i(B3);
        f2666e = (H0) S4.b();
        G0 S5 = H0.S();
        S5.k("__vector__");
        H0 h04 = (H0) S5.b();
        f2667f = h04;
        G0 S6 = H0.S();
        H B4 = J.B();
        B4.f("__type__", h04);
        G0 S7 = H0.S();
        S7.f(C0653d.B());
        B4.f("value", (H0) S7.b());
        S6.i(B4);
        f2668g = (H0) S6.b();
        G0 S8 = H0.S();
        S8.d();
        H0.D((H0) S8.f4420b, false);
        f2669h = (H0) S8.b();
        G0 S9 = H0.S();
        S9.g(Double.NaN);
        f2670i = (H0) S9.b();
        G0 S10 = H0.S();
        E0 A3 = F0.A();
        A3.f(Long.MIN_VALUE);
        S10.l(A3);
        f2671j = (H0) S10.b();
        G0 S11 = H0.S();
        S11.k("");
        f2672k = (H0) S11.b();
        G0 S12 = H0.S();
        C0480l c0480l = AbstractC0482m.f4525b;
        S12.d();
        H0.x((H0) S12.f4420b, c0480l);
        f2673l = (H0) S12.b();
        h b3 = h.b();
        G0 S13 = H0.S();
        S13.d();
        H0.y("projects//databases//documents/" + b3.f2648a.c(), (H0) S13.f4420b);
        f2674m = (H0) S13.b();
        G0 S14 = H0.S();
        C0900a A4 = C0901b.A();
        A4.d();
        C0901b.v((C0901b) A4.f4420b, -90.0d);
        A4.d();
        C0901b.w((C0901b) A4.f4420b, -180.0d);
        S14.d();
        H0.z((H0) S14.f4420b, (C0901b) A4.b());
        f2675n = (H0) S14.b();
        G0 S15 = H0.S();
        C0653d y3 = C0653d.y();
        S15.d();
        H0.A(y3, (H0) S15.f4420b);
        f2676o = (H0) S15.b();
        G0 S16 = H0.S();
        S16.j(J.w());
        f2677p = (H0) S16.b();
    }

    public static void a(StringBuilder sb, H0 h02) {
        boolean z3 = true;
        switch (V.g(h02.R())) {
            case 0:
                sb.append("null");
                return;
            case 1:
                sb.append(h02.H());
                return;
            case 2:
                sb.append(h02.M());
                return;
            case 3:
                sb.append(h02.K());
                return;
            case 4:
                F0 Q2 = h02.Q();
                sb.append("time(" + Q2.z() + "," + Q2.y() + ")");
                return;
            case 5:
                sb.append(h02.P());
                return;
            case 6:
                sb.append(r.j(h02.I()));
                return;
            case 7:
                AbstractC0708h.B("Value should be a ReferenceValue", i(h02), new Object[0]);
                sb.append(h.c(h02.O()));
                return;
            case 8:
                C0901b L3 = h02.L();
                sb.append("geo(" + L3.y() + "," + L3.z() + ")");
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                C0653d G3 = h02.G();
                sb.append("[");
                for (int i3 = 0; i3 < G3.A(); i3++) {
                    a(sb, G3.z(i3));
                    if (i3 != G3.A() - 1) {
                        sb.append(",");
                    }
                }
                sb.append("]");
                return;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                J N2 = h02.N();
                ArrayList arrayList = new ArrayList(N2.y().keySet());
                Collections.sort(arrayList);
                sb.append("{");
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!z3) {
                        sb.append(",");
                    } else {
                        z3 = false;
                    }
                    sb.append(str);
                    sb.append(":");
                    a(sb, N2.A(str));
                }
                sb.append("}");
                return;
            default:
                AbstractC0708h.r("Invalid value type: ".concat(z.r(h02.R())), new Object[0]);
                throw null;
        }
    }

    public static int b(H0 h02, H0 h03) {
        int i3 = 0;
        int l3 = l(h02);
        int l4 = l(h03);
        if (l3 != l4) {
            return r.d(l3, l4);
        }
        if (l3 != Integer.MAX_VALUE) {
            switch (l3) {
                case 0:
                    return 0;
                case 1:
                    boolean H2 = h02.H();
                    boolean H3 = h03.H();
                    X1.b bVar = r.f4677a;
                    if (H2 == H3) {
                        return 0;
                    }
                    if (H2) {
                        return 1;
                    }
                    return -1;
                case 2:
                    if (h02.R() == 4) {
                        double K3 = h02.K();
                        if (h03.R() == 4) {
                            double K4 = h03.K();
                            X1.b bVar2 = r.f4677a;
                            return C.q(K3, K4);
                        } else if (h03.R() == 3) {
                            return r.e(K3, h03.M());
                        }
                    } else if (h02.R() == 3) {
                        long M = h02.M();
                        if (h03.R() == 3) {
                            long M3 = h03.M();
                            X1.b bVar3 = r.f4677a;
                            return Long.compare(M, M3);
                        } else if (h03.R() == 4) {
                            return r.e(h03.K(), M) * (-1);
                        }
                    }
                    AbstractC0708h.r("Unexpected values: %s vs %s", h02, h03);
                    throw null;
                case 3:
                    F0 Q2 = h02.Q();
                    F0 Q3 = h03.Q();
                    long z3 = Q2.z();
                    long z4 = Q3.z();
                    X1.b bVar4 = r.f4677a;
                    int compare = Long.compare(z3, z4);
                    if (compare == 0) {
                        return r.d(Q2.y(), Q3.y());
                    }
                    return compare;
                case 4:
                    F0 h3 = AbstractC0822g.h(h02);
                    F0 h4 = AbstractC0822g.h(h03);
                    long z5 = h3.z();
                    long z6 = h4.z();
                    X1.b bVar5 = r.f4677a;
                    int compare2 = Long.compare(z5, z6);
                    if (compare2 == 0) {
                        return r.d(h3.y(), h4.y());
                    }
                    return compare2;
                case 5:
                    return r.f(h02.P(), h03.P());
                case 6:
                    return r.c(h02.I(), h03.I());
                case 7:
                    String O2 = h02.O();
                    String O3 = h03.O();
                    String[] split = O2.split("/", -1);
                    String[] split2 = O3.split("/", -1);
                    int min = Math.min(split.length, split2.length);
                    while (i3 < min) {
                        int compareTo = split[i3].compareTo(split2[i3]);
                        if (compareTo == 0) {
                            i3++;
                        } else {
                            return compareTo;
                        }
                    }
                    return r.d(split.length, split2.length);
                case 8:
                    C0901b L3 = h02.L();
                    C0901b L4 = h03.L();
                    double y3 = L3.y();
                    double y4 = L4.y();
                    X1.b bVar6 = r.f4677a;
                    int q3 = C.q(y3, y4);
                    if (q3 == 0) {
                        return C.q(L3.z(), L4.z());
                    }
                    return q3;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    return c(h02.G(), h03.G());
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    J N2 = h02.N();
                    J N3 = h03.N();
                    Map y5 = N2.y();
                    Map y6 = N3.y();
                    C0653d G3 = ((H0) y5.get("value")).G();
                    C0653d G4 = ((H0) y6.get("value")).G();
                    int d3 = r.d(G3.A(), G4.A());
                    if (d3 == 0) {
                        return c(G3, G4);
                    }
                    return d3;
                case 11:
                    J N4 = h02.N();
                    J N5 = h03.N();
                    Iterator it = new TreeMap(N4.y()).entrySet().iterator();
                    Iterator it2 = new TreeMap(N5.y()).entrySet().iterator();
                    while (it.hasNext() && it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        int f3 = r.f((String) entry.getKey(), (String) entry2.getKey());
                        if (f3 == 0) {
                            int b3 = b((H0) entry.getValue(), (H0) entry2.getValue());
                            if (b3 != 0) {
                                return b3;
                            }
                        } else {
                            return f3;
                        }
                    }
                    boolean hasNext = it.hasNext();
                    boolean hasNext2 = it2.hasNext();
                    X1.b bVar7 = r.f4677a;
                    if (hasNext != hasNext2) {
                        if (hasNext) {
                            i3 = 1;
                        } else {
                            i3 = -1;
                        }
                    }
                    return i3;
                default:
                    AbstractC0708h.r(V.d(l3, "Invalid value type: "), new Object[0]);
                    throw null;
            }
        }
        return 0;
    }

    public static int c(C0653d c0653d, C0653d c0653d2) {
        int min = Math.min(c0653d.A(), c0653d2.A());
        for (int i3 = 0; i3 < min; i3++) {
            int b3 = b(c0653d.z(i3), c0653d2.z(i3));
            if (b3 != 0) {
                return b3;
            }
        }
        return r.d(c0653d.A(), c0653d2.A());
    }

    public static boolean d(InterfaceC0655e interfaceC0655e, H0 h02) {
        for (H0 h03 : interfaceC0655e.a()) {
            if (e(h03, h02)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c3, code lost:
        if (r5.M() == r6.M()) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c6, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e7, code lost:
        if (java.lang.Double.doubleToLongBits(r5.K()) == java.lang.Double.doubleToLongBits(r6.K())) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean e(n1.H0 r5, n1.H0 r6) {
        /*
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto Lea
            if (r6 != 0) goto Lb
            goto Lea
        Lb:
            int r2 = l(r5)
            int r3 = l(r6)
            if (r2 == r3) goto L16
            return r1
        L16:
            r3 = 2
            r4 = 4
            if (r2 == r3) goto Lac
            if (r2 == r4) goto L9f
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == r3) goto L9e
            switch(r2) {
                case 9: goto L71;
                case 10: goto L29;
                case 11: goto L29;
                default: goto L24;
            }
        L24:
            boolean r5 = r5.equals(r6)
            return r5
        L29:
            n1.J r5 = r5.N()
            n1.J r6 = r6.N()
            int r2 = r5.x()
            int r3 = r6.x()
            if (r2 == r3) goto L3d
        L3b:
            r0 = r1
            goto L70
        L3d:
            java.util.Map r5 = r5.y()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L49:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L70
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.util.Map r3 = r6.y()
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r3 = r3.get(r4)
            n1.H0 r3 = (n1.H0) r3
            java.lang.Object r2 = r2.getValue()
            n1.H0 r2 = (n1.H0) r2
            boolean r2 = e(r2, r3)
            if (r2 != 0) goto L49
            goto L3b
        L70:
            return r0
        L71:
            n1.d r5 = r5.G()
            n1.d r6 = r6.G()
            int r2 = r5.A()
            int r3 = r6.A()
            if (r2 == r3) goto L85
        L83:
            r0 = r1
            goto L9e
        L85:
            r2 = r1
        L86:
            int r3 = r5.A()
            if (r2 >= r3) goto L9e
            n1.H0 r3 = r5.z(r2)
            n1.H0 r4 = r6.z(r2)
            boolean r3 = e(r3, r4)
            if (r3 != 0) goto L9b
            goto L83
        L9b:
            int r2 = r2 + 1
            goto L86
        L9e:
            return r0
        L9f:
            com.google.protobuf.F0 r5 = w0.AbstractC0822g.h(r5)
            com.google.protobuf.F0 r6 = w0.AbstractC0822g.h(r6)
            boolean r5 = r5.equals(r6)
            return r5
        Lac:
            int r2 = r5.R()
            r3 = 3
            if (r2 != r3) goto Lc9
            int r2 = r6.R()
            if (r2 != r3) goto Lc9
            long r2 = r5.M()
            long r5 = r6.M()
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 != 0) goto Lc6
            goto Lc7
        Lc6:
            r0 = r1
        Lc7:
            r1 = r0
            goto Lea
        Lc9:
            int r2 = r5.R()
            if (r2 != r4) goto Lea
            int r2 = r6.R()
            if (r2 != r4) goto Lea
            double r2 = r5.K()
            long r2 = java.lang.Double.doubleToLongBits(r2)
            double r5 = r6.K()
            long r5 = java.lang.Double.doubleToLongBits(r5)
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 != 0) goto Lc6
            goto Lc7
        Lea:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.o.e(n1.H0, n1.H0):boolean");
    }

    public static boolean f(H0 h02) {
        if (h02 != null && h02.R() == 10) {
            return true;
        }
        return false;
    }

    public static boolean g(H0 h02) {
        if (h02 != null && h02.R() == 4) {
            return true;
        }
        return false;
    }

    public static boolean h(H0 h02) {
        if (h02 != null && h02.R() == 3) {
            return true;
        }
        return false;
    }

    public static boolean i(H0 h02) {
        if (h02 != null && h02.R() == 8) {
            return true;
        }
        return false;
    }

    public static boolean j(H0 h02) {
        return f2667f.equals(h02.N().y().get("__type__"));
    }

    public static H0 k(f fVar, h hVar) {
        G0 S = H0.S();
        S.d();
        H0.y("projects/" + fVar.f2643a + "/databases/" + fVar.f2644b + "/documents/" + hVar.f2648a.c(), (H0) S.f4420b);
        return (H0) S.b();
    }

    public static int l(H0 h02) {
        switch (V.g(h02.R())) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return 9;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                if (AbstractC0822g.n(h02)) {
                    return 4;
                }
                if (d.equals(h02.N().y().get("__type__"))) {
                    return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                }
                if (j(h02)) {
                    return 10;
                }
                return 11;
            default:
                AbstractC0708h.r("Invalid value type: ".concat(z.r(h02.R())), new Object[0]);
                throw null;
        }
    }
}
