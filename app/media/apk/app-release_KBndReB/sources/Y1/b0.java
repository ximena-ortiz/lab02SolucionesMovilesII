package Y1;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f2443c = Logger.getLogger(b0.class.getName());
    public static final C0204i d = new C0204i(8);

    /* renamed from: e  reason: collision with root package name */
    public static final G0.c f2444e;

    /* renamed from: a  reason: collision with root package name */
    public Object[] f2445a;

    /* renamed from: b  reason: collision with root package name */
    public int f2446b;

    static {
        G0.c cVar = G0.e.f617c;
        if (cVar.f619b != null) {
            cVar = new G0.c(cVar.f618a, (Character) null);
        }
        f2444e = cVar;
    }

    public final void a(Y y3) {
        int i3;
        if (this.f2446b == 0) {
            return;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.f2446b;
            if (i4 < i6) {
                if (!Arrays.equals(y3.f2437b, e(i4))) {
                    byte[] e3 = e(i4);
                    Object[] objArr = this.f2445a;
                    int i7 = i5 * 2;
                    objArr[i7] = e3;
                    Object obj = objArr[(i4 * 2) + 1];
                    if (objArr instanceof byte[][]) {
                        if (objArr != null) {
                            i3 = objArr.length;
                        } else {
                            i3 = 0;
                        }
                        b(i3);
                    }
                    this.f2445a[i7 + 1] = obj;
                    i5++;
                }
                i4++;
            } else {
                Arrays.fill(this.f2445a, i5 * 2, i6 * 2, (Object) null);
                this.f2446b = i5;
                return;
            }
        }
    }

    public final void b(int i3) {
        Object[] objArr = new Object[i3];
        int i4 = this.f2446b;
        if (i4 != 0) {
            System.arraycopy(this.f2445a, 0, objArr, 0, i4 * 2);
        }
        this.f2445a = objArr;
    }

    public final Object c(Y y3) {
        for (int i3 = this.f2446b - 1; i3 >= 0; i3--) {
            if (Arrays.equals(y3.f2437b, e(i3))) {
                Object obj = this.f2445a[(i3 * 2) + 1];
                if (obj instanceof byte[]) {
                    return y3.a((byte[]) obj);
                }
                obj.getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }

    public final void d(b0 b0Var) {
        int i3;
        int i4 = b0Var.f2446b;
        if (i4 == 0) {
            return;
        }
        Object[] objArr = this.f2445a;
        if (objArr != null) {
            i3 = objArr.length;
        } else {
            i3 = 0;
        }
        int i5 = this.f2446b;
        int i6 = i3 - (i5 * 2);
        if (i5 == 0 || i6 < i4 * 2) {
            b((i4 * 2) + (i5 * 2));
        }
        System.arraycopy(b0Var.f2445a, 0, this.f2445a, this.f2446b * 2, b0Var.f2446b * 2);
        this.f2446b += b0Var.f2446b;
    }

    public final byte[] e(int i3) {
        return (byte[]) this.f2445a[i3 * 2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r1 == r2) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(Y1.Y r5, java.lang.Object r6) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            x0.AbstractC0832d.h(r5, r0)
            java.lang.String r0 = "value"
            x0.AbstractC0832d.h(r6, r0)
            int r0 = r4.f2446b
            int r1 = r0 * 2
            if (r1 == 0) goto L19
            java.lang.Object[] r2 = r4.f2445a
            if (r2 == 0) goto L16
            int r2 = r2.length
            goto L17
        L16:
            r2 = 0
        L17:
            if (r1 != r2) goto L24
        L19:
            int r0 = r0 * 4
            r1 = 8
            int r0 = java.lang.Math.max(r0, r1)
            r4.b(r0)
        L24:
            int r0 = r4.f2446b
            java.lang.Object[] r1 = r4.f2445a
            int r2 = r0 * 2
            byte[] r3 = r5.f2437b
            r1[r2] = r3
            byte[] r5 = r5.b(r6)
            java.lang.Object[] r6 = r4.f2445a
            int r0 = r0 * 2
            int r0 = r0 + 1
            r6[r0] = r5
            int r5 = r4.f2446b
            int r5 = r5 + 1
            r4.f2446b = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.b0.f(Y1.Y, java.lang.Object):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i3 = 0; i3 < this.f2446b; i3++) {
            if (i3 != 0) {
                sb.append(',');
            }
            byte[] e3 = e(i3);
            Charset charset = E0.c.f486a;
            String str = new String(e3, charset);
            sb.append(str);
            sb.append('=');
            if (str.endsWith("-bin")) {
                Object obj = this.f2445a[(i3 * 2) + 1];
                if (obj instanceof byte[]) {
                    sb.append(f2444e.c((byte[]) obj));
                } else {
                    W0.z.k(obj);
                    throw null;
                }
            } else {
                Object obj2 = this.f2445a[(i3 * 2) + 1];
                if (obj2 instanceof byte[]) {
                    sb.append(new String((byte[]) obj2, charset));
                } else {
                    W0.z.k(obj2);
                    throw null;
                }
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
