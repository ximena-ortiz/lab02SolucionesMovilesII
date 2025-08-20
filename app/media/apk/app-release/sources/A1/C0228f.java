package a1;

import java.util.HashSet;
/* renamed from: a1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0228f {

    /* renamed from: b  reason: collision with root package name */
    public static final C0228f f2692b = new C0228f(new HashSet());

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f2693a;

    public C0228f(HashSet hashSet) {
        this.f2693a = hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0228f.class == obj.getClass()) {
            return this.f2693a.equals(((C0228f) obj).f2693a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2693a.hashCode();
    }

    public final String toString() {
        return "FieldMask{mask=" + this.f2693a.toString() + "}";
    }
}
