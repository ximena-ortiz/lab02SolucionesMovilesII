package T0;

import java.util.Objects;
/* renamed from: T0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0106d {

    /* renamed from: a  reason: collision with root package name */
    public final C0120s f1641a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1642b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1643c;

    public AbstractC0106d(C0120s c0120s, String str) {
        String str2;
        this.f1641a = c0120s;
        this.f1642b = str;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (c0120s == null) {
            str2 = "";
        } else {
            str2 = "_" + c0120s;
        }
        sb.append(str2);
        this.f1643c = sb.toString();
    }

    public final String a() {
        C0120s c0120s = this.f1641a;
        if (c0120s == null) {
            return "";
        }
        return c0120s.f1681a.c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0106d)) {
            return false;
        }
        AbstractC0106d abstractC0106d = (AbstractC0106d) obj;
        C0120s c0120s = this.f1641a;
        if (c0120s != null && abstractC0106d.f1641a != null) {
            if (this.f1642b.equals(abstractC0106d.f1642b) && a().equals(abstractC0106d.a())) {
                return true;
            }
            return false;
        } else if (c0120s == null && abstractC0106d.f1641a == null) {
            return true;
        } else {
            return false;
        }
    }

    public final int hashCode() {
        return Objects.hash(this.f1642b, a());
    }
}
