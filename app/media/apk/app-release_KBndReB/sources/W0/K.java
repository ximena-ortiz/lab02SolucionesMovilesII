package W0;

import a2.C0263f;
import c1.AbstractC0384b;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.HashSet;
/* loaded from: classes.dex */
public final class K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1817a;

    /* renamed from: b  reason: collision with root package name */
    public int f1818b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1819c;
    public Object d;

    public static K a(String str) {
        int i3;
        String str2;
        boolean startsWith = str.startsWith("HTTP/1.");
        c2.k kVar = c2.k.HTTP_1_0;
        if (startsWith) {
            i3 = 9;
            if (str.length() >= 9 && str.charAt(8) == ' ') {
                int charAt = str.charAt(7) - '0';
                if (charAt != 0) {
                    if (charAt == 1) {
                        kVar = c2.k.HTTP_1_1;
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                }
            } else {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        } else if (str.startsWith("ICY ")) {
            i3 = 4;
        } else {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        int i4 = i3 + 3;
        if (str.length() >= i4) {
            try {
                int parseInt = Integer.parseInt(str.substring(i3, i4));
                if (str.length() > i4) {
                    if (str.charAt(i4) == ' ') {
                        str2 = str.substring(i3 + 4);
                    } else {
                        throw new ProtocolException("Unexpected status line: ".concat(str));
                    }
                } else {
                    str2 = "";
                }
                return new K(kVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
        }
        throw new ProtocolException("Unexpected status line: ".concat(str));
    }

    public F.f b() {
        return new F.f(this, Z0.j.f2652c, false);
    }

    public String toString() {
        String str;
        switch (this.f1817a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                if (((c2.k) this.f1819c) == c2.k.HTTP_1_0) {
                    str = "HTTP/1.0";
                } else {
                    str = "HTTP/1.1";
                }
                sb.append(str);
                sb.append(' ');
                sb.append(this.f1818b);
                String str2 = (String) this.d;
                if (str2 != null) {
                    sb.append(' ');
                    sb.append(str2);
                }
                return sb.toString();
            case 3:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) this.f1819c);
                sb2.append("://");
                int i3 = -1;
                if (((String) this.d).indexOf(58) != -1) {
                    sb2.append('[');
                    sb2.append((String) this.d);
                    sb2.append(']');
                } else {
                    sb2.append((String) this.d);
                }
                int i4 = this.f1818b;
                if (i4 == -1) {
                    String str3 = (String) this.f1819c;
                    if (str3.equals("http")) {
                        i4 = 80;
                    } else if (str3.equals("https")) {
                        i4 = 443;
                    } else {
                        i4 = -1;
                    }
                }
                String str4 = (String) this.f1819c;
                if (str4.equals("http")) {
                    i3 = 80;
                } else if (str4.equals("https")) {
                    i3 = 443;
                }
                if (i4 != i3) {
                    sb2.append(':');
                    sb2.append(i4);
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public K(c2.k kVar, int i3, String str) {
        this.f1817a = 2;
        this.f1819c = kVar;
        this.f1818b = i3;
        this.d = str;
    }

    public K(AbstractC0384b abstractC0384b, C0263f c0263f) {
        this.f1817a = 1;
        this.d = abstractC0384b;
        this.f1818b = 0;
        this.f1819c = c0263f;
    }

    public K(int i3) {
        this.f1817a = 0;
        this.f1818b = i3;
        this.f1819c = new HashSet();
        this.d = new ArrayList();
    }

    public K(int[] iArr, float[] fArr, int i3) {
        this.f1817a = 4;
        if (iArr.length == fArr.length) {
            if (iArr.length != 0) {
                for (int i4 = 1; i4 < fArr.length; i4++) {
                    if (fArr[i4] <= fArr[i4 - 1]) {
                        throw new IllegalArgumentException("startPoints should be in increasing order");
                    }
                }
                this.f1818b = i3;
                int[] iArr2 = new int[iArr.length];
                this.f1819c = iArr2;
                float[] fArr2 = new float[fArr.length];
                this.d = fArr2;
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                return;
            }
            throw new IllegalArgumentException("No colors have been defined");
        }
        throw new IllegalArgumentException("colors and startPoints should be same length");
    }
}
