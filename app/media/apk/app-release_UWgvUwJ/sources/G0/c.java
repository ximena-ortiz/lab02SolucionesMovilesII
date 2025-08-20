package G0;

import java.io.IOException;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class c extends e {
    public c(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }

    @Override // G0.e
    public final int b(byte[] bArr, CharSequence charSequence) {
        CharSequence f3 = f(charSequence);
        int length = f3.length();
        a aVar = this.f618a;
        if (aVar.f616h[length % aVar.f613e]) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < f3.length()) {
                int i5 = i3 + 2;
                int a3 = (aVar.a(f3.charAt(i3 + 1)) << 12) | (aVar.a(f3.charAt(i3)) << 18);
                int i6 = i4 + 1;
                bArr[i4] = (byte) (a3 >>> 16);
                if (i5 < f3.length()) {
                    int i7 = i3 + 3;
                    int a4 = a3 | (aVar.a(f3.charAt(i5)) << 6);
                    int i8 = i4 + 2;
                    bArr[i6] = (byte) ((a4 >>> 8) & 255);
                    if (i7 < f3.length()) {
                        i3 += 4;
                        i4 += 3;
                        bArr[i8] = (byte) ((a4 | aVar.a(f3.charAt(i7))) & 255);
                    } else {
                        i4 = i8;
                        i3 = i7;
                    }
                } else {
                    i4 = i6;
                    i3 = i5;
                }
            }
            return i4;
        }
        throw new IOException("Invalid input length " + f3.length());
    }

    @Override // G0.e
    public final void e(StringBuilder sb, byte[] bArr, int i3) {
        int i4 = 0;
        AbstractC0832d.j(0, i3, bArr.length);
        for (int i5 = i3; i5 >= 3; i5 -= 3) {
            int i6 = i4 + 2;
            int i7 = (bArr[i4 + 1] & 255) << 8;
            i4 += 3;
            int i8 = i7 | ((bArr[i4] & 255) << 16) | (bArr[i6] & 255);
            a aVar = this.f618a;
            sb.append(aVar.f611b[i8 >>> 18]);
            char[] cArr = aVar.f611b;
            sb.append(cArr[(i8 >>> 12) & 63]);
            sb.append(cArr[(i8 >>> 6) & 63]);
            sb.append(cArr[i8 & 63]);
        }
        if (i4 < i3) {
            d(sb, bArr, i4, i3 - i4);
        }
    }

    public c(a aVar, Character ch) {
        super(aVar, ch);
        AbstractC0832d.e(aVar.f611b.length == 64);
    }
}
