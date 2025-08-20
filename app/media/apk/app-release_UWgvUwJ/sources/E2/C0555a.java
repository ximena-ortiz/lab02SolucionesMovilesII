package e2;

import W0.K;
/* renamed from: e2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0555a {

    /* renamed from: a  reason: collision with root package name */
    public final String f4782a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4783b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4784c;

    public C0555a(K k3) {
        int i3;
        String str = (String) k3.f1819c;
        this.f4782a = (String) k3.d;
        int i4 = k3.f1818b;
        if (i4 == -1) {
            if (str.equals("http")) {
                i3 = 80;
            } else if (str.equals("https")) {
                i3 = 443;
            } else {
                i4 = -1;
            }
            i4 = i3;
        }
        this.f4783b = i4;
        this.f4784c = k3.toString();
    }

    public static int a(char c3) {
        if (c3 >= '0' && c3 <= '9') {
            return c3 - '0';
        }
        if (c3 >= 'a' && c3 <= 'f') {
            return c3 - 'W';
        }
        if (c3 >= 'A' && c3 <= 'F') {
            return c3 - '7';
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C0555a) && ((C0555a) obj).f4784c.equals(this.f4784c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4784c.hashCode();
    }

    public final String toString() {
        return this.f4784c;
    }
}
