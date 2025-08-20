package Y1;

import java.util.concurrent.atomic.AtomicLong;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class E {
    public static final AtomicLong d = new AtomicLong();

    /* renamed from: a  reason: collision with root package name */
    public final String f2407a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2408b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2409c;

    public E(String str, String str2, long j3) {
        AbstractC0832d.h(str, "typeName");
        AbstractC0832d.d("empty type", !str.isEmpty());
        this.f2407a = str;
        this.f2408b = str2;
        this.f2409c = j3;
    }

    public static E a(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new E(simpleName, str, d.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2407a + "<" + this.f2409c + ">");
        String str = this.f2408b;
        if (str != null) {
            sb.append(": (");
            sb.append(str);
            sb.append(')');
        }
        return sb.toString();
    }
}
