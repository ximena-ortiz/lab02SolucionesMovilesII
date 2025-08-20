package c2;

import javax.security.auth.x500.X500Principal;
/* renamed from: c2.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0411c {

    /* renamed from: a  reason: collision with root package name */
    public final String f3815a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3816b;

    /* renamed from: c  reason: collision with root package name */
    public int f3817c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f3818e;

    /* renamed from: f  reason: collision with root package name */
    public int f3819f;

    /* renamed from: g  reason: collision with root package name */
    public char[] f3820g;

    public C0411c(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f3815a = name;
        this.f3816b = name.length();
    }

    public final int a(int i3) {
        int i4;
        int i5;
        int i6 = i3 + 1;
        int i7 = this.f3816b;
        String str = this.f3815a;
        if (i6 < i7) {
            char[] cArr = this.f3820g;
            char c3 = cArr[i3];
            if (c3 >= '0' && c3 <= '9') {
                i4 = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i4 = c3 - 'W';
            } else if (c3 >= 'A' && c3 <= 'F') {
                i4 = c3 - '7';
            } else {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            char c4 = cArr[i6];
            if (c4 >= '0' && c4 <= '9') {
                i5 = c4 - '0';
            } else if (c4 >= 'a' && c4 <= 'f') {
                i5 = c4 - 'W';
            } else if (c4 >= 'A' && c4 <= 'F') {
                i5 = c4 - '7';
            } else {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            return (i4 << 4) + i5;
        }
        throw new IllegalStateException("Malformed DN: " + str);
    }

    public final char b() {
        int i3;
        int i4 = this.f3817c + 1;
        this.f3817c = i4;
        int i5 = this.f3816b;
        if (i4 != i5) {
            char c3 = this.f3820g[i4];
            if (c3 != ' ' && c3 != '%' && c3 != '\\' && c3 != '_' && c3 != '\"' && c3 != '#') {
                switch (c3) {
                    case '*':
                    case '+':
                    case ',':
                        break;
                    default:
                        switch (c3) {
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                                break;
                            default:
                                int a3 = a(i4);
                                this.f3817c++;
                                if (a3 >= 128) {
                                    if (a3 >= 192 && a3 <= 247) {
                                        if (a3 <= 223) {
                                            a3 &= 31;
                                            i3 = 1;
                                        } else if (a3 <= 239) {
                                            a3 &= 15;
                                            i3 = 2;
                                        } else {
                                            a3 &= 7;
                                            i3 = 3;
                                        }
                                        for (int i6 = 0; i6 < i3; i6++) {
                                            int i7 = this.f3817c;
                                            int i8 = i7 + 1;
                                            this.f3817c = i8;
                                            if (i8 != i5 && this.f3820g[i8] == '\\') {
                                                int i9 = i7 + 2;
                                                this.f3817c = i9;
                                                int a4 = a(i9);
                                                this.f3817c++;
                                                if ((a4 & 192) == 128) {
                                                    a3 = (a3 << 6) + (a4 & 63);
                                                }
                                            }
                                        }
                                    }
                                    return '?';
                                }
                                return (char) a3;
                        }
                }
            }
            return c3;
        }
        throw new IllegalStateException("Unexpected end of DN: " + this.f3815a);
    }

    public final String c() {
        int i3;
        int i4;
        int i5;
        char c3;
        int i6;
        char c4;
        char c5;
        while (true) {
            i3 = this.f3817c;
            i4 = this.f3816b;
            if (i3 >= i4 || this.f3820g[i3] != ' ') {
                break;
            }
            this.f3817c = i3 + 1;
        }
        if (i3 == i4) {
            return null;
        }
        this.d = i3;
        this.f3817c = i3 + 1;
        while (true) {
            i5 = this.f3817c;
            if (i5 >= i4 || (c5 = this.f3820g[i5]) == '=' || c5 == ' ') {
                break;
            }
            this.f3817c = i5 + 1;
        }
        String str = this.f3815a;
        if (i5 < i4) {
            this.f3818e = i5;
            if (this.f3820g[i5] == ' ') {
                while (true) {
                    i6 = this.f3817c;
                    if (i6 >= i4 || (c4 = this.f3820g[i6]) == '=' || c4 != ' ') {
                        break;
                    }
                    this.f3817c = i6 + 1;
                }
                if (this.f3820g[i6] != '=' || i6 == i4) {
                    throw new IllegalStateException("Unexpected end of DN: " + str);
                }
            }
            this.f3817c++;
            while (true) {
                int i7 = this.f3817c;
                if (i7 >= i4 || this.f3820g[i7] != ' ') {
                    break;
                }
                this.f3817c = i7 + 1;
            }
            int i8 = this.f3818e;
            int i9 = this.d;
            if (i8 - i9 > 4) {
                char[] cArr = this.f3820g;
                if (cArr[i9 + 3] == '.' && (((c3 = cArr[i9]) == 'O' || c3 == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                    this.d = i9 + 4;
                }
            }
            char[] cArr2 = this.f3820g;
            int i10 = this.d;
            return new String(cArr2, i10, i8 - i10);
        }
        throw new IllegalStateException("Unexpected end of DN: " + str);
    }
}
