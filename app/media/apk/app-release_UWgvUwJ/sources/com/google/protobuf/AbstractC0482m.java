package com.google.protobuf;

import C1.AbstractC0046i;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
/* renamed from: com.google.protobuf.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0482m implements Iterable, Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final C0480l f4525b = new C0480l(O.f4434b);

    /* renamed from: c  reason: collision with root package name */
    public static final C0476j f4526c;

    /* renamed from: a  reason: collision with root package name */
    public int f4527a = 0;

    static {
        C0476j c0476j;
        if (AbstractC0462c.a()) {
            c0476j = new C0476j(1);
        } else {
            c0476j = new C0476j(0);
        }
        f4526c = c0476j;
    }

    public static AbstractC0482m g(Iterator it, int i3) {
        AbstractC0482m abstractC0482m;
        if (i3 >= 1) {
            if (i3 == 1) {
                return (AbstractC0482m) it.next();
            }
            int i4 = i3 >>> 1;
            AbstractC0482m g3 = g(it, i4);
            AbstractC0482m g4 = g(it, i3 - i4);
            if (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - g3.size() >= g4.size()) {
                if (g4.size() == 0) {
                    return g3;
                }
                if (g3.size() != 0) {
                    int size = g4.size() + g3.size();
                    if (size < 128) {
                        int size2 = g3.size();
                        int size3 = g4.size();
                        int i5 = size2 + size3;
                        byte[] bArr = new byte[i5];
                        j(0, size2, g3.size());
                        j(0, size2, i5);
                        if (size2 > 0) {
                            g3.l(0, bArr, 0, size2);
                        }
                        j(0, size3, g4.size());
                        j(size2, i5, i5);
                        if (size3 > 0) {
                            g4.l(0, bArr, size2, size3);
                        }
                        return new C0480l(bArr);
                    }
                    if (g3 instanceof C0498u0) {
                        C0498u0 c0498u0 = (C0498u0) g3;
                        AbstractC0482m abstractC0482m2 = c0498u0.f4579f;
                        int size4 = g4.size() + abstractC0482m2.size();
                        AbstractC0482m abstractC0482m3 = c0498u0.f4578e;
                        if (size4 < 128) {
                            int size5 = abstractC0482m2.size();
                            int size6 = g4.size();
                            int i6 = size5 + size6;
                            byte[] bArr2 = new byte[i6];
                            j(0, size5, abstractC0482m2.size());
                            j(0, size5, i6);
                            if (size5 > 0) {
                                abstractC0482m2.l(0, bArr2, 0, size5);
                            }
                            j(0, size6, g4.size());
                            j(size5, i6, i6);
                            if (size6 > 0) {
                                g4.l(0, bArr2, size5, size6);
                            }
                            abstractC0482m = new C0498u0(abstractC0482m3, new C0480l(bArr2));
                            return abstractC0482m;
                        } else if (abstractC0482m3.m() > abstractC0482m2.m()) {
                            if (c0498u0.f4581j > g4.m()) {
                                return new C0498u0(abstractC0482m3, new C0498u0(abstractC0482m2, g4));
                            }
                        }
                    }
                    if (size >= C0498u0.x(Math.max(g3.m(), g4.m()) + 1)) {
                        abstractC0482m = new C0498u0(g3, g4);
                    } else {
                        C0461b0 c0461b0 = new C0461b0(2);
                        c0461b0.a(g3);
                        c0461b0.a(g4);
                        ArrayDeque arrayDeque = (ArrayDeque) c0461b0.f4486a;
                        abstractC0482m = (AbstractC0482m) arrayDeque.pop();
                        while (!arrayDeque.isEmpty()) {
                            abstractC0482m = new C0498u0((AbstractC0482m) arrayDeque.pop(), abstractC0482m);
                        }
                    }
                    return abstractC0482m;
                }
                return g4;
            }
            throw new IllegalArgumentException("ByteString would be too long: " + g3.size() + "+" + g4.size());
        }
        throw new IllegalArgumentException(W0.z.e("length (", i3, ") must be >= 1"));
    }

    public static void i(int i3, int i4) {
        if (((i4 - (i3 + 1)) | i3) < 0) {
            if (i3 < 0) {
                throw new ArrayIndexOutOfBoundsException(y.V.d(i3, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC0046i.d("Index > length: ", i3, i4, ", "));
        }
    }

    public static int j(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) < 0) {
            if (i3 >= 0) {
                if (i4 < i3) {
                    throw new IndexOutOfBoundsException(AbstractC0046i.d("Beginning index larger than ending index: ", i3, i4, ", "));
                }
                throw new IndexOutOfBoundsException(AbstractC0046i.d("End index: ", i4, i5, " >= "));
            }
            throw new IndexOutOfBoundsException(W0.z.e("Beginning index: ", i3, " < 0"));
        }
        return i6;
    }

    public static C0480l k(byte[] bArr, int i3, int i4) {
        byte[] copyOfRange;
        j(i3, i3 + i4, bArr.length);
        switch (f4526c.f4505a) {
            case 0:
                copyOfRange = Arrays.copyOfRange(bArr, i3, i4 + i3);
                break;
            default:
                copyOfRange = new byte[i4];
                System.arraycopy(bArr, i3, copyOfRange, 0, i4);
                break;
        }
        return new C0480l(copyOfRange);
    }

    public abstract boolean equals(Object obj);

    public abstract ByteBuffer f();

    public abstract byte h(int i3);

    public final int hashCode() {
        int i3 = this.f4527a;
        if (i3 == 0) {
            int size = size();
            i3 = r(size, 0, size);
            if (i3 == 0) {
                i3 = 1;
            }
            this.f4527a = i3;
        }
        return i3;
    }

    public final boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    public abstract void l(int i3, byte[] bArr, int i4, int i5);

    public abstract int m();

    public abstract byte n(int i3);

    public abstract boolean o();

    public abstract boolean p();

    public abstract F2.a q();

    public abstract int r(int i3, int i4, int i5);

    public abstract int s(int i3, int i4, int i5);

    public abstract int size();

    public abstract AbstractC0482m t(int i3, int i4);

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = A0.Q(this);
        } else {
            str = A0.Q(t(0, 47)) + "...";
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return W0.z.h(sb, str, "\">");
    }

    public final byte[] u() {
        int size = size();
        if (size == 0) {
            return O.f4434b;
        }
        byte[] bArr = new byte[size];
        l(0, bArr, 0, size);
        return bArr;
    }

    public abstract String v(Charset charset);

    public abstract void w(AbstractC0497u abstractC0497u);
}
