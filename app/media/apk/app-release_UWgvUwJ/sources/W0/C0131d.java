package W0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import y.V;
/* renamed from: W0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0131d extends AbstractC0139l {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1844a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1845b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f1846c;

    public C0131d(int i3, List list) {
        this.f1844a = new ArrayList(list);
        this.f1845b = i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        r2 = false;
     */
    @Override // W0.AbstractC0139l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a() {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.ArrayList r1 = r4.f1844a
            java.util.Iterator r2 = r1.iterator()
        Lb:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1c
            java.lang.Object r3 = r2.next()
            W0.l r3 = (W0.AbstractC0139l) r3
            boolean r3 = r3 instanceof W0.C0131d
            if (r3 == 0) goto Lb
            goto L24
        L1c:
            boolean r2 = r4.e()
            if (r2 == 0) goto L24
            r2 = 1
            goto L25
        L24:
            r2 = 0
        L25:
            if (r2 == 0) goto L44
            java.util.Iterator r1 = r1.iterator()
        L2b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()
            W0.l r2 = (W0.AbstractC0139l) r2
            java.lang.String r2 = r2.a()
            r0.append(r2)
            goto L2b
        L3f:
            java.lang.String r0 = r0.toString()
            return r0
        L44:
            int r2 = r4.f1845b
            r3 = 1
            if (r2 == r3) goto L51
            r3 = 2
            if (r2 != r3) goto L4f
            java.lang.String r2 = "or"
            goto L53
        L4f:
            r0 = 0
            throw r0
        L51:
            java.lang.String r2 = "and"
        L53:
            java.lang.String r3 = "("
            java.lang.String r2 = r2.concat(r3)
            r0.append(r2)
            java.lang.String r2 = ","
            java.lang.String r1 = android.text.TextUtils.join(r2, r1)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.C0131d.a():java.lang.String");
    }

    @Override // W0.AbstractC0139l
    public final List b() {
        return Collections.unmodifiableList(this.f1844a);
    }

    @Override // W0.AbstractC0139l
    public final List c() {
        ArrayList arrayList = this.f1846c;
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        this.f1846c = new ArrayList();
        Iterator it = this.f1844a.iterator();
        while (it.hasNext()) {
            this.f1846c.addAll(((AbstractC0139l) it.next()).c());
        }
        return Collections.unmodifiableList(this.f1846c);
    }

    @Override // W0.AbstractC0139l
    public final boolean d(Z0.k kVar) {
        boolean e3 = e();
        ArrayList arrayList = this.f1844a;
        if (e3) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((AbstractC0139l) it.next()).d(kVar)) {
                    return false;
                }
            }
            return true;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((AbstractC0139l) it2.next()).d(kVar)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        if (this.f1845b == 1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0131d)) {
            return false;
        }
        C0131d c0131d = (C0131d) obj;
        if (this.f1845b != c0131d.f1845b || !this.f1844a.equals(c0131d.f1844a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1844a.hashCode() + ((V.g(this.f1845b) + 1147) * 31);
    }

    public final String toString() {
        return a();
    }
}
