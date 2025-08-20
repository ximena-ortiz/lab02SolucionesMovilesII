package G0;

import a.AbstractC0221a;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f610a;

    /* renamed from: b  reason: collision with root package name */
    public final char[] f611b;

    /* renamed from: c  reason: collision with root package name */
    public final int f612c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final int f613e;

    /* renamed from: f  reason: collision with root package name */
    public final int f614f;

    /* renamed from: g  reason: collision with root package name */
    public final byte[] f615g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean[] f616h;

    public a(String str, char[] cArr) {
        boolean z3;
        boolean z4;
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i3 = 0; i3 < cArr.length; i3++) {
            char c3 = cArr[i3];
            if (c3 < 128) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                if (bArr[c3] == -1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    bArr[c3] = (byte) i3;
                } else {
                    throw new IllegalArgumentException(AbstractC0221a.q("Duplicate character: %s", Character.valueOf(c3)));
                }
            } else {
                throw new IllegalArgumentException(AbstractC0221a.q("Non-ASCII character: %s", Character.valueOf(c3)));
            }
        }
        this.f610a = str;
        this.f611b = cArr;
        try {
            int v3 = AbstractC0832d.v(cArr.length, RoundingMode.UNNECESSARY);
            this.d = v3;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(v3);
            int i4 = 1 << (3 - numberOfTrailingZeros);
            this.f613e = i4;
            this.f614f = v3 >> numberOfTrailingZeros;
            this.f612c = cArr.length - 1;
            this.f615g = bArr;
            boolean[] zArr = new boolean[i4];
            for (int i5 = 0; i5 < this.f614f; i5++) {
                zArr[AbstractC0832d.q(i5 * 8, this.d, RoundingMode.CEILING)] = true;
            }
            this.f616h = zArr;
        } catch (ArithmeticException e3) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e3);
        }
    }

    public final int a(char c3) {
        if (c3 <= 127) {
            byte b3 = this.f615g[c3];
            if (b3 == -1) {
                if (c3 > ' ' && c3 != 127) {
                    throw new IOException("Unrecognized character: " + c3);
                }
                throw new IOException("Unrecognized character: 0x" + Integer.toHexString(c3));
            }
            return b3;
        }
        throw new IOException("Unrecognized character: 0x" + Integer.toHexString(c3));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            aVar.getClass();
            return Arrays.equals(this.f611b, aVar.f611b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f611b) + 1237;
    }

    public final String toString() {
        return this.f610a;
    }
}
