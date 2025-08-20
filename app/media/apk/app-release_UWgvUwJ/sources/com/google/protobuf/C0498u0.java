package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* renamed from: com.google.protobuf.u0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0498u0 extends AbstractC0482m {

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f4577k = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, com.google.android.gms.common.api.f.API_PRIORITY_OTHER};
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final AbstractC0482m f4578e;

    /* renamed from: f  reason: collision with root package name */
    public final AbstractC0482m f4579f;

    /* renamed from: i  reason: collision with root package name */
    public final int f4580i;

    /* renamed from: j  reason: collision with root package name */
    public final int f4581j;

    public C0498u0(AbstractC0482m abstractC0482m, AbstractC0482m abstractC0482m2) {
        this.f4578e = abstractC0482m;
        this.f4579f = abstractC0482m2;
        int size = abstractC0482m.size();
        this.f4580i = size;
        this.d = abstractC0482m2.size() + size;
        this.f4581j = Math.max(abstractC0482m.m(), abstractC0482m2.m()) + 1;
    }

    public static int x(int i3) {
        if (i3 >= 47) {
            return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        }
        return f4577k[i3];
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final boolean equals(Object obj) {
        boolean x3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0482m)) {
            return false;
        }
        AbstractC0482m abstractC0482m = (AbstractC0482m) obj;
        int size = abstractC0482m.size();
        int i3 = this.d;
        if (i3 != size) {
            return false;
        }
        if (i3 == 0) {
            return true;
        }
        int i4 = this.f4527a;
        int i5 = abstractC0482m.f4527a;
        if (i4 != 0 && i5 != 0 && i4 != i5) {
            return false;
        }
        T0.a0 a0Var = new T0.a0(this);
        C0480l a3 = a0Var.a();
        T0.a0 a0Var2 = new T0.a0(abstractC0482m);
        C0480l a4 = a0Var2.a();
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int size2 = a3.size() - i6;
            int size3 = a4.size() - i7;
            int min = Math.min(size2, size3);
            if (i6 == 0) {
                x3 = a3.x(a4, i7, min);
            } else {
                x3 = a4.x(a3, i6, min);
            }
            if (!x3) {
                return false;
            }
            i8 += min;
            if (i8 >= i3) {
                if (i8 == i3) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == size2) {
                a3 = a0Var.a();
                i6 = 0;
            } else {
                i6 += min;
            }
            if (min == size3) {
                a4 = a0Var2.a();
                i7 = 0;
            } else {
                i7 += min;
            }
        }
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final ByteBuffer f() {
        return ByteBuffer.wrap(u()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final byte h(int i3) {
        AbstractC0482m.i(i3, this.d);
        return n(i3);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0496t0(this);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final void l(int i3, byte[] bArr, int i4, int i5) {
        int i6 = i3 + i5;
        AbstractC0482m abstractC0482m = this.f4578e;
        int i7 = this.f4580i;
        if (i6 <= i7) {
            abstractC0482m.l(i3, bArr, i4, i5);
            return;
        }
        AbstractC0482m abstractC0482m2 = this.f4579f;
        if (i3 >= i7) {
            abstractC0482m2.l(i3 - i7, bArr, i4, i5);
            return;
        }
        int i8 = i7 - i3;
        abstractC0482m.l(i3, bArr, i4, i8);
        abstractC0482m2.l(0, bArr, i4 + i8, i5 - i8);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final int m() {
        return this.f4581j;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final byte n(int i3) {
        int i4 = this.f4580i;
        if (i3 < i4) {
            return this.f4578e.n(i3);
        }
        return this.f4579f.n(i3 - i4);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final boolean o() {
        if (this.d >= x(this.f4581j)) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final boolean p() {
        int s2 = this.f4578e.s(0, 0, this.f4580i);
        AbstractC0482m abstractC0482m = this.f4579f;
        if (abstractC0482m.s(s2, 0, abstractC0482m.size()) != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.protobuf.S, java.io.InputStream] */
    @Override // com.google.protobuf.AbstractC0482m
    public final F2.a q() {
        boolean z3;
        C0480l c0480l;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f4581j);
        arrayDeque.push(this);
        AbstractC0482m abstractC0482m = this.f4578e;
        while (abstractC0482m instanceof C0498u0) {
            C0498u0 c0498u0 = (C0498u0) abstractC0482m;
            arrayDeque.push(c0498u0);
            abstractC0482m = c0498u0.f4578e;
        }
        C0480l c0480l2 = (C0480l) abstractC0482m;
        while (true) {
            if (c0480l2 != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                if (c0480l2 != null) {
                    while (true) {
                        if (arrayDeque.isEmpty()) {
                            c0480l = null;
                            break;
                        }
                        AbstractC0482m abstractC0482m2 = ((C0498u0) arrayDeque.pop()).f4579f;
                        while (abstractC0482m2 instanceof C0498u0) {
                            C0498u0 c0498u02 = (C0498u0) abstractC0482m2;
                            arrayDeque.push(c0498u02);
                            abstractC0482m2 = c0498u02.f4578e;
                        }
                        c0480l = (C0480l) abstractC0482m2;
                        if (!c0480l.isEmpty()) {
                            break;
                        }
                    }
                    arrayList.add(c0480l2.f());
                    c0480l2 = c0480l;
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                Iterator it = arrayList.iterator();
                boolean z4 = false;
                int i3 = 0;
                while (it.hasNext()) {
                    ByteBuffer byteBuffer = (ByteBuffer) it.next();
                    i3 += byteBuffer.remaining();
                    if (byteBuffer.hasArray()) {
                        z4 |= true;
                    } else if (byteBuffer.isDirect()) {
                        z4 |= true;
                    } else {
                        z4 |= true;
                    }
                }
                if (z4) {
                    return new C0486o(i3, arrayList);
                }
                ?? inputStream = new InputStream();
                inputStream.f4446a = arrayList.iterator();
                inputStream.f4448c = 0;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ByteBuffer byteBuffer2 = (ByteBuffer) it2.next();
                    inputStream.f4448c++;
                }
                inputStream.d = -1;
                if (!inputStream.a()) {
                    inputStream.f4447b = O.f4435c;
                    inputStream.d = 0;
                    inputStream.f4449e = 0;
                    inputStream.f4453k = 0L;
                }
                return new C0488p(inputStream);
            }
        }
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final int r(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        AbstractC0482m abstractC0482m = this.f4578e;
        int i7 = this.f4580i;
        if (i6 <= i7) {
            return abstractC0482m.r(i3, i4, i5);
        }
        AbstractC0482m abstractC0482m2 = this.f4579f;
        if (i4 >= i7) {
            return abstractC0482m2.r(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return abstractC0482m2.r(abstractC0482m.r(i3, i4, i8), 0, i5 - i8);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final int s(int i3, int i4, int i5) {
        int i6 = i4 + i5;
        AbstractC0482m abstractC0482m = this.f4578e;
        int i7 = this.f4580i;
        if (i6 <= i7) {
            return abstractC0482m.s(i3, i4, i5);
        }
        AbstractC0482m abstractC0482m2 = this.f4579f;
        if (i4 >= i7) {
            return abstractC0482m2.s(i3, i4 - i7, i5);
        }
        int i8 = i7 - i4;
        return abstractC0482m2.s(abstractC0482m.s(i3, i4, i8), 0, i5 - i8);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final int size() {
        return this.d;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final AbstractC0482m t(int i3, int i4) {
        int i5 = this.d;
        int j3 = AbstractC0482m.j(i3, i4, i5);
        if (j3 == 0) {
            return AbstractC0482m.f4525b;
        }
        if (j3 == i5) {
            return this;
        }
        AbstractC0482m abstractC0482m = this.f4578e;
        int i6 = this.f4580i;
        if (i4 <= i6) {
            return abstractC0482m.t(i3, i4);
        }
        AbstractC0482m abstractC0482m2 = this.f4579f;
        if (i3 >= i6) {
            return abstractC0482m2.t(i3 - i6, i4 - i6);
        }
        return new C0498u0(abstractC0482m.t(i3, abstractC0482m.size()), abstractC0482m2.t(0, i4 - i6));
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final String v(Charset charset) {
        return new String(u(), charset);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final void w(AbstractC0497u abstractC0497u) {
        this.f4578e.w(abstractC0497u);
        this.f4579f.w(abstractC0497u);
    }
}
