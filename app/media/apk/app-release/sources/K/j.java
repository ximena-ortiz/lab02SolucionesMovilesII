package K;

import java.math.BigInteger;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class j implements Comparable {

    /* renamed from: f  reason: collision with root package name */
    public static final j f799f;

    /* renamed from: a  reason: collision with root package name */
    public final int f800a;

    /* renamed from: b  reason: collision with root package name */
    public final int f801b;

    /* renamed from: c  reason: collision with root package name */
    public final int f802c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final j2.g f803e = AbstractC0822g.o(new i(this, 0));

    static {
        new j(0, 0, 0, "");
        f799f = new j(0, 1, 0, "");
        new j(1, 0, 0, "");
    }

    public j(int i3, int i4, int i5, String str) {
        this.f800a = i3;
        this.f801b = i4;
        this.f802c = i5;
        this.d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        j other = (j) obj;
        kotlin.jvm.internal.i.e(other, "other");
        Object a3 = this.f803e.a();
        kotlin.jvm.internal.i.d(a3, "<get-bigInteger>(...)");
        Object a4 = other.f803e.a();
        kotlin.jvm.internal.i.d(a4, "<get-bigInteger>(...)");
        return ((BigInteger) a3).compareTo((BigInteger) a4);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f800a != jVar.f800a || this.f801b != jVar.f801b || this.f802c != jVar.f802c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((527 + this.f800a) * 31) + this.f801b) * 31) + this.f802c;
    }

    public final String toString() {
        String str;
        String str2 = this.d;
        if (!A2.i.P(str2)) {
            str = "-" + str2;
        } else {
            str = "";
        }
        return this.f800a + '.' + this.f801b + '.' + this.f802c + str;
    }
}
