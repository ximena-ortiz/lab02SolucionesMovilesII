package G0;

import java.io.IOException;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class b extends e {
    public final char[] d;

    public b(a aVar) {
        super(aVar, (Character) null);
        boolean z3;
        this.d = new char[512];
        char[] cArr = aVar.f611b;
        if (cArr.length == 16) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.e(z3);
        for (int i3 = 0; i3 < 256; i3++) {
            char[] cArr2 = this.d;
            cArr2[i3] = cArr[i3 >>> 4];
            cArr2[i3 | 256] = cArr[i3 & 15];
        }
    }

    @Override // G0.e
    public final int b(byte[] bArr, CharSequence charSequence) {
        if (charSequence.length() % 2 != 1) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < charSequence.length()) {
                char charAt = charSequence.charAt(i3);
                a aVar = this.f618a;
                bArr[i4] = (byte) ((aVar.a(charAt) << 4) | aVar.a(charSequence.charAt(i3 + 1)));
                i3 += 2;
                i4++;
            }
            return i4;
        }
        throw new IOException("Invalid input length " + charSequence.length());
    }

    @Override // G0.e
    public final void e(StringBuilder sb, byte[] bArr, int i3) {
        AbstractC0832d.j(0, i3, bArr.length);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = bArr[i4] & 255;
            char[] cArr = this.d;
            sb.append(cArr[i5]);
            sb.append(cArr[i5 | 256]);
        }
    }
}
