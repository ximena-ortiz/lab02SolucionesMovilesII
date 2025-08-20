package i;
/* loaded from: classes.dex */
public final class e implements Cloneable {
    public static final Object d = new Object();

    /* renamed from: a  reason: collision with root package name */
    public long[] f4916a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f4917b;

    /* renamed from: c  reason: collision with root package name */
    public int f4918c;

    public e() {
        int i3;
        int i4 = 4;
        while (true) {
            i3 = 80;
            if (i4 >= 32) {
                break;
            }
            int i5 = (1 << i4) - 12;
            if (80 <= i5) {
                i3 = i5;
                break;
            }
            i4++;
        }
        int i6 = i3 / 8;
        this.f4916a = new long[i6];
        this.f4917b = new Object[i6];
    }

    public final void a(Object obj, long j3) {
        int b3 = d.b(this.f4916a, this.f4918c, j3);
        if (b3 >= 0) {
            this.f4917b[b3] = obj;
            return;
        }
        int i3 = ~b3;
        int i4 = this.f4918c;
        if (i3 < i4) {
            Object[] objArr = this.f4917b;
            if (objArr[i3] == d) {
                this.f4916a[i3] = j3;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.f4916a.length) {
            int i5 = (i4 + 1) * 8;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 8;
            long[] jArr = new long[i8];
            Object[] objArr2 = new Object[i8];
            long[] jArr2 = this.f4916a;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f4917b;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f4916a = jArr;
            this.f4917b = objArr2;
        }
        int i9 = this.f4918c - i3;
        if (i9 != 0) {
            long[] jArr3 = this.f4916a;
            int i10 = i3 + 1;
            System.arraycopy(jArr3, i3, jArr3, i10, i9);
            Object[] objArr4 = this.f4917b;
            System.arraycopy(objArr4, i3, objArr4, i10, this.f4918c - i3);
        }
        this.f4916a[i3] = j3;
        this.f4917b[i3] = obj;
        this.f4918c++;
    }

    public final Object clone() {
        try {
            e eVar = (e) super.clone();
            eVar.f4916a = (long[]) this.f4916a.clone();
            eVar.f4917b = (Object[]) this.f4917b.clone();
            return eVar;
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }

    public final String toString() {
        int i3 = this.f4918c;
        if (i3 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i3 * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f4918c; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(this.f4916a[i4]);
            sb.append('=');
            Object obj = this.f4917b[i4];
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
