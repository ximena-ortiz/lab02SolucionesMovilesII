package a2;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import x0.AbstractC0832d;
/* renamed from: a2.y1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0321y1 extends AbstractC0257d {

    /* renamed from: a  reason: collision with root package name */
    public int f3335a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3336b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f3337c;
    public int d = -1;

    public C0321y1(byte[] bArr, int i3, int i4) {
        boolean z3;
        boolean z4;
        if (i3 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.d("offset must be >= 0", z3);
        if (i4 >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0832d.d("length must be >= 0", z4);
        int i5 = i4 + i3;
        AbstractC0832d.d("offset + length exceeds array boundary", i5 <= bArr.length);
        this.f3337c = bArr;
        this.f3335a = i3;
        this.f3336b = i5;
    }

    @Override // a2.AbstractC0257d
    public final void d() {
        this.d = this.f3335a;
    }

    @Override // a2.AbstractC0257d
    public final AbstractC0257d f(int i3) {
        a(i3);
        int i4 = this.f3335a;
        this.f3335a = i4 + i3;
        return new C0321y1(this.f3337c, i4, i3);
    }

    @Override // a2.AbstractC0257d
    public final void g(OutputStream outputStream, int i3) {
        a(i3);
        outputStream.write(this.f3337c, this.f3335a, i3);
        this.f3335a += i3;
    }

    @Override // a2.AbstractC0257d
    public final void h(ByteBuffer byteBuffer) {
        AbstractC0832d.h(byteBuffer, "dest");
        int remaining = byteBuffer.remaining();
        a(remaining);
        byteBuffer.put(this.f3337c, this.f3335a, remaining);
        this.f3335a += remaining;
    }

    @Override // a2.AbstractC0257d
    public final void i(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.f3337c, this.f3335a, bArr, i3, i4);
        this.f3335a += i4;
    }

    @Override // a2.AbstractC0257d
    public final int j() {
        a(1);
        int i3 = this.f3335a;
        this.f3335a = i3 + 1;
        return this.f3337c[i3] & 255;
    }

    @Override // a2.AbstractC0257d
    public final int k() {
        return this.f3336b - this.f3335a;
    }

    @Override // a2.AbstractC0257d
    public final void l() {
        int i3 = this.d;
        if (i3 != -1) {
            this.f3335a = i3;
            return;
        }
        throw new InvalidMarkException();
    }

    @Override // a2.AbstractC0257d
    public final void m(int i3) {
        a(i3);
        this.f3335a += i3;
    }
}
