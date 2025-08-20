package G0;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public class e {

    /* renamed from: c  reason: collision with root package name */
    public static final c f617c = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");

    /* renamed from: a  reason: collision with root package name */
    public final a f618a;

    /* renamed from: b  reason: collision with root package name */
    public final Character f619b;

    static {
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public e(a aVar, Character ch) {
        boolean z3;
        aVar.getClass();
        this.f618a = aVar;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = aVar.f615g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z3 = false;
                AbstractC0832d.c(ch, "Padding character %s was already in alphabet", z3);
                this.f619b = ch;
            }
        }
        z3 = true;
        AbstractC0832d.c(ch, "Padding character %s was already in alphabet", z3);
        this.f619b = ch;
    }

    public final byte[] a(String str) {
        try {
            CharSequence f3 = f(str);
            int length = (int) (((this.f618a.d * f3.length()) + 7) / 8);
            byte[] bArr = new byte[length];
            int b3 = b(bArr, f3);
            if (b3 != length) {
                byte[] bArr2 = new byte[b3];
                System.arraycopy(bArr, 0, bArr2, 0, b3);
                return bArr2;
            }
            return bArr;
        } catch (d e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public int b(byte[] bArr, CharSequence charSequence) {
        int i3;
        int i4;
        CharSequence f3 = f(charSequence);
        int length = f3.length();
        a aVar = this.f618a;
        if (aVar.f616h[length % aVar.f613e]) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < f3.length()) {
                long j3 = 0;
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    i3 = aVar.d;
                    i4 = aVar.f613e;
                    if (i7 >= i4) {
                        break;
                    }
                    j3 <<= i3;
                    if (i5 + i7 < f3.length()) {
                        j3 |= aVar.a(f3.charAt(i8 + i5));
                        i8++;
                    }
                    i7++;
                }
                int i9 = aVar.f614f;
                int i10 = (i9 * 8) - (i8 * i3);
                int i11 = (i9 - 1) * 8;
                while (i11 >= i10) {
                    bArr[i6] = (byte) ((j3 >>> i11) & 255);
                    i11 -= 8;
                    i6++;
                }
                i5 += i4;
            }
            return i6;
        }
        throw new IOException("Invalid input length " + f3.length());
    }

    public final String c(byte[] bArr) {
        int length = bArr.length;
        AbstractC0832d.j(0, length, bArr.length);
        a aVar = this.f618a;
        StringBuilder sb = new StringBuilder(AbstractC0832d.q(length, aVar.f614f, RoundingMode.CEILING) * aVar.f613e);
        try {
            e(sb, bArr, length);
            return sb.toString();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public final void d(StringBuilder sb, byte[] bArr, int i3, int i4) {
        boolean z3;
        AbstractC0832d.j(i3, i3 + i4, bArr.length);
        a aVar = this.f618a;
        int i5 = 0;
        if (i4 <= aVar.f614f) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.e(z3);
        long j3 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            j3 = (j3 | (bArr[i3 + i6] & 255)) << 8;
        }
        int i7 = aVar.d;
        int i8 = ((i4 + 1) * 8) - i7;
        while (i5 < i4 * 8) {
            sb.append(aVar.f611b[((int) (j3 >>> (i8 - i5))) & aVar.f612c]);
            i5 += i7;
        }
        Character ch = this.f619b;
        if (ch != null) {
            while (i5 < aVar.f614f * 8) {
                sb.append(ch.charValue());
                i5 += i7;
            }
        }
    }

    public void e(StringBuilder sb, byte[] bArr, int i3) {
        int i4 = 0;
        AbstractC0832d.j(0, i3, bArr.length);
        while (i4 < i3) {
            a aVar = this.f618a;
            d(sb, bArr, i4, Math.min(aVar.f614f, i3 - i4));
            i4 += aVar.f614f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!this.f618a.equals(eVar.f618a) || !Objects.equals(this.f619b, eVar.f619b)) {
            return false;
        }
        return true;
    }

    public final CharSequence f(CharSequence charSequence) {
        Character ch = this.f619b;
        if (ch == null) {
            return charSequence;
        }
        char charValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == charValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final int hashCode() {
        return this.f618a.hashCode() ^ Objects.hashCode(this.f619b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        a aVar = this.f618a;
        sb.append(aVar);
        if (8 % aVar.d != 0) {
            Character ch = this.f619b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public e(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }
}
