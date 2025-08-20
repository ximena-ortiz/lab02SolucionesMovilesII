package com.google.protobuf;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
/* loaded from: classes.dex */
public final class A {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f4401c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final C0504x0 f4402a = new C0504x0(16);

    /* renamed from: b  reason: collision with root package name */
    public boolean f4403b;

    static {
        new A(0);
    }

    public A() {
    }

    public static void b(AbstractC0497u abstractC0497u, Y0 y02, int i3, Object obj) {
        if (y02 == Y0.d) {
            abstractC0497u.K0(i3, 3);
            ((AbstractC0458a) obj).e(abstractC0497u);
            abstractC0497u.K0(i3, 4);
            return;
        }
        abstractC0497u.K0(i3, y02.f4473b);
        switch (y02.ordinal()) {
            case 0:
                abstractC0497u.D0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                return;
            case 1:
                abstractC0497u.B0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                return;
            case 2:
                abstractC0497u.O0(((Long) obj).longValue());
                return;
            case 3:
                abstractC0497u.O0(((Long) obj).longValue());
                return;
            case 4:
                abstractC0497u.F0(((Integer) obj).intValue());
                return;
            case 5:
                abstractC0497u.D0(((Long) obj).longValue());
                return;
            case 6:
                abstractC0497u.B0(((Integer) obj).intValue());
                return;
            case 7:
                abstractC0497u.v0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                return;
            case 8:
                if (obj instanceof AbstractC0482m) {
                    abstractC0497u.z0((AbstractC0482m) obj);
                    return;
                } else {
                    abstractC0497u.J0((String) obj);
                    return;
                }
            case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                ((AbstractC0458a) obj).e(abstractC0497u);
                return;
            case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                abstractC0497u.H0((AbstractC0458a) obj);
                return;
            case 11:
                if (obj instanceof AbstractC0482m) {
                    abstractC0497u.z0((AbstractC0482m) obj);
                    return;
                }
                byte[] bArr = (byte[]) obj;
                abstractC0497u.x0(bArr, bArr.length);
                return;
            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                abstractC0497u.M0(((Integer) obj).intValue());
                return;
            case 13:
                if (obj instanceof L) {
                    abstractC0497u.F0(((L) obj).a());
                    return;
                } else {
                    abstractC0497u.F0(((Integer) obj).intValue());
                    return;
                }
            case 14:
                abstractC0497u.B0(((Integer) obj).intValue());
                return;
            case 15:
                abstractC0497u.D0(((Long) obj).longValue());
                return;
            case 16:
                int intValue = ((Integer) obj).intValue();
                abstractC0497u.M0((intValue >> 31) ^ (intValue << 1));
                return;
            case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long longValue = ((Long) obj).longValue();
                abstractC0497u.O0((longValue >> 63) ^ (longValue << 1));
                return;
            default:
                return;
        }
    }

    public final void a() {
        C0504x0 c0504x0;
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.f4403b) {
            return;
        }
        int i3 = 0;
        while (true) {
            c0504x0 = this.f4402a;
            if (i3 >= c0504x0.f4590b.size()) {
                break;
            }
            Map.Entry c3 = c0504x0.c(i3);
            if (c3.getValue() instanceof G) {
                G g3 = (G) c3.getValue();
                g3.getClass();
                C0491q0 c0491q0 = C0491q0.f4558c;
                c0491q0.getClass();
                c0491q0.a(g3.getClass()).j(g3);
                g3.o();
            }
            i3++;
        }
        if (!c0504x0.d) {
            if (c0504x0.f4590b.size() <= 0) {
                Iterator it = c0504x0.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    throw new ClassCastException();
                }
            } else {
                c0504x0.c(0).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c0504x0.d) {
            if (c0504x0.f4591c.isEmpty()) {
                unmodifiableMap = Collections.emptyMap();
            } else {
                unmodifiableMap = Collections.unmodifiableMap(c0504x0.f4591c);
            }
            c0504x0.f4591c = unmodifiableMap;
            if (c0504x0.f4593f.isEmpty()) {
                unmodifiableMap2 = Collections.emptyMap();
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(c0504x0.f4593f);
            }
            c0504x0.f4593f = unmodifiableMap2;
            c0504x0.d = true;
        }
        this.f4403b = true;
    }

    public final Object clone() {
        A a3 = new A();
        C0504x0 c0504x0 = this.f4402a;
        if (c0504x0.f4590b.size() <= 0) {
            Iterator it = c0504x0.d().iterator();
            if (!it.hasNext()) {
                return a3;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() == null) {
                entry.getValue();
                throw null;
            }
            throw new ClassCastException();
        }
        Map.Entry c3 = c0504x0.c(0);
        if (c3.getKey() == null) {
            c3.getValue();
            throw null;
        }
        throw new ClassCastException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        return this.f4402a.equals(((A) obj).f4402a);
    }

    public final int hashCode() {
        return this.f4402a.hashCode();
    }

    public A(int i3) {
        a();
        a();
    }
}
