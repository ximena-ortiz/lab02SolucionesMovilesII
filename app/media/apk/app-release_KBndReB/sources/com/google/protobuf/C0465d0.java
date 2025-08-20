package com.google.protobuf;
/* renamed from: com.google.protobuf.d0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0465d0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0463c0 f4492a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4493b;

    public C0465d0(U0 u02, Y0 y02, Object obj) {
        this.f4492a = new C0463c0(u02, y02, obj);
        this.f4493b = obj;
    }

    public static int a(C0463c0 c0463c0, Object obj, Object obj2) {
        int t02;
        int c3;
        int r02;
        int c4;
        int r03;
        int i3 = 1;
        int i4 = A.f4401c;
        int p02 = AbstractC0497u.p0(1);
        V0 v02 = Y0.d;
        U0 u02 = c0463c0.f4489a;
        if (u02 == v02) {
            p02 *= 2;
        }
        switch (u02.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                t02 = 8;
                break;
            case 1:
                ((Float) obj).getClass();
                t02 = 4;
                break;
            case 2:
                t02 = AbstractC0497u.t0(((Long) obj).longValue());
                break;
            case 3:
                t02 = AbstractC0497u.t0(((Long) obj).longValue());
                break;
            case 4:
                t02 = AbstractC0497u.h0(((Integer) obj).intValue());
                break;
            case 5:
                ((Long) obj).getClass();
                t02 = 8;
                break;
            case 6:
                ((Integer) obj).getClass();
                t02 = 4;
                break;
            case 7:
                ((Boolean) obj).getClass();
                t02 = 1;
                break;
            case 8:
                if (obj instanceof AbstractC0482m) {
                    t02 = AbstractC0497u.Z((AbstractC0482m) obj);
                    break;
                } else {
                    t02 = AbstractC0497u.o0((String) obj);
                    break;
                }
            case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                t02 = ((G) ((AbstractC0458a) obj)).c(null);
                break;
            case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                c3 = ((G) ((AbstractC0458a) obj)).c(null);
                r02 = AbstractC0497u.r0(c3);
                t02 = c3 + r02;
                break;
            case 11:
                if (obj instanceof AbstractC0482m) {
                    t02 = AbstractC0497u.Z((AbstractC0482m) obj);
                    break;
                } else {
                    c3 = ((byte[]) obj).length;
                    r02 = AbstractC0497u.r0(c3);
                    t02 = c3 + r02;
                    break;
                }
            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                t02 = AbstractC0497u.r0(((Integer) obj).intValue());
                break;
            case 13:
                if (obj instanceof L) {
                    t02 = AbstractC0497u.h0(((L) obj).a());
                    break;
                } else {
                    t02 = AbstractC0497u.h0(((Integer) obj).intValue());
                    break;
                }
            case 14:
                ((Integer) obj).getClass();
                t02 = 4;
                break;
            case 15:
                ((Long) obj).getClass();
                t02 = 8;
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                t02 = AbstractC0497u.r0((intValue >> 31) ^ (intValue << 1));
                break;
            case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long longValue = ((Long) obj).longValue();
                t02 = AbstractC0497u.t0((longValue >> 63) ^ (longValue << 1));
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        int i5 = t02 + p02;
        int p03 = AbstractC0497u.p0(2);
        Y0 y02 = c0463c0.f4490b;
        if (y02 == v02) {
            p03 *= 2;
        }
        switch (y02.ordinal()) {
            case 0:
                ((Double) obj2).getClass();
                i3 = 8;
                break;
            case 1:
                ((Float) obj2).getClass();
                i3 = 4;
                break;
            case 2:
                i3 = AbstractC0497u.t0(((Long) obj2).longValue());
                break;
            case 3:
                i3 = AbstractC0497u.t0(((Long) obj2).longValue());
                break;
            case 4:
                i3 = AbstractC0497u.h0(((Integer) obj2).intValue());
                break;
            case 5:
                ((Long) obj2).getClass();
                i3 = 8;
                break;
            case 6:
                ((Integer) obj2).getClass();
                i3 = 4;
                break;
            case 7:
                ((Boolean) obj2).getClass();
                break;
            case 8:
                if (obj2 instanceof AbstractC0482m) {
                    i3 = AbstractC0497u.Z((AbstractC0482m) obj2);
                    break;
                } else {
                    i3 = AbstractC0497u.o0((String) obj2);
                    break;
                }
            case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                i3 = ((G) ((AbstractC0458a) obj2)).c(null);
                break;
            case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                c4 = ((G) ((AbstractC0458a) obj2)).c(null);
                r03 = AbstractC0497u.r0(c4);
                i3 = r03 + c4;
                break;
            case 11:
                if (obj2 instanceof AbstractC0482m) {
                    i3 = AbstractC0497u.Z((AbstractC0482m) obj2);
                    break;
                } else {
                    c4 = ((byte[]) obj2).length;
                    r03 = AbstractC0497u.r0(c4);
                    i3 = r03 + c4;
                    break;
                }
            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                i3 = AbstractC0497u.r0(((Integer) obj2).intValue());
                break;
            case 13:
                if (obj2 instanceof L) {
                    i3 = AbstractC0497u.h0(((L) obj2).a());
                    break;
                } else {
                    i3 = AbstractC0497u.h0(((Integer) obj2).intValue());
                    break;
                }
            case 14:
                ((Integer) obj2).getClass();
                i3 = 4;
                break;
            case 15:
                ((Long) obj2).getClass();
                i3 = 8;
                break;
            case 16:
                int intValue2 = ((Integer) obj2).intValue();
                i3 = AbstractC0497u.r0((intValue2 >> 31) ^ (intValue2 << 1));
                break;
            case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long longValue2 = ((Long) obj2).longValue();
                i3 = AbstractC0497u.t0((longValue2 >> 63) ^ (longValue2 << 1));
                break;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return i3 + p03 + i5;
    }
}
