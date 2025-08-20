package com.google.protobuf;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
/* renamed from: com.google.protobuf.j0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0477j0 implements InterfaceC0500v0 {

    /* renamed from: n  reason: collision with root package name */
    public static final int[] f4506n = new int[0];

    /* renamed from: o  reason: collision with root package name */
    public static final Unsafe f4507o = Q0.j();

    /* renamed from: a  reason: collision with root package name */
    public final int[] f4508a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f4509b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4510c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final AbstractC0458a f4511e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f4512f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f4513g;

    /* renamed from: h  reason: collision with root package name */
    public final int f4514h;

    /* renamed from: i  reason: collision with root package name */
    public final int f4515i;

    /* renamed from: j  reason: collision with root package name */
    public final C0481l0 f4516j;

    /* renamed from: k  reason: collision with root package name */
    public final Y f4517k;

    /* renamed from: l  reason: collision with root package name */
    public final I0 f4518l;

    /* renamed from: m  reason: collision with root package name */
    public final C0469f0 f4519m;

    public C0477j0(int[] iArr, Object[] objArr, int i3, int i4, AbstractC0458a abstractC0458a, int[] iArr2, int i5, int i6, C0481l0 c0481l0, Y y3, I0 i02, C0505y c0505y, C0469f0 c0469f0) {
        this.f4508a = iArr;
        this.f4509b = objArr;
        this.f4510c = i3;
        this.d = i4;
        this.f4512f = abstractC0458a instanceof G;
        this.f4513g = iArr2;
        this.f4514h = i5;
        this.f4515i = i6;
        this.f4516j = c0481l0;
        this.f4517k = y3;
        this.f4518l = i02;
        this.f4511e = abstractC0458a;
        this.f4519m = c0469f0;
    }

    public static C0477j0 B(C0494s0 c0494s0, C0481l0 c0481l0, Y y3, I0 i02, C0505y c0505y, C0469f0 c0469f0) {
        if (c0494s0 instanceof C0494s0) {
            return C(c0494s0, c0481l0, y3, i02, c0505y, c0469f0);
        }
        c0494s0.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.protobuf.C0477j0 C(com.google.protobuf.C0494s0 r33, com.google.protobuf.C0481l0 r34, com.google.protobuf.Y r35, com.google.protobuf.I0 r36, com.google.protobuf.C0505y r37, com.google.protobuf.C0469f0 r38) {
        /*
            Method dump skipped, instructions count: 1004
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0477j0.C(com.google.protobuf.s0, com.google.protobuf.l0, com.google.protobuf.Y, com.google.protobuf.I0, com.google.protobuf.y, com.google.protobuf.f0):com.google.protobuf.j0");
    }

    public static long D(int i3) {
        return i3 & 1048575;
    }

    public static int E(Object obj, long j3) {
        return ((Integer) Q0.f4440c.k(obj, j3)).intValue();
    }

    public static long F(Object obj, long j3) {
        return ((Long) Q0.f4440c.k(obj, j3)).longValue();
    }

    public static Field O(Class cls, String str) {
        Field[] declaredFields;
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            for (Field field : cls.getDeclaredFields()) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int U(int i3) {
        return (i3 & 267386880) >>> 20;
    }

    public static void l(Object obj) {
        if (t(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static int m(byte[] bArr, int i3, int i4, Y0 y02, Class cls, C0468f c0468f) {
        boolean z3;
        switch (y02.ordinal()) {
            case 0:
                c0468f.f4498c = Double.valueOf(A0.h(bArr, i3));
                return i3 + 8;
            case 1:
                c0468f.f4498c = Float.valueOf(A0.n(bArr, i3));
                return i3 + 4;
            case 2:
            case 3:
                int N2 = A0.N(bArr, i3, c0468f);
                c0468f.f4498c = Long.valueOf(c0468f.f4497b);
                return N2;
            case 4:
            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 13:
                int L3 = A0.L(bArr, i3, c0468f);
                c0468f.f4498c = Integer.valueOf(c0468f.f4496a);
                return L3;
            case 5:
            case 15:
                c0468f.f4498c = Long.valueOf(A0.l(bArr, i3));
                return i3 + 8;
            case 6:
            case 14:
                c0468f.f4498c = Integer.valueOf(A0.j(bArr, i3));
                return i3 + 4;
            case 7:
                int N3 = A0.N(bArr, i3, c0468f);
                if (c0468f.f4497b != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c0468f.f4498c = Boolean.valueOf(z3);
                return N3;
            case 8:
                return A0.F(bArr, i3, c0468f);
            case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            default:
                throw new RuntimeException("unsupported field type.");
            case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                InterfaceC0500v0 a3 = C0491q0.f4558c.a(cls);
                G h3 = a3.h();
                int T2 = A0.T(h3, a3, bArr, i3, i4, c0468f);
                a3.j(h3);
                c0468f.f4498c = h3;
                return T2;
            case 11:
                return A0.f(bArr, i3, c0468f);
            case 16:
                int L4 = A0.L(bArr, i3, c0468f);
                c0468f.f4498c = Integer.valueOf(F2.a.c(c0468f.f4496a));
                return L4;
            case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                int N4 = A0.N(bArr, i3, c0468f);
                c0468f.f4498c = Long.valueOf(F2.a.d(c0468f.f4497b));
                return N4;
        }
    }

    public static boolean t(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof G) {
            return ((G) obj).n();
        }
        return true;
    }

    public final Object A(Object obj, int i3, int i4) {
        InterfaceC0500v0 q3 = q(i4);
        if (!u(obj, i3, i4)) {
            return q3.h();
        }
        Object object = f4507o.getObject(obj, V(i4) & 1048575);
        if (t(object)) {
            return object;
        }
        G h3 = q3.h();
        if (object != null) {
            q3.e(h3, object);
        }
        return h3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    public final int G(Object obj, byte[] bArr, int i3, int i4, int i5, long j3, C0468f c0468f) {
        Unsafe unsafe = f4507o;
        Object p3 = p(i5);
        Object object = unsafe.getObject(obj, j3);
        this.f4519m.getClass();
        if (C0469f0.d(object)) {
            C0467e0 f3 = C0469f0.f();
            C0469f0.e(f3, object);
            unsafe.putObject(obj, j3, f3);
            object = f3;
        }
        C0463c0 a3 = C0469f0.a(p3);
        C0467e0 b3 = C0469f0.b(object);
        int L3 = A0.L(bArr, i3, c0468f);
        int i6 = c0468f.f4496a;
        if (i6 >= 0 && i6 <= i4 - L3) {
            int i7 = L3 + i6;
            Object obj2 = a3.f4491c;
            Object obj3 = "";
            Object obj4 = obj2;
            while (L3 < i7) {
                int i8 = L3 + 1;
                byte b4 = bArr[L3];
                if (b4 < 0) {
                    i8 = A0.K(b4, bArr, i8, c0468f);
                    b4 = c0468f.f4496a;
                }
                int i9 = b4 >>> 3;
                int i10 = b4 & 7;
                if (i9 != 1) {
                    if (i9 == 2) {
                        Y0 y02 = a3.f4490b;
                        if (i10 == y02.f4473b) {
                            L3 = m(bArr, i8, i4, y02, obj2.getClass(), c0468f);
                            obj4 = c0468f.f4498c;
                        }
                    }
                    L3 = A0.V(b4, bArr, i8, i4, c0468f);
                } else {
                    U0 u02 = a3.f4489a;
                    if (i10 == u02.f4473b) {
                        L3 = m(bArr, i8, i4, u02, null, c0468f);
                        obj3 = c0468f.f4498c;
                    } else {
                        L3 = A0.V(b4, bArr, i8, i4, c0468f);
                    }
                }
            }
            if (L3 == i7) {
                b3.put(obj3, obj4);
                return i7;
            }
            throw Q.g();
        }
        throw Q.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0308, code lost:
        if (r0 != r33) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x030a, code lost:
        r15 = r31;
        r13 = r32;
        r3 = r19;
        r11 = r34;
        r10 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0323, code lost:
        r6 = r19;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0355, code lost:
        if (r0 != r15) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0375, code lost:
        if (r0 != r15) goto L169;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int H(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.protobuf.C0468f r36) {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0477j0.H(java.lang.Object, byte[], int, int, int, com.google.protobuf.f):int");
    }

    public final int I(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j3, int i10, C0468f c0468f) {
        Unsafe unsafe = f4507o;
        long j4 = this.f4508a[i10 + 2] & 1048575;
        switch (i9) {
            case 51:
                if (i7 == 1) {
                    unsafe.putObject(obj, j3, Double.valueOf(A0.h(bArr, i3)));
                    int i11 = i3 + 8;
                    unsafe.putInt(obj, j4, i6);
                    return i11;
                }
                break;
            case 52:
                if (i7 == 5) {
                    unsafe.putObject(obj, j3, Float.valueOf(A0.n(bArr, i3)));
                    int i12 = i3 + 4;
                    unsafe.putInt(obj, j4, i6);
                    return i12;
                }
                break;
            case 53:
            case 54:
                if (i7 == 0) {
                    int N2 = A0.N(bArr, i3, c0468f);
                    unsafe.putObject(obj, j3, Long.valueOf(c0468f.f4497b));
                    unsafe.putInt(obj, j4, i6);
                    return N2;
                }
                break;
            case 55:
            case 62:
                if (i7 == 0) {
                    int L3 = A0.L(bArr, i3, c0468f);
                    unsafe.putObject(obj, j3, Integer.valueOf(c0468f.f4496a));
                    unsafe.putInt(obj, j4, i6);
                    return L3;
                }
                break;
            case 56:
            case 65:
                if (i7 == 1) {
                    unsafe.putObject(obj, j3, Long.valueOf(A0.l(bArr, i3)));
                    int i13 = i3 + 8;
                    unsafe.putInt(obj, j4, i6);
                    return i13;
                }
                break;
            case 57:
            case 64:
                if (i7 == 5) {
                    unsafe.putObject(obj, j3, Integer.valueOf(A0.j(bArr, i3)));
                    int i14 = i3 + 4;
                    unsafe.putInt(obj, j4, i6);
                    return i14;
                }
                break;
            case 58:
                if (i7 == 0) {
                    int N3 = A0.N(bArr, i3, c0468f);
                    unsafe.putObject(obj, j3, Boolean.valueOf(c0468f.f4497b != 0));
                    unsafe.putInt(obj, j4, i6);
                    return N3;
                }
                break;
            case 59:
                if (i7 == 2) {
                    int L4 = A0.L(bArr, i3, c0468f);
                    int i15 = c0468f.f4496a;
                    if (i15 == 0) {
                        unsafe.putObject(obj, j3, "");
                    } else if ((i8 & 536870912) != 0 && !T0.f(bArr, L4, L4 + i15)) {
                        throw Q.c();
                    } else {
                        unsafe.putObject(obj, j3, new String(bArr, L4, i15, O.f4433a));
                        L4 += i15;
                    }
                    unsafe.putInt(obj, j4, i6);
                    return L4;
                }
                break;
            case 60:
                if (i7 == 2) {
                    Object A3 = A(obj, i6, i10);
                    int T2 = A0.T(A3, q(i10), bArr, i3, i4, c0468f);
                    T(obj, i6, i10, A3);
                    return T2;
                }
                break;
            case 61:
                if (i7 == 2) {
                    int f3 = A0.f(bArr, i3, c0468f);
                    unsafe.putObject(obj, j3, c0468f.f4498c);
                    unsafe.putInt(obj, j4, i6);
                    return f3;
                }
                break;
            case 63:
                if (i7 == 0) {
                    int L5 = A0.L(bArr, i3, c0468f);
                    int i16 = c0468f.f4496a;
                    o(i10);
                    unsafe.putObject(obj, j3, Integer.valueOf(i16));
                    unsafe.putInt(obj, j4, i6);
                    return L5;
                }
                break;
            case 66:
                if (i7 == 0) {
                    int L6 = A0.L(bArr, i3, c0468f);
                    unsafe.putObject(obj, j3, Integer.valueOf(F2.a.c(c0468f.f4496a)));
                    unsafe.putInt(obj, j4, i6);
                    return L6;
                }
                break;
            case 67:
                if (i7 == 0) {
                    int N4 = A0.N(bArr, i3, c0468f);
                    unsafe.putObject(obj, j3, Long.valueOf(F2.a.d(c0468f.f4497b)));
                    unsafe.putInt(obj, j4, i6);
                    return N4;
                }
                break;
            case 68:
                if (i7 == 3) {
                    Object A4 = A(obj, i6, i10);
                    int S = A0.S(A4, q(i10), bArr, i3, i4, (i5 & (-8)) | 4, c0468f);
                    T(obj, i6, i10, A4);
                    return S;
                }
                break;
        }
        return i3;
    }

    public final int J(Object obj, byte[] bArr, int i3, int i4, int i5, int i6, int i7, long j3, int i8, long j4, C0468f c0468f) {
        int M;
        Unsafe unsafe = f4507o;
        AbstractC0460b abstractC0460b = (AbstractC0460b) ((N) unsafe.getObject(obj, j4));
        boolean g3 = abstractC0460b.g();
        N n3 = abstractC0460b;
        if (!g3) {
            int size = abstractC0460b.size();
            N c3 = abstractC0460b.c(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j4, c3);
            n3 = c3;
        }
        switch (i8) {
            case n1.H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
            case 35:
                if (i6 == 2) {
                    return A0.s(bArr, i3, n3, c0468f);
                }
                if (i6 == 1) {
                    return A0.i(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 19:
            case 36:
                if (i6 == 2) {
                    return A0.v(bArr, i3, n3, c0468f);
                }
                if (i6 == 5) {
                    return A0.o(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i6 == 2) {
                    return A0.z(bArr, i3, n3, c0468f);
                }
                if (i6 == 0) {
                    return A0.O(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i6 == 2) {
                    return A0.y(bArr, i3, n3, c0468f);
                }
                if (i6 == 0) {
                    return A0.M(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i6 == 2) {
                    return A0.u(bArr, i3, n3, c0468f);
                }
                if (i6 == 1) {
                    return A0.m(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i6 == 2) {
                    return A0.t(bArr, i3, n3, c0468f);
                }
                if (i6 == 5) {
                    return A0.k(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 25:
            case 42:
                if (i6 == 2) {
                    return A0.r(bArr, i3, n3, c0468f);
                }
                if (i6 == 0) {
                    return A0.e(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 26:
                if (i6 == 2) {
                    if ((j3 & 536870912) == 0) {
                        return A0.D(i5, bArr, i3, i4, n3, c0468f);
                    }
                    return A0.E(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 27:
                if (i6 == 2) {
                    return A0.q(q(i7), i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 28:
                if (i6 == 2) {
                    return A0.g(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 30:
            case 44:
                if (i6 == 2) {
                    M = A0.y(bArr, i3, n3, c0468f);
                } else if (i6 == 0) {
                    M = A0.M(i5, bArr, i3, i4, n3, c0468f);
                }
                o(i7);
                Class cls = AbstractC0502w0.f4583a;
                return M;
            case 33:
            case 47:
                if (i6 == 2) {
                    return A0.w(bArr, i3, n3, c0468f);
                }
                if (i6 == 0) {
                    return A0.A(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 34:
            case 48:
                if (i6 == 2) {
                    return A0.x(bArr, i3, n3, c0468f);
                }
                if (i6 == 0) {
                    return A0.B(i5, bArr, i3, i4, n3, c0468f);
                }
                break;
            case 49:
                if (i6 == 3) {
                    return A0.p(q(i7), i5, bArr, i3, i4, n3, c0468f);
                }
                break;
        }
        return i3;
    }

    public final void K(Object obj, long j3, C0490q c0490q, InterfaceC0500v0 interfaceC0500v0, C0503x c0503x) {
        int A3;
        List c3 = this.f4517k.c(obj, j3);
        int i3 = c0490q.f4556b;
        if ((i3 & 7) == 3) {
            do {
                G h3 = interfaceC0500v0.h();
                c0490q.b(h3, interfaceC0500v0, c0503x);
                interfaceC0500v0.j(h3);
                c3.add(h3);
                F2.a aVar = c0490q.f4555a;
                if (!aVar.g() && c0490q.d == 0) {
                    A3 = aVar.A();
                } else {
                    return;
                }
            } while (A3 == i3);
            c0490q.d = A3;
            return;
        }
        throw Q.d();
    }

    public final void L(Object obj, int i3, C0490q c0490q, InterfaceC0500v0 interfaceC0500v0, C0503x c0503x) {
        int A3;
        List c3 = this.f4517k.c(obj, i3 & 1048575);
        int i4 = c0490q.f4556b;
        if ((i4 & 7) == 2) {
            do {
                G h3 = interfaceC0500v0.h();
                c0490q.c(h3, interfaceC0500v0, c0503x);
                interfaceC0500v0.j(h3);
                c3.add(h3);
                F2.a aVar = c0490q.f4555a;
                if (!aVar.g() && c0490q.d == 0) {
                    A3 = aVar.A();
                } else {
                    return;
                }
            } while (A3 == i4);
            c0490q.d = A3;
            return;
        }
        throw Q.d();
    }

    public final void M(int i3, C0490q c0490q, Object obj) {
        boolean z3;
        if ((536870912 & i3) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            c0490q.w(2);
            Q0.s(obj, i3 & 1048575, c0490q.f4555a.z());
        } else if (this.f4512f) {
            c0490q.w(2);
            Q0.s(obj, i3 & 1048575, c0490q.f4555a.y());
        } else {
            Q0.s(obj, i3 & 1048575, c0490q.e());
        }
    }

    public final void N(int i3, C0490q c0490q, Object obj) {
        boolean z3;
        if ((536870912 & i3) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Y y3 = this.f4517k;
        if (z3) {
            c0490q.s(y3.c(obj, i3 & 1048575), true);
        } else {
            c0490q.s(y3.c(obj, i3 & 1048575), false);
        }
    }

    public final void P(int i3, Object obj) {
        int i4 = this.f4508a[i3 + 2];
        long j3 = 1048575 & i4;
        if (j3 == 1048575) {
            return;
        }
        Q0.q(obj, j3, (1 << (i4 >>> 20)) | Q0.f4440c.i(obj, j3));
    }

    public final void Q(Object obj, int i3, int i4) {
        Q0.q(obj, this.f4508a[i4 + 2] & 1048575, i3);
    }

    public final int R(int i3, int i4) {
        int[] iArr = this.f4508a;
        int length = (iArr.length / 3) - 1;
        while (i4 <= length) {
            int i5 = (length + i4) >>> 1;
            int i6 = i5 * 3;
            int i7 = iArr[i6];
            if (i3 == i7) {
                return i6;
            }
            if (i3 < i7) {
                length = i5 - 1;
            } else {
                i4 = i5 + 1;
            }
        }
        return -1;
    }

    public final void S(int i3, Object obj, Object obj2) {
        f4507o.putObject(obj, V(i3) & 1048575, obj2);
        P(i3, obj);
    }

    public final void T(Object obj, int i3, int i4, Object obj2) {
        f4507o.putObject(obj, V(i4) & 1048575, obj2);
        Q(obj, i3, i4);
    }

    public final int V(int i3) {
        return this.f4508a[i3 + 1];
    }

    public final void W(Object obj, C0461b0 c0461b0) {
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr = this.f4508a;
        int length = iArr.length;
        Unsafe unsafe = f4507o;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i10 < length) {
            int V2 = V(i10);
            int i11 = iArr[i10];
            int U2 = U(V2);
            if (U2 <= 17) {
                int i12 = iArr[i10 + 2];
                int i13 = i12 & i7;
                if (i13 != i8) {
                    if (i13 == i7) {
                        i9 = 0;
                    } else {
                        i9 = unsafe.getInt(obj, i13);
                    }
                    i8 = i13;
                }
                i3 = i8;
                i4 = i9;
                i5 = 1 << (i12 >>> 20);
            } else {
                i3 = i8;
                i4 = i9;
                i5 = 0;
            }
            long j3 = V2 & i7;
            switch (U2) {
                case 0:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.d(i11, Q0.f4440c.g(obj, j3));
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 1:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.h(Q0.f4440c.h(obj, j3), i11);
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 2:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.k(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 3:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.r(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 4:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.j(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 5:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.g(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 6:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.f(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 7:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.b(i11, Q0.f4440c.d(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 8:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof String) {
                            ((AbstractC0497u) c0461b0.f4486a).I0(i11, (String) object);
                        } else {
                            c0461b0.c(i11, (AbstractC0482m) object);
                        }
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.l(i11, unsafe.getObject(obj, j3), q(i10));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.c(i11, (AbstractC0482m) unsafe.getObject(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 11:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.q(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.e(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 13:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.m(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 14:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.n(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 15:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.o(i11, unsafe.getInt(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case 16:
                    i6 = i3;
                    if (s(obj, i10, i6, i4, i5)) {
                        c0461b0.p(i11, unsafe.getLong(obj, j3));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    i6 = i3;
                    if (s(obj, i10, i3, i4, i5)) {
                        c0461b0.i(i11, unsafe.getObject(obj, j3), q(i10));
                    } else {
                        continue;
                    }
                    i10 += 3;
                    i8 = i6;
                    i9 = i4;
                    i7 = 1048575;
                case n1.H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    AbstractC0502w0.E(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 19:
                    AbstractC0502w0.I(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 20:
                    AbstractC0502w0.L(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 21:
                    AbstractC0502w0.T(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 22:
                    AbstractC0502w0.K(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 23:
                    AbstractC0502w0.H(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 24:
                    AbstractC0502w0.G(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 25:
                    AbstractC0502w0.C(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 26:
                    AbstractC0502w0.R(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0);
                    break;
                case 27:
                    AbstractC0502w0.M(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, q(i10));
                    break;
                case 28:
                    AbstractC0502w0.D(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0);
                    break;
                case 29:
                    AbstractC0502w0.S(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 30:
                    AbstractC0502w0.F(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 31:
                    AbstractC0502w0.N(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 32:
                    AbstractC0502w0.O(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 33:
                    AbstractC0502w0.P(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 34:
                    AbstractC0502w0.Q(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, false);
                    break;
                case 35:
                    AbstractC0502w0.E(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 36:
                    AbstractC0502w0.I(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 37:
                    AbstractC0502w0.L(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 38:
                    AbstractC0502w0.T(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 39:
                    AbstractC0502w0.K(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 40:
                    AbstractC0502w0.H(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 41:
                    AbstractC0502w0.G(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 42:
                    AbstractC0502w0.C(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 43:
                    AbstractC0502w0.S(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 44:
                    AbstractC0502w0.F(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 45:
                    AbstractC0502w0.N(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 46:
                    AbstractC0502w0.O(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 47:
                    AbstractC0502w0.P(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 48:
                    AbstractC0502w0.Q(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, true);
                    break;
                case 49:
                    AbstractC0502w0.J(iArr[i10], (List) unsafe.getObject(obj, j3), c0461b0, q(i10));
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j3);
                    if (object2 != null) {
                        Object p3 = p(i10);
                        this.f4519m.getClass();
                        C0463c0 c0463c0 = ((C0465d0) p3).f4492a;
                        AbstractC0497u abstractC0497u = (AbstractC0497u) c0461b0.f4486a;
                        abstractC0497u.getClass();
                        for (Map.Entry entry : ((C0467e0) object2).entrySet()) {
                            abstractC0497u.K0(i11, 2);
                            abstractC0497u.M0(C0465d0.a(c0463c0, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            A.b(abstractC0497u, c0463c0.f4489a, 1, key);
                            A.b(abstractC0497u, c0463c0.f4490b, 2, value);
                        }
                        break;
                    }
                    break;
                case 51:
                    if (u(obj, i11, i10)) {
                        c0461b0.d(i11, ((Double) Q0.f4440c.k(obj, j3)).doubleValue());
                        break;
                    }
                    break;
                case 52:
                    if (u(obj, i11, i10)) {
                        c0461b0.h(((Float) Q0.f4440c.k(obj, j3)).floatValue(), i11);
                        break;
                    }
                    break;
                case 53:
                    if (u(obj, i11, i10)) {
                        c0461b0.k(i11, F(obj, j3));
                        break;
                    }
                    break;
                case 54:
                    if (u(obj, i11, i10)) {
                        c0461b0.r(i11, F(obj, j3));
                        break;
                    }
                    break;
                case 55:
                    if (u(obj, i11, i10)) {
                        c0461b0.j(i11, E(obj, j3));
                        break;
                    }
                    break;
                case 56:
                    if (u(obj, i11, i10)) {
                        c0461b0.g(i11, F(obj, j3));
                        break;
                    }
                    break;
                case 57:
                    if (u(obj, i11, i10)) {
                        c0461b0.f(i11, E(obj, j3));
                        break;
                    }
                    break;
                case 58:
                    if (u(obj, i11, i10)) {
                        c0461b0.b(i11, ((Boolean) Q0.f4440c.k(obj, j3)).booleanValue());
                        break;
                    }
                    break;
                case 59:
                    if (u(obj, i11, i10)) {
                        Object object3 = unsafe.getObject(obj, j3);
                        if (object3 instanceof String) {
                            ((AbstractC0497u) c0461b0.f4486a).I0(i11, (String) object3);
                            break;
                        } else {
                            c0461b0.c(i11, (AbstractC0482m) object3);
                            break;
                        }
                    }
                    break;
                case 60:
                    if (u(obj, i11, i10)) {
                        c0461b0.l(i11, unsafe.getObject(obj, j3), q(i10));
                        break;
                    }
                    break;
                case 61:
                    if (u(obj, i11, i10)) {
                        c0461b0.c(i11, (AbstractC0482m) unsafe.getObject(obj, j3));
                        break;
                    }
                    break;
                case 62:
                    if (u(obj, i11, i10)) {
                        c0461b0.q(i11, E(obj, j3));
                        break;
                    }
                    break;
                case 63:
                    if (u(obj, i11, i10)) {
                        c0461b0.e(i11, E(obj, j3));
                        break;
                    }
                    break;
                case 64:
                    if (u(obj, i11, i10)) {
                        c0461b0.m(i11, E(obj, j3));
                        break;
                    }
                    break;
                case 65:
                    if (u(obj, i11, i10)) {
                        c0461b0.n(i11, F(obj, j3));
                        break;
                    }
                    break;
                case 66:
                    if (u(obj, i11, i10)) {
                        c0461b0.o(i11, E(obj, j3));
                        break;
                    }
                    break;
                case 67:
                    if (u(obj, i11, i10)) {
                        c0461b0.p(i11, F(obj, j3));
                        break;
                    }
                    break;
                case 68:
                    if (u(obj, i11, i10)) {
                        c0461b0.i(i11, unsafe.getObject(obj, j3), q(i10));
                        break;
                    }
                    break;
            }
            i6 = i3;
            i10 += 3;
            i8 = i6;
            i9 = i4;
            i7 = 1048575;
        }
        this.f4518l.getClass();
        ((G) obj).unknownFields.e(c0461b0);
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final int a(G g3) {
        int i3;
        int i4;
        int i5;
        int a02;
        int n02;
        int i6;
        int p02;
        int r02;
        Unsafe unsafe = f4507o;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f4508a;
            if (i10 < iArr.length) {
                int V2 = V(i10);
                int U2 = U(V2);
                int i12 = iArr[i10];
                int i13 = iArr[i10 + 2];
                int i14 = i13 & i7;
                if (U2 <= 17) {
                    if (i14 != i8) {
                        if (i14 == i7) {
                            i9 = 0;
                        } else {
                            i9 = unsafe.getInt(g3, i14);
                        }
                        i8 = i14;
                    }
                    i3 = i8;
                    i4 = i9;
                    i5 = 1 << (i13 >>> 20);
                } else {
                    i3 = i8;
                    i4 = i9;
                    i5 = 0;
                }
                long j3 = V2 & i7;
                if (U2 >= B.f4406b.a()) {
                    B.f4407c.a();
                }
                switch (U2) {
                    case 0:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.a0(i12);
                            i11 += a02;
                            break;
                        }
                    case 1:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.e0(i12);
                            i11 += a02;
                            break;
                        }
                    case 2:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.i0(i12, unsafe.getLong(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 3:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.s0(i12, unsafe.getLong(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 4:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.g0(i12, unsafe.getInt(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 5:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.d0(i12);
                            i11 += a02;
                            break;
                        }
                    case 6:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.c0(i12);
                            i11 += a02;
                            break;
                        }
                    case 7:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.X(i12);
                            i11 += a02;
                            break;
                        }
                    case 8:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            Object object = unsafe.getObject(g3, j3);
                            if (object instanceof AbstractC0482m) {
                                n02 = AbstractC0497u.Y(i12, (AbstractC0482m) object);
                            } else {
                                n02 = AbstractC0497u.n0(i12, (String) object);
                            }
                            i11 = n02 + i11;
                            break;
                        }
                    case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0502w0.o(i12, unsafe.getObject(g3, j3), q(i10));
                            i11 += a02;
                            break;
                        }
                    case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.Y(i12, (AbstractC0482m) unsafe.getObject(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 11:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.q0(i12, unsafe.getInt(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.b0(i12, unsafe.getInt(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 13:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.j0(i12);
                            i11 += a02;
                            break;
                        }
                    case 14:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.k0(i12);
                            i11 += a02;
                            break;
                        }
                    case 15:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.l0(i12, unsafe.getInt(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 16:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.m0(i12, unsafe.getLong(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        if (!s(g3, i10, i3, i4, i5)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.f0(i12, (AbstractC0458a) unsafe.getObject(g3, j3), q(i10));
                            i11 += a02;
                            break;
                        }
                    case n1.H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        a02 = AbstractC0502w0.h(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 19:
                        a02 = AbstractC0502w0.f(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 20:
                        a02 = AbstractC0502w0.m(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 21:
                        a02 = AbstractC0502w0.x(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 22:
                        a02 = AbstractC0502w0.k(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 23:
                        a02 = AbstractC0502w0.h(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 24:
                        a02 = AbstractC0502w0.f(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 25:
                        a02 = AbstractC0502w0.a(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 26:
                        a02 = AbstractC0502w0.u(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 27:
                        a02 = AbstractC0502w0.p(i12, (List) unsafe.getObject(g3, j3), q(i10));
                        i11 += a02;
                        break;
                    case 28:
                        a02 = AbstractC0502w0.c(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 29:
                        a02 = AbstractC0502w0.v(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 30:
                        a02 = AbstractC0502w0.d(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 31:
                        a02 = AbstractC0502w0.f(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 32:
                        a02 = AbstractC0502w0.h(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 33:
                        a02 = AbstractC0502w0.q(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 34:
                        a02 = AbstractC0502w0.s(i12, (List) unsafe.getObject(g3, j3));
                        i11 += a02;
                        break;
                    case 35:
                        i6 = AbstractC0502w0.i((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 36:
                        i6 = AbstractC0502w0.g((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 37:
                        i6 = AbstractC0502w0.n((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 38:
                        i6 = AbstractC0502w0.y((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 39:
                        i6 = AbstractC0502w0.l((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 40:
                        i6 = AbstractC0502w0.i((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 41:
                        i6 = AbstractC0502w0.g((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 42:
                        i6 = AbstractC0502w0.b((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 43:
                        i6 = AbstractC0502w0.w((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 44:
                        i6 = AbstractC0502w0.e((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 45:
                        i6 = AbstractC0502w0.g((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 46:
                        i6 = AbstractC0502w0.i((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 47:
                        i6 = AbstractC0502w0.r((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 48:
                        i6 = AbstractC0502w0.t((List) unsafe.getObject(g3, j3));
                        if (i6 <= 0) {
                            break;
                        } else {
                            p02 = AbstractC0497u.p0(i12);
                            r02 = AbstractC0497u.r0(i6);
                            i11 += r02 + p02 + i6;
                            break;
                        }
                    case 49:
                        a02 = AbstractC0502w0.j(i12, (List) unsafe.getObject(g3, j3), q(i10));
                        i11 += a02;
                        break;
                    case 50:
                        Object object2 = unsafe.getObject(g3, j3);
                        Object p3 = p(i10);
                        this.f4519m.getClass();
                        a02 = C0469f0.c(i12, object2, p3);
                        i11 += a02;
                        break;
                    case 51:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.a0(i12);
                            i11 += a02;
                            break;
                        }
                    case 52:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.e0(i12);
                            i11 += a02;
                            break;
                        }
                    case 53:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.i0(i12, F(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 54:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.s0(i12, F(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 55:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.g0(i12, E(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 56:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.d0(i12);
                            i11 += a02;
                            break;
                        }
                    case 57:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.c0(i12);
                            i11 += a02;
                            break;
                        }
                    case 58:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.X(i12);
                            i11 += a02;
                            break;
                        }
                    case 59:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            Object object3 = unsafe.getObject(g3, j3);
                            if (object3 instanceof AbstractC0482m) {
                                n02 = AbstractC0497u.Y(i12, (AbstractC0482m) object3);
                            } else {
                                n02 = AbstractC0497u.n0(i12, (String) object3);
                            }
                            i11 = n02 + i11;
                            break;
                        }
                    case 60:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0502w0.o(i12, unsafe.getObject(g3, j3), q(i10));
                            i11 += a02;
                            break;
                        }
                    case 61:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.Y(i12, (AbstractC0482m) unsafe.getObject(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 62:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.q0(i12, E(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 63:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.b0(i12, E(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 64:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.j0(i12);
                            i11 += a02;
                            break;
                        }
                    case 65:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.k0(i12);
                            i11 += a02;
                            break;
                        }
                    case 66:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.l0(i12, E(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 67:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.m0(i12, F(g3, j3));
                            i11 += a02;
                            break;
                        }
                    case 68:
                        if (!u(g3, i12, i10)) {
                            break;
                        } else {
                            a02 = AbstractC0497u.f0(i12, (AbstractC0458a) unsafe.getObject(g3, j3), q(i10));
                            i11 += a02;
                            break;
                        }
                }
                i10 += 3;
                i8 = i3;
                i9 = i4;
                i7 = 1048575;
            } else {
                this.f4518l.getClass();
                return g3.unknownFields.b() + i11;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final boolean b(Object obj) {
        int i3;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.f4514h) {
            int i8 = this.f4513g[i7];
            int[] iArr = this.f4508a;
            int i9 = iArr[i8];
            int V2 = V(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = f4507o.getInt(obj, i11);
                }
                i4 = i6;
                i3 = i11;
            } else {
                i3 = i5;
                i4 = i6;
            }
            if ((268435456 & V2) != 0 && !s(obj, i8, i3, i4, i12)) {
                return false;
            }
            int U2 = U(V2);
            if (U2 != 9 && U2 != 17) {
                if (U2 != 27) {
                    if (U2 != 60 && U2 != 68) {
                        if (U2 != 49) {
                            if (U2 != 50) {
                                continue;
                            } else {
                                Object k3 = Q0.f4440c.k(obj, V2 & 1048575);
                                this.f4519m.getClass();
                                C0467e0 c0467e0 = (C0467e0) k3;
                                if (!c0467e0.isEmpty() && ((C0465d0) p(i8)).f4492a.f4490b.f4472a == Z0.MESSAGE) {
                                    InterfaceC0500v0 interfaceC0500v0 = null;
                                    for (Object obj2 : c0467e0.values()) {
                                        if (interfaceC0500v0 == null) {
                                            interfaceC0500v0 = C0491q0.f4558c.a(obj2.getClass());
                                        }
                                        if (!interfaceC0500v0.b(obj2)) {
                                            return false;
                                        }
                                    }
                                    continue;
                                }
                            }
                        }
                    } else if (u(obj, i9, i8)) {
                        if (!q(i8).b(Q0.f4440c.k(obj, V2 & 1048575))) {
                            return false;
                        }
                    } else {
                        continue;
                    }
                }
                List list = (List) Q0.f4440c.k(obj, V2 & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    InterfaceC0500v0 q3 = q(i8);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!q3.b(list.get(i13))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (s(obj, i8, i3, i4, i12)) {
                if (!q(i8).b(Q0.f4440c.k(obj, V2 & 1048575))) {
                    return false;
                }
            } else {
                continue;
            }
            i7++;
            i5 = i3;
            i6 = i4;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ec, code lost:
        if (java.lang.Double.doubleToLongBits(r5.g(r12, r7)) == java.lang.Double.doubleToLongBits(r5.g(r13, r7))) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
        if (com.google.protobuf.AbstractC0502w0.B(r9.k(r12, r7), r9.k(r13, r7)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
        if (com.google.protobuf.AbstractC0502w0.B(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009e, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b4, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f0, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0108, code lost:
        if (com.google.protobuf.AbstractC0502w0.B(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0120, code lost:
        if (com.google.protobuf.AbstractC0502w0.B(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0138, code lost:
        if (com.google.protobuf.AbstractC0502w0.B(r5.k(r12, r7), r5.k(r13, r7)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
        if (r5.d(r12, r7) == r5.d(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0160, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0176, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x018a, code lost:
        if (r5.i(r12, r7) == r5.i(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x019f, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b4, code lost:
        if (r5.j(r12, r7) == r5.j(r13, r7)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01cf, code lost:
        if (java.lang.Float.floatToIntBits(r5.h(r12, r7)) == java.lang.Float.floatToIntBits(r5.h(r13, r7))) goto L85;
     */
    @Override // com.google.protobuf.InterfaceC0500v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(com.google.protobuf.G r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0477j0.c(com.google.protobuf.G, java.lang.Object):boolean");
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void d(Object obj, C0461b0 c0461b0) {
        c0461b0.getClass();
        W(obj, c0461b0);
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void e(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        int i3 = 0;
        while (true) {
            int[] iArr = this.f4508a;
            if (i3 < iArr.length) {
                int V2 = V(i3);
                long j3 = 1048575 & V2;
                int i4 = iArr[i3];
                switch (U(V2)) {
                    case 0:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.o(obj, j3, Q0.f4440c.g(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 1:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.p(obj, j3, Q0.f4440c.h(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 2:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.r(obj, j3, Q0.f4440c.j(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 3:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.r(obj, j3, Q0.f4440c.j(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 4:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.q(obj, j3, Q0.f4440c.i(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 5:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.r(obj, j3, Q0.f4440c.j(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 6:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.q(obj, j3, Q0.f4440c.i(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 7:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.k(obj, j3, Q0.f4440c.d(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 8:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.s(obj, j3, Q0.f4440c.k(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        x(i3, obj, obj2);
                        break;
                    case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.s(obj, j3, Q0.f4440c.k(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 11:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.q(obj, j3, Q0.f4440c.i(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.q(obj, j3, Q0.f4440c.i(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 13:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.q(obj, j3, Q0.f4440c.i(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 14:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.r(obj, j3, Q0.f4440c.j(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 15:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.q(obj, j3, Q0.f4440c.i(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case 16:
                        if (!r(i3, obj2)) {
                            break;
                        } else {
                            Q0.r(obj, j3, Q0.f4440c.j(obj2, j3));
                            P(i3, obj);
                            break;
                        }
                    case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        x(i3, obj, obj2);
                        break;
                    case n1.H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.f4517k.b(obj, j3, obj2);
                        break;
                    case 50:
                        Class cls = AbstractC0502w0.f4583a;
                        P0 p02 = Q0.f4440c;
                        Object k3 = p02.k(obj, j3);
                        Object k4 = p02.k(obj2, j3);
                        this.f4519m.getClass();
                        Q0.s(obj, j3, C0469f0.e(k3, k4));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (!u(obj2, i4, i3)) {
                            break;
                        } else {
                            Q0.s(obj, j3, Q0.f4440c.k(obj2, j3));
                            Q(obj, i4, i3);
                            break;
                        }
                    case 60:
                        y(i3, obj, obj2);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (!u(obj2, i4, i3)) {
                            break;
                        } else {
                            Q0.s(obj, j3, Q0.f4440c.k(obj2, j3));
                            Q(obj, i4, i3);
                            break;
                        }
                    case 68:
                        y(i3, obj, obj2);
                        break;
                }
                i3 += 3;
            } else {
                AbstractC0502w0.A(this.f4518l, obj, obj2);
                return;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void f(Object obj, byte[] bArr, int i3, int i4, C0468f c0468f) {
        H(obj, bArr, i3, i4, 0, c0468f);
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void g(Object obj, C0490q c0490q, C0503x c0503x) {
        c0503x.getClass();
        l(obj);
        v(this.f4518l, obj, c0490q, c0503x);
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final G h() {
        this.f4516j.getClass();
        return ((G) this.f4511e).q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00df, code lost:
        if (r4 != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e1, code lost:
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e2, code lost:
        r3 = r8 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0216, code lost:
        if (r4 != false) goto L52;
     */
    @Override // com.google.protobuf.InterfaceC0500v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(com.google.protobuf.G r12) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0477j0.i(com.google.protobuf.G):int");
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void j(Object obj) {
        if (!t(obj)) {
            return;
        }
        if (obj instanceof G) {
            G g3 = (G) obj;
            g3.h();
            g3.g();
            g3.o();
        }
        int[] iArr = this.f4508a;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int V2 = V(i3);
            long j3 = 1048575 & V2;
            int U2 = U(V2);
            if (U2 != 9) {
                if (U2 != 60 && U2 != 68) {
                    switch (U2) {
                        case n1.H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.f4517k.a(obj, j3);
                            break;
                        case 50:
                            Unsafe unsafe = f4507o;
                            Object object = unsafe.getObject(obj, j3);
                            if (object != null) {
                                this.f4519m.getClass();
                                C0469f0.g(object);
                                unsafe.putObject(obj, j3, object);
                                break;
                            } else {
                                break;
                            }
                    }
                } else if (u(obj, iArr[i3], i3)) {
                    q(i3).j(f4507o.getObject(obj, j3));
                }
            }
            if (r(i3, obj)) {
                q(i3).j(f4507o.getObject(obj, j3));
            }
        }
        this.f4518l.getClass();
        I0.b(obj);
    }

    public final boolean k(G g3, Object obj, int i3) {
        if (r(i3, g3) == r(i3, obj)) {
            return true;
        }
        return false;
    }

    public final void n(int i3, Object obj, Object obj2) {
        int i4 = this.f4508a[i3];
        if (Q0.f4440c.k(obj, V(i3) & 1048575) == null) {
            return;
        }
        o(i3);
    }

    public final void o(int i3) {
        if (this.f4509b[((i3 / 3) * 2) + 1] == null) {
            return;
        }
        throw new ClassCastException();
    }

    public final Object p(int i3) {
        return this.f4509b[(i3 / 3) * 2];
    }

    public final InterfaceC0500v0 q(int i3) {
        int i4 = (i3 / 3) * 2;
        Object[] objArr = this.f4509b;
        InterfaceC0500v0 interfaceC0500v0 = (InterfaceC0500v0) objArr[i4];
        if (interfaceC0500v0 != null) {
            return interfaceC0500v0;
        }
        InterfaceC0500v0 a3 = C0491q0.f4558c.a((Class) objArr[i4 + 1]);
        objArr[i4] = a3;
        return a3;
    }

    public final boolean r(int i3, Object obj) {
        int i4 = this.f4508a[i3 + 2];
        long j3 = i4 & 1048575;
        if (j3 == 1048575) {
            int V2 = V(i3);
            long j4 = V2 & 1048575;
            switch (U(V2)) {
                case 0:
                    if (Double.doubleToRawLongBits(Q0.f4440c.g(obj, j4)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(Q0.f4440c.h(obj, j4)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (Q0.f4440c.j(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (Q0.f4440c.j(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (Q0.f4440c.i(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (Q0.f4440c.j(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (Q0.f4440c.i(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return Q0.f4440c.d(obj, j4);
                case 8:
                    Object k3 = Q0.f4440c.k(obj, j4);
                    if (k3 instanceof String) {
                        return !((String) k3).isEmpty();
                    }
                    if (k3 instanceof AbstractC0482m) {
                        return !AbstractC0482m.f4525b.equals(k3);
                    }
                    throw new IllegalArgumentException();
                case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    if (Q0.f4440c.k(obj, j4) == null) {
                        return false;
                    }
                    return true;
                case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    return !AbstractC0482m.f4525b.equals(Q0.f4440c.k(obj, j4));
                case 11:
                    if (Q0.f4440c.i(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    if (Q0.f4440c.i(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (Q0.f4440c.i(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (Q0.f4440c.j(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (Q0.f4440c.i(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (Q0.f4440c.j(obj, j4) == 0) {
                        return false;
                    }
                    return true;
                case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    if (Q0.f4440c.k(obj, j4) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i4 >>> 20)) & Q0.f4440c.i(obj, j3)) == 0) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean s(Object obj, int i3, int i4, int i5, int i6) {
        if (i4 == 1048575) {
            return r(i3, obj);
        }
        if ((i5 & i6) != 0) {
            return true;
        }
        return false;
    }

    public final boolean u(Object obj, int i3, int i4) {
        if (Q0.f4440c.i(obj, this.f4508a[i4 + 2] & 1048575) == i3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x069e A[Catch: all -> 0x06c2, TryCatch #0 {all -> 0x06c2, blocks: (B:49:0x00c5, B:122:0x0699, B:124:0x069e, B:125:0x06a3, B:50:0x00dc, B:51:0x00f7, B:52:0x0113, B:53:0x012f, B:54:0x014d, B:55:0x0168, B:56:0x017c, B:57:0x0196, B:58:0x01a2, B:59:0x01bd, B:60:0x01d9, B:61:0x01f5, B:62:0x0210, B:63:0x022b, B:64:0x0246, B:65:0x0262, B:66:0x027e, B:67:0x0293, B:69:0x02a9, B:70:0x02ae, B:71:0x02c0, B:72:0x02d2, B:73:0x02e4, B:74:0x02f6, B:75:0x030e, B:76:0x0320, B:77:0x0332, B:78:0x0344, B:79:0x0356, B:80:0x0368, B:81:0x037a, B:82:0x038c, B:83:0x039e, B:84:0x03b0, B:85:0x03c2, B:86:0x03d4, B:87:0x03e6, B:88:0x03f8, B:89:0x0410, B:90:0x0422, B:91:0x0434, B:92:0x044b, B:93:0x0455, B:94:0x0467, B:95:0x0479, B:96:0x048b, B:97:0x049d, B:98:0x04af, B:99:0x04c1, B:100:0x04d3, B:101:0x04e5, B:102:0x0500, B:103:0x0518, B:104:0x0530, B:105:0x0549, B:106:0x0562, B:107:0x057d, B:108:0x0595, B:109:0x05aa, B:110:0x05c5, B:111:0x05d2, B:112:0x05ea, B:113:0x0603, B:114:0x061c, B:115:0x0633, B:116:0x064a, B:117:0x0661, B:118:0x0679), top: B:145:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x06a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(com.google.protobuf.I0 r19, java.lang.Object r20, com.google.protobuf.C0490q r21, com.google.protobuf.C0503x r22) {
        /*
            Method dump skipped, instructions count: 1900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0477j0.v(com.google.protobuf.I0, java.lang.Object, com.google.protobuf.q, com.google.protobuf.x):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0098, code lost:
        r10.put(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
        r0.i(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(java.lang.Object r9, int r10, java.lang.Object r11, com.google.protobuf.C0503x r12, com.google.protobuf.C0490q r13) {
        /*
            r8 = this;
            int r10 = r8.V(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            com.google.protobuf.P0 r10 = com.google.protobuf.Q0.f4440c
            java.lang.Object r10 = r10.k(r9, r0)
            com.google.protobuf.f0 r2 = r8.f4519m
            if (r10 != 0) goto L20
            r2.getClass()
            com.google.protobuf.e0 r10 = com.google.protobuf.C0467e0.f4494b
            com.google.protobuf.e0 r10 = r10.c()
            com.google.protobuf.Q0.s(r9, r0, r10)
            goto L36
        L20:
            r2.getClass()
            boolean r3 = com.google.protobuf.C0469f0.d(r10)
            if (r3 == 0) goto L36
            com.google.protobuf.e0 r3 = com.google.protobuf.C0467e0.f4494b
            com.google.protobuf.e0 r3 = r3.c()
            com.google.protobuf.C0469f0.e(r3, r10)
            com.google.protobuf.Q0.s(r9, r0, r3)
            r10 = r3
        L36:
            r2.getClass()
            com.google.protobuf.e0 r10 = (com.google.protobuf.C0467e0) r10
            com.google.protobuf.d0 r11 = (com.google.protobuf.C0465d0) r11
            com.google.protobuf.c0 r9 = r11.f4492a
            r11 = 2
            r13.w(r11)
            F2.a r0 = r13.f4555a
            int r1 = r0.B()
            int r1 = r0.k(r1)
            java.lang.String r2 = ""
            java.lang.Object r3 = r9.f4491c
            r4 = r3
        L52:
            int r5 = r13.a()     // Catch: java.lang.Throwable -> L76
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L98
            boolean r6 = r0.g()     // Catch: java.lang.Throwable -> L76
            if (r6 == 0) goto L62
            goto L98
        L62:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L83
            if (r5 == r11) goto L78
            boolean r5 = r13.x()     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            if (r5 == 0) goto L70
            goto L52
        L70:
            com.google.protobuf.Q r5 = new com.google.protobuf.Q     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            throw r5     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
        L76:
            r9 = move-exception
            goto L9f
        L78:
            com.google.protobuf.Y0 r5 = r9.f4490b     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            java.lang.Class r6 = r3.getClass()     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            java.lang.Object r4 = r13.i(r5, r6, r12)     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            goto L52
        L83:
            com.google.protobuf.U0 r5 = r9.f4489a     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            r6 = 0
            java.lang.Object r2 = r13.i(r5, r6, r6)     // Catch: java.lang.Throwable -> L76 com.google.protobuf.P -> L8b
            goto L52
        L8b:
            boolean r5 = r13.x()     // Catch: java.lang.Throwable -> L76
            if (r5 == 0) goto L92
            goto L52
        L92:
            com.google.protobuf.Q r9 = new com.google.protobuf.Q     // Catch: java.lang.Throwable -> L76
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L76
            throw r9     // Catch: java.lang.Throwable -> L76
        L98:
            r10.put(r2, r4)     // Catch: java.lang.Throwable -> L76
            r0.i(r1)
            return
        L9f:
            r0.i(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C0477j0.w(java.lang.Object, int, java.lang.Object, com.google.protobuf.x, com.google.protobuf.q):void");
    }

    public final void x(int i3, Object obj, Object obj2) {
        if (!r(i3, obj2)) {
            return;
        }
        long V2 = V(i3) & 1048575;
        Unsafe unsafe = f4507o;
        Object object = unsafe.getObject(obj2, V2);
        if (object != null) {
            InterfaceC0500v0 q3 = q(i3);
            if (!r(i3, obj)) {
                if (!t(object)) {
                    unsafe.putObject(obj, V2, object);
                } else {
                    G h3 = q3.h();
                    q3.e(h3, object);
                    unsafe.putObject(obj, V2, h3);
                }
                P(i3, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, V2);
            if (!t(object2)) {
                G h4 = q3.h();
                q3.e(h4, object2);
                unsafe.putObject(obj, V2, h4);
                object2 = h4;
            }
            q3.e(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f4508a[i3] + " is present but null: " + obj2);
    }

    public final void y(int i3, Object obj, Object obj2) {
        int[] iArr;
        int i4 = this.f4508a[i3];
        if (!u(obj2, i4, i3)) {
            return;
        }
        long V2 = V(i3) & 1048575;
        Unsafe unsafe = f4507o;
        Object object = unsafe.getObject(obj2, V2);
        if (object != null) {
            InterfaceC0500v0 q3 = q(i3);
            if (!u(obj, i4, i3)) {
                if (!t(object)) {
                    unsafe.putObject(obj, V2, object);
                } else {
                    G h3 = q3.h();
                    q3.e(h3, object);
                    unsafe.putObject(obj, V2, h3);
                }
                Q(obj, i4, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, V2);
            if (!t(object2)) {
                G h4 = q3.h();
                q3.e(h4, object2);
                unsafe.putObject(obj, V2, h4);
                object2 = h4;
            }
            q3.e(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i3] + " is present but null: " + obj2);
    }

    public final Object z(int i3, Object obj) {
        InterfaceC0500v0 q3 = q(i3);
        long V2 = V(i3) & 1048575;
        if (!r(i3, obj)) {
            return q3.h();
        }
        Object object = f4507o.getObject(obj, V2);
        if (t(object)) {
            return object;
        }
        G h3 = q3.h();
        if (object != null) {
            q3.e(h3, object);
        }
        return h3;
    }
}
