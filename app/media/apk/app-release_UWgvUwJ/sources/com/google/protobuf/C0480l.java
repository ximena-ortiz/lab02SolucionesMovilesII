package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
/* renamed from: com.google.protobuf.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0480l extends AbstractC0482m {
    public final byte[] d;

    public C0480l(byte[] bArr) {
        bArr.getClass();
        this.d = bArr;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0482m) || size() != ((AbstractC0482m) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof C0480l) {
            C0480l c0480l = (C0480l) obj;
            int i3 = this.f4527a;
            int i4 = c0480l.f4527a;
            if (i3 != 0 && i4 != 0 && i3 != i4) {
                return false;
            }
            return x(c0480l, 0, size());
        }
        return obj.equals(this);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final ByteBuffer f() {
        return ByteBuffer.wrap(this.d, y(), size()).asReadOnlyBuffer();
    }

    @Override // com.google.protobuf.AbstractC0482m
    public byte h(int i3) {
        return this.d[i3];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0472h(this);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public void l(int i3, byte[] bArr, int i4, int i5) {
        System.arraycopy(this.d, i3, bArr, i4, i5);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final int m() {
        return 0;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public byte n(int i3) {
        return this.d[i3];
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final boolean o() {
        return true;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final boolean p() {
        int y3 = y();
        if (T0.f4464a.U(0, this.d, y3, size() + y3) != 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final F2.a q() {
        return F2.a.h(this.d, y(), size(), true);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final int r(int i3, int i4, int i5) {
        int y3 = y() + i4;
        Charset charset = O.f4433a;
        for (int i6 = y3; i6 < y3 + i5; i6++) {
            i3 = (i3 * 31) + this.d[i6];
        }
        return i3;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final int s(int i3, int i4, int i5) {
        int y3 = y() + i4;
        return T0.f4464a.U(i3, this.d, y3, i5 + y3);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public int size() {
        return this.d.length;
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final AbstractC0482m t(int i3, int i4) {
        int j3 = AbstractC0482m.j(i3, i4, size());
        if (j3 == 0) {
            return AbstractC0482m.f4525b;
        }
        return new C0478k(this.d, y() + i3, j3);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final String v(Charset charset) {
        return new String(this.d, y(), size(), charset);
    }

    @Override // com.google.protobuf.AbstractC0482m
    public final void w(AbstractC0497u abstractC0497u) {
        abstractC0497u.W(this.d, y(), size());
    }

    public final boolean x(C0480l c0480l, int i3, int i4) {
        if (i4 <= c0480l.size()) {
            int i5 = i3 + i4;
            if (i5 <= c0480l.size()) {
                if (c0480l instanceof C0480l) {
                    int y3 = y() + i4;
                    int y4 = y();
                    int y5 = c0480l.y() + i3;
                    while (y4 < y3) {
                        if (this.d[y4] != c0480l.d[y5]) {
                            return false;
                        }
                        y4++;
                        y5++;
                    }
                    return true;
                }
                return c0480l.t(i3, i5).equals(t(0, i4));
            }
            throw new IllegalArgumentException("Ran off end of other: " + i3 + ", " + i4 + ", " + c0480l.size());
        }
        throw new IllegalArgumentException("Length too large: " + i4 + size());
    }

    public int y() {
        return 0;
    }
}
