package i;
/* loaded from: classes.dex */
public final class l implements Cloneable {
    public static final Object d = new Object();

    /* renamed from: a  reason: collision with root package name */
    public int[] f4935a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f4936b;

    /* renamed from: c  reason: collision with root package name */
    public int f4937c;

    public final Object clone() {
        try {
            l lVar = (l) super.clone();
            lVar.f4935a = (int[]) this.f4935a.clone();
            lVar.f4936b = (Object[]) this.f4936b.clone();
            return lVar;
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }

    public final String toString() {
        int i3 = this.f4937c;
        if (i3 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i3 * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f4937c; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(this.f4935a[i4]);
            sb.append('=');
            Object obj = this.f4936b[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
