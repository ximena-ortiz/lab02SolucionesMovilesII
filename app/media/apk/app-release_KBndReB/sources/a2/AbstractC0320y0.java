package a2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;
import o1.C0696a;
import x0.AbstractC0832d;
/* renamed from: a2.y0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0320y0 {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f3334a = Logger.getLogger(AbstractC0320y0.class.getName());

    public static Object a(C0696a c0696a) {
        boolean z3;
        boolean z4;
        String k3;
        String k4;
        String str;
        char c3;
        double d;
        AbstractC0832d.l("unexpected end of JSON", c0696a.g());
        int g3 = y.V.g(c0696a.m());
        boolean z5 = true;
        if (g3 != 0) {
            if (g3 != 2) {
                char[] cArr = c0696a.f5540b;
                if (g3 != 5) {
                    if (g3 != 6) {
                        if (g3 != 7) {
                            if (g3 == 8) {
                                int i3 = c0696a.f5544i;
                                if (i3 == 0) {
                                    i3 = c0696a.d();
                                }
                                if (i3 == 7) {
                                    c0696a.f5544i = 0;
                                    int[] iArr = c0696a.f5551p;
                                    int i4 = c0696a.f5549n - 1;
                                    iArr[i4] = iArr[i4] + 1;
                                    return null;
                                }
                                throw new IllegalStateException("Expected null but was " + W0.z.s(c0696a.m()) + c0696a.i());
                            }
                            throw new IllegalStateException("Bad token: " + c0696a.f());
                        }
                        int i5 = c0696a.f5544i;
                        if (i5 == 0) {
                            i5 = c0696a.d();
                        }
                        if (i5 == 5) {
                            c0696a.f5544i = 0;
                            int[] iArr2 = c0696a.f5551p;
                            int i6 = c0696a.f5549n - 1;
                            iArr2[i6] = iArr2[i6] + 1;
                        } else if (i5 == 6) {
                            c0696a.f5544i = 0;
                            int[] iArr3 = c0696a.f5551p;
                            int i7 = c0696a.f5549n - 1;
                            iArr3[i7] = iArr3[i7] + 1;
                            z5 = false;
                        } else {
                            throw new IllegalStateException("Expected a boolean but was " + W0.z.s(c0696a.m()) + c0696a.i());
                        }
                        return Boolean.valueOf(z5);
                    }
                    int i8 = c0696a.f5544i;
                    if (i8 == 0) {
                        i8 = c0696a.d();
                    }
                    if (i8 == 15) {
                        c0696a.f5544i = 0;
                        int[] iArr4 = c0696a.f5551p;
                        int i9 = c0696a.f5549n - 1;
                        iArr4[i9] = iArr4[i9] + 1;
                        d = c0696a.f5545j;
                    } else {
                        if (i8 == 16) {
                            c0696a.f5547l = new String(cArr, c0696a.f5541c, c0696a.f5546k);
                            c0696a.f5541c += c0696a.f5546k;
                        } else if (i8 != 8 && i8 != 9) {
                            if (i8 == 10) {
                                c0696a.f5547l = c0696a.l();
                            } else if (i8 != 11) {
                                throw new IllegalStateException("Expected a double but was " + W0.z.s(c0696a.m()) + c0696a.i());
                            }
                        } else {
                            if (i8 == 8) {
                                c3 = '\'';
                            } else {
                                c3 = '\"';
                            }
                            c0696a.f5547l = c0696a.k(c3);
                        }
                        c0696a.f5544i = 11;
                        double parseDouble = Double.parseDouble(c0696a.f5547l);
                        if (!Double.isNaN(parseDouble) && !Double.isInfinite(parseDouble)) {
                            c0696a.f5547l = null;
                            c0696a.f5544i = 0;
                            int[] iArr5 = c0696a.f5551p;
                            int i10 = c0696a.f5549n - 1;
                            iArr5[i10] = iArr5[i10] + 1;
                            d = parseDouble;
                        } else {
                            throw new IOException("JSON forbids NaN and infinities: " + parseDouble + c0696a.i());
                        }
                    }
                    return Double.valueOf(d);
                }
                int i11 = c0696a.f5544i;
                if (i11 == 0) {
                    i11 = c0696a.d();
                }
                if (i11 == 10) {
                    str = c0696a.l();
                } else if (i11 == 8) {
                    str = c0696a.k('\'');
                } else if (i11 == 9) {
                    str = c0696a.k('\"');
                } else if (i11 == 11) {
                    str = c0696a.f5547l;
                    c0696a.f5547l = null;
                } else if (i11 == 15) {
                    str = Long.toString(c0696a.f5545j);
                } else if (i11 == 16) {
                    str = new String(cArr, c0696a.f5541c, c0696a.f5546k);
                    c0696a.f5541c += c0696a.f5546k;
                } else {
                    throw new IllegalStateException("Expected a string but was " + W0.z.s(c0696a.m()) + c0696a.i());
                }
                c0696a.f5544i = 0;
                int[] iArr6 = c0696a.f5551p;
                int i12 = c0696a.f5549n - 1;
                iArr6[i12] = iArr6[i12] + 1;
                return str;
            }
            int i13 = c0696a.f5544i;
            if (i13 == 0) {
                i13 = c0696a.d();
            }
            if (i13 == 1) {
                c0696a.n(3);
                c0696a.f5544i = 0;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (c0696a.g()) {
                    int i14 = c0696a.f5544i;
                    if (i14 == 0) {
                        i14 = c0696a.d();
                    }
                    if (i14 == 14) {
                        k4 = c0696a.l();
                    } else if (i14 == 12) {
                        k4 = c0696a.k('\'');
                    } else if (i14 == 13) {
                        k3 = c0696a.k('\"');
                        c0696a.f5544i = 0;
                        c0696a.f5550o[c0696a.f5549n - 1] = k3;
                        linkedHashMap.put(k3, a(c0696a));
                    } else {
                        throw new IllegalStateException("Expected a name but was " + W0.z.s(c0696a.m()) + c0696a.i());
                    }
                    k3 = k4;
                    c0696a.f5544i = 0;
                    c0696a.f5550o[c0696a.f5549n - 1] = k3;
                    linkedHashMap.put(k3, a(c0696a));
                }
                if (c0696a.m() == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AbstractC0832d.l("Bad token: " + c0696a.f(), z4);
                int i15 = c0696a.f5544i;
                if (i15 == 0) {
                    i15 = c0696a.d();
                }
                if (i15 == 2) {
                    int i16 = c0696a.f5549n;
                    int i17 = i16 - 1;
                    c0696a.f5549n = i17;
                    c0696a.f5550o[i17] = null;
                    int[] iArr7 = c0696a.f5551p;
                    int i18 = i16 - 2;
                    iArr7[i18] = iArr7[i18] + 1;
                    c0696a.f5544i = 0;
                    return Collections.unmodifiableMap(linkedHashMap);
                }
                throw new IllegalStateException("Expected END_OBJECT but was " + W0.z.s(c0696a.m()) + c0696a.i());
            }
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + W0.z.s(c0696a.m()) + c0696a.i());
        }
        int i19 = c0696a.f5544i;
        if (i19 == 0) {
            i19 = c0696a.d();
        }
        if (i19 == 3) {
            c0696a.n(1);
            c0696a.f5551p[c0696a.f5549n - 1] = 0;
            c0696a.f5544i = 0;
            ArrayList arrayList = new ArrayList();
            while (c0696a.g()) {
                arrayList.add(a(c0696a));
            }
            if (c0696a.m() == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0832d.l("Bad token: " + c0696a.f(), z3);
            int i20 = c0696a.f5544i;
            if (i20 == 0) {
                i20 = c0696a.d();
            }
            if (i20 == 4) {
                int i21 = c0696a.f5549n;
                c0696a.f5549n = i21 - 1;
                int[] iArr8 = c0696a.f5551p;
                int i22 = i21 - 2;
                iArr8[i22] = iArr8[i22] + 1;
                c0696a.f5544i = 0;
                return Collections.unmodifiableList(arrayList);
            }
            throw new IllegalStateException("Expected END_ARRAY but was " + W0.z.s(c0696a.m()) + c0696a.i());
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + W0.z.s(c0696a.m()) + c0696a.i());
    }
}
