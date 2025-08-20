package com.google.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
/* renamed from: com.google.protobuf.w0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0502w0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Class f4583a;

    /* renamed from: b  reason: collision with root package name */
    public static final I0 f4584b;

    /* renamed from: c  reason: collision with root package name */
    public static final I0 f4585c;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.protobuf.I0, java.lang.Object] */
    static {
        Class<?> cls;
        Class<?> cls2;
        I0 i02 = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f4583a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                i02 = (I0) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        f4584b = i02;
        f4585c = new Object();
    }

    public static void A(I0 i02, Object obj, Object obj2) {
        i02.getClass();
        G g3 = (G) obj;
        H0 h02 = g3.unknownFields;
        H0 h03 = ((G) obj2).unknownFields;
        H0 h04 = H0.f4422f;
        if (!h04.equals(h03)) {
            if (h04.equals(h02)) {
                int i3 = h02.f4423a + h03.f4423a;
                int[] copyOf = Arrays.copyOf(h02.f4424b, i3);
                System.arraycopy(h03.f4424b, 0, copyOf, h02.f4423a, h03.f4423a);
                Object[] copyOf2 = Arrays.copyOf(h02.f4425c, i3);
                System.arraycopy(h03.f4425c, 0, copyOf2, h02.f4423a, h03.f4423a);
                h02 = new H0(i3, copyOf, copyOf2, true);
            } else {
                h02.getClass();
                if (!h03.equals(h04)) {
                    if (h02.f4426e) {
                        int i4 = h02.f4423a + h03.f4423a;
                        h02.a(i4);
                        System.arraycopy(h03.f4424b, 0, h02.f4424b, h02.f4423a, h03.f4423a);
                        System.arraycopy(h03.f4425c, 0, h02.f4425c, h02.f4423a, h03.f4423a);
                        h02.f4423a = i4;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        g3.unknownFields = h02;
    }

    public static boolean B(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static void C(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Boolean) list.get(i6)).getClass();
                    Logger logger = AbstractC0497u.d;
                    i5++;
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.v0(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.w0(i3, ((Boolean) list.get(i4)).booleanValue());
                i4++;
            }
        }
    }

    public static void D(int i3, List list, C0461b0 c0461b0) {
        if (list != null && !list.isEmpty()) {
            c0461b0.getClass();
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((AbstractC0497u) c0461b0.f4486a).y0(i3, (AbstractC0482m) list.get(i4));
            }
        }
    }

    public static void E(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Double) list.get(i6)).getClass();
                    Logger logger = AbstractC0497u.d;
                    i5 += 8;
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.D0(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                double doubleValue = ((Double) list.get(i4)).doubleValue();
                abstractC0497u.getClass();
                abstractC0497u.C0(i3, Double.doubleToRawLongBits(doubleValue));
                i4++;
            }
        }
    }

    public static void F(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0497u.h0(((Integer) list.get(i6)).intValue());
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.F0(((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.E0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    public static void G(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    Logger logger = AbstractC0497u.d;
                    i5 += 4;
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.B0(((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.A0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    public static void H(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Long) list.get(i6)).getClass();
                    Logger logger = AbstractC0497u.d;
                    i5 += 8;
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.D0(((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.C0(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    public static void I(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Float) list.get(i6)).getClass();
                    Logger logger = AbstractC0497u.d;
                    i5 += 4;
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.B0(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                float floatValue = ((Float) list.get(i4)).floatValue();
                abstractC0497u.getClass();
                abstractC0497u.A0(i3, Float.floatToRawIntBits(floatValue));
                i4++;
            }
        }
    }

    public static void J(int i3, List list, C0461b0 c0461b0, InterfaceC0500v0 interfaceC0500v0) {
        if (list != null && !list.isEmpty()) {
            c0461b0.getClass();
            for (int i4 = 0; i4 < list.size(); i4++) {
                c0461b0.i(i3, list.get(i4), interfaceC0500v0);
            }
        }
    }

    public static void K(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0497u.h0(((Integer) list.get(i6)).intValue());
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.F0(((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.E0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    public static void L(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0497u.t0(((Long) list.get(i6)).longValue());
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.O0(((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.N0(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    public static void M(int i3, List list, C0461b0 c0461b0, InterfaceC0500v0 interfaceC0500v0) {
        if (list != null && !list.isEmpty()) {
            c0461b0.getClass();
            for (int i4 = 0; i4 < list.size(); i4++) {
                c0461b0.l(i3, list.get(i4), interfaceC0500v0);
            }
        }
    }

    public static void N(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    Logger logger = AbstractC0497u.d;
                    i5 += 4;
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.B0(((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.A0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    public static void O(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Long) list.get(i6)).getClass();
                    Logger logger = AbstractC0497u.d;
                    i5 += 8;
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.D0(((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.C0(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    public static void P(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    int intValue = ((Integer) list.get(i6)).intValue();
                    i5 += AbstractC0497u.r0((intValue >> 31) ^ (intValue << 1));
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    int intValue2 = ((Integer) list.get(i4)).intValue();
                    abstractC0497u.M0((intValue2 >> 31) ^ (intValue2 << 1));
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                int intValue3 = ((Integer) list.get(i4)).intValue();
                abstractC0497u.L0(i3, (intValue3 >> 31) ^ (intValue3 << 1));
                i4++;
            }
        }
    }

    public static void Q(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    long longValue = ((Long) list.get(i6)).longValue();
                    i5 += AbstractC0497u.t0((longValue >> 63) ^ (longValue << 1));
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    long longValue2 = ((Long) list.get(i4)).longValue();
                    abstractC0497u.O0((longValue2 >> 63) ^ (longValue2 << 1));
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                long longValue3 = ((Long) list.get(i4)).longValue();
                abstractC0497u.N0(i3, (longValue3 >> 63) ^ (longValue3 << 1));
                i4++;
            }
        }
    }

    public static void R(int i3, List list, C0461b0 c0461b0) {
        if (list != null && !list.isEmpty()) {
            c0461b0.getClass();
            boolean z3 = list instanceof V;
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                V v3 = (V) list;
                while (i4 < list.size()) {
                    Object b3 = v3.b(i4);
                    if (b3 instanceof String) {
                        abstractC0497u.I0(i3, (String) b3);
                    } else {
                        abstractC0497u.y0(i3, (AbstractC0482m) b3);
                    }
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.I0(i3, (String) list.get(i4));
                i4++;
            }
        }
    }

    public static void S(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0497u.r0(((Integer) list.get(i6)).intValue());
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.M0(((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.L0(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    public static void T(int i3, List list, C0461b0 c0461b0, boolean z3) {
        if (list != null && !list.isEmpty()) {
            AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
            int i4 = 0;
            if (z3) {
                abstractC0497u.K0(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += AbstractC0497u.t0(((Long) list.get(i6)).longValue());
                }
                abstractC0497u.M0(i5);
                while (i4 < list.size()) {
                    abstractC0497u.O0(((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                abstractC0497u.N0(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    public static int a(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC0497u.X(i3) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int p02 = AbstractC0497u.p0(i3) * size;
        for (int i4 = 0; i4 < list.size(); i4++) {
            p02 += AbstractC0497u.Z((AbstractC0482m) list.get(i4));
        }
        return p02;
    }

    public static int d(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0497u.p0(i3) * size) + e(list);
    }

    public static int e(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof K) {
            K k3 = (K) list;
            i3 = 0;
            while (i4 < size) {
                k3.i(i4);
                i3 += AbstractC0497u.h0(k3.f4428b[i4]);
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += AbstractC0497u.h0(((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int f(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC0497u.c0(i3) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return AbstractC0497u.d0(i3) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i3, List list, InterfaceC0500v0 interfaceC0500v0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            i4 += AbstractC0497u.f0(i3, (AbstractC0458a) list.get(i5), interfaceC0500v0);
        }
        return i4;
    }

    public static int k(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0497u.p0(i3) * size) + l(list);
    }

    public static int l(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof K) {
            K k3 = (K) list;
            i3 = 0;
            while (i4 < size) {
                k3.i(i4);
                i3 += AbstractC0497u.h0(k3.f4428b[i4]);
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += AbstractC0497u.h0(((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int m(int i3, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (AbstractC0497u.p0(i3) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof Z) {
            Z z3 = (Z) list;
            if (size <= 0) {
                return 0;
            }
            z3.i(0);
            throw null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            i3 += AbstractC0497u.t0(((Long) list.get(i4)).longValue());
        }
        return i3;
    }

    public static int o(int i3, Object obj, InterfaceC0500v0 interfaceC0500v0) {
        int p02 = AbstractC0497u.p0(i3);
        int c3 = ((AbstractC0458a) obj).c(interfaceC0500v0);
        return AbstractC0497u.r0(c3) + c3 + p02;
    }

    public static int p(int i3, List list, InterfaceC0500v0 interfaceC0500v0) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int p02 = AbstractC0497u.p0(i3) * size;
        for (int i4 = 0; i4 < size; i4++) {
            int c3 = ((AbstractC0458a) list.get(i4)).c(interfaceC0500v0);
            p02 += AbstractC0497u.r0(c3) + c3;
        }
        return p02;
    }

    public static int q(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0497u.p0(i3) * size) + r(list);
    }

    public static int r(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof K) {
            K k3 = (K) list;
            i3 = 0;
            while (i4 < size) {
                k3.i(i4);
                int i5 = k3.f4428b[i4];
                i3 += AbstractC0497u.r0((i5 >> 31) ^ (i5 << 1));
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                int intValue = ((Integer) list.get(i4)).intValue();
                i3 += AbstractC0497u.r0((intValue >> 31) ^ (intValue << 1));
                i4++;
            }
        }
        return i3;
    }

    public static int s(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0497u.p0(i3) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof Z) {
            Z z3 = (Z) list;
            if (size <= 0) {
                return 0;
            }
            z3.i(0);
            throw null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            long longValue = ((Long) list.get(i4)).longValue();
            i3 += AbstractC0497u.t0((longValue >> 63) ^ (longValue << 1));
        }
        return i3;
    }

    public static int u(int i3, List list) {
        int o02;
        int o03;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        int p02 = AbstractC0497u.p0(i3) * size;
        if (list instanceof V) {
            V v3 = (V) list;
            while (i4 < size) {
                Object b3 = v3.b(i4);
                if (b3 instanceof AbstractC0482m) {
                    o03 = AbstractC0497u.Z((AbstractC0482m) b3);
                } else {
                    o03 = AbstractC0497u.o0((String) b3);
                }
                p02 = o03 + p02;
                i4++;
            }
        } else {
            while (i4 < size) {
                Object obj = list.get(i4);
                if (obj instanceof AbstractC0482m) {
                    o02 = AbstractC0497u.Z((AbstractC0482m) obj);
                } else {
                    o02 = AbstractC0497u.o0((String) obj);
                }
                p02 = o02 + p02;
                i4++;
            }
        }
        return p02;
    }

    public static int v(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0497u.p0(i3) * size) + w(list);
    }

    public static int w(List list) {
        int i3;
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof K) {
            K k3 = (K) list;
            i3 = 0;
            while (i4 < size) {
                k3.i(i4);
                i3 += AbstractC0497u.r0(k3.f4428b[i4]);
                i4++;
            }
        } else {
            i3 = 0;
            while (i4 < size) {
                i3 += AbstractC0497u.r0(((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
        return i3;
    }

    public static int x(int i3, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (AbstractC0497u.p0(i3) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof Z) {
            Z z3 = (Z) list;
            if (size <= 0) {
                return 0;
            }
            z3.i(0);
            throw null;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            i3 += AbstractC0497u.t0(((Long) list.get(i4)).longValue());
        }
        return i3;
    }

    public static Object z(Object obj, int i3, List list, Object obj2, I0 i02) {
        return obj2;
    }
}
