package T0;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import n0.AbstractC0644a;
/* renamed from: T0.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0120s {

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f1679b = Pattern.compile("[~*/\\[\\]]");

    /* renamed from: c  reason: collision with root package name */
    public static final C0120s f1680c = new C0120s(Z0.j.f2651b);

    /* renamed from: a  reason: collision with root package name */
    public final Z0.j f1681a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0120s(List list) {
        this.f1681a = list.isEmpty() ? Z0.j.f2652c : new Z0.e(list);
    }

    public static C0120s a(String str) {
        AbstractC0644a.j(str, "Provided field path must not be null.");
        AbstractC0644a.i("Use FieldPath.of() for field names containing '~*/[]'.", !f1679b.matcher(str).find(), new Object[0]);
        try {
            return b(str.split("\\.", -1));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException(W0.z.l("Invalid field path (", str, "). Paths must not be empty, begin with '.', end with '.', or contain '..'"));
        }
    }

    public static C0120s b(String... strArr) {
        boolean z3;
        boolean z4;
        if (strArr.length > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0644a.i("Invalid field path. Provided path must not be empty.", z3, new Object[0]);
        int i3 = 0;
        while (i3 < strArr.length) {
            String str = strArr[i3];
            if (str != null && !str.isEmpty()) {
                z4 = true;
            } else {
                z4 = false;
            }
            StringBuilder sb = new StringBuilder("Invalid field name at argument ");
            i3++;
            sb.append(i3);
            sb.append(". Field names must not be null or empty.");
            AbstractC0644a.i(sb.toString(), z4, new Object[0]);
        }
        return new C0120s(Arrays.asList(strArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0120s.class == obj.getClass()) {
            return this.f1681a.equals(((C0120s) obj).f1681a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1681a.hashCode();
    }

    public final String toString() {
        return this.f1681a.c();
    }

    public C0120s(Z0.j jVar) {
        this.f1681a = jVar;
    }
}
