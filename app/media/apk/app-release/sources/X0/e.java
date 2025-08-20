package X0;

import java.math.RoundingMode;
import java.util.Arrays;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final byte[][] f2244c = {new byte[]{0, 0}, new byte[]{Byte.MIN_VALUE, 0}, new byte[]{-64, 0}, new byte[]{-32, 0}, new byte[]{-16, 0}, new byte[]{-8, 0}, new byte[]{-4, 0}, new byte[]{-2, 0}, new byte[]{-1, 0}, new byte[]{-1, Byte.MIN_VALUE}, new byte[]{-1, -64}};

    /* renamed from: a  reason: collision with root package name */
    public byte[] f2245a;

    /* renamed from: b  reason: collision with root package name */
    public int f2246b;

    public final void a(int i3) {
        int i4 = i3 + this.f2246b;
        byte[] bArr = this.f2245a;
        if (i4 <= bArr.length) {
            return;
        }
        int length = bArr.length * 2;
        if (length >= i4) {
            i4 = length;
        }
        this.f2245a = Arrays.copyOf(bArr, i4);
    }

    public final void b(byte b3) {
        if (b3 == 0) {
            d((byte) 0);
            d((byte) -1);
        } else if (b3 == -1) {
            d((byte) -1);
            d((byte) 0);
        } else {
            d(b3);
        }
    }

    public final void c(byte b3) {
        if (b3 == 0) {
            e((byte) 0);
            e((byte) -1);
        } else if (b3 == -1) {
            e((byte) -1);
            e((byte) 0);
        } else {
            e(b3);
        }
    }

    public final void d(byte b3) {
        a(1);
        byte[] bArr = this.f2245a;
        int i3 = this.f2246b;
        this.f2246b = i3 + 1;
        bArr[i3] = b3;
    }

    public final void e(byte b3) {
        a(1);
        byte[] bArr = this.f2245a;
        int i3 = this.f2246b;
        this.f2246b = i3 + 1;
        bArr[i3] = (byte) (~b3);
    }

    public final void f(long j3) {
        long j4;
        byte b3;
        int i3;
        int i4 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if (i4 < 0) {
            j4 = ~j3;
        } else {
            j4 = j3;
        }
        int i5 = (j4 > 64L ? 1 : (j4 == 64L ? 0 : -1));
        byte[][] bArr = f2244c;
        if (i5 < 0) {
            a(1);
            byte[] bArr2 = this.f2245a;
            int i6 = this.f2246b;
            this.f2246b = i6 + 1;
            bArr2[i6] = (byte) (j3 ^ bArr[1][0]);
            return;
        }
        if (j4 < 0) {
            j4 = ~j4;
        }
        int r3 = AbstractC0832d.r(65 - Long.numberOfLeadingZeros(j4), 7, RoundingMode.UP);
        a(r3);
        if (r3 >= 2) {
            if (i4 < 0) {
                b3 = -1;
            } else {
                b3 = 0;
            }
            int i7 = this.f2246b;
            if (r3 == 10) {
                i3 = 2 + i7;
                byte[] bArr3 = this.f2245a;
                bArr3[i7] = b3;
                bArr3[i7 + 1] = b3;
            } else if (r3 == 9) {
                i3 = i7 + 1;
                this.f2245a[i7] = b3;
            } else {
                i3 = i7;
            }
            for (int i8 = (r3 - 1) + i7; i8 >= i3; i8--) {
                this.f2245a[i8] = (byte) (255 & j3);
                j3 >>= 8;
            }
            byte[] bArr4 = this.f2245a;
            int i9 = this.f2246b;
            byte b4 = bArr4[i9];
            byte[] bArr5 = bArr[r3];
            bArr4[i9] = (byte) (b4 ^ bArr5[0]);
            int i10 = i9 + 1;
            bArr4[i10] = (byte) (bArr5[1] ^ bArr4[i10]);
            this.f2246b = i9 + r3;
            return;
        }
        throw new AssertionError(String.format("Invalid length (%d) returned by signedNumLength", Integer.valueOf(r3)));
    }
}
