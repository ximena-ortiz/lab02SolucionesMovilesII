package W0;

import java.util.ArrayList;
import java.util.List;
import y.V;
/* loaded from: classes.dex */
public final class I {

    /* renamed from: a  reason: collision with root package name */
    public String f1804a;

    /* renamed from: b  reason: collision with root package name */
    public final List f1805b;

    /* renamed from: c  reason: collision with root package name */
    public final List f1806c;
    public final Z0.m d;

    /* renamed from: e  reason: collision with root package name */
    public final String f1807e;

    /* renamed from: f  reason: collision with root package name */
    public final long f1808f;

    /* renamed from: g  reason: collision with root package name */
    public final C0130c f1809g;

    /* renamed from: h  reason: collision with root package name */
    public final C0130c f1810h;

    public I(Z0.m mVar, String str, List list, List list2, long j3, C0130c c0130c, C0130c c0130c2) {
        this.d = mVar;
        this.f1807e = str;
        this.f1805b = list2;
        this.f1806c = list;
        this.f1808f = j3;
        this.f1809g = c0130c;
        this.f1810h = c0130c2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x000e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair a(Z0.d r11, W0.C0130c r12) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.I.a(Z0.d, W0.c):android.util.Pair");
    }

    public final String b() {
        String str;
        String str2;
        String str3 = this.f1804a;
        if (str3 != null) {
            return str3;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.c());
        String str4 = this.f1807e;
        if (str4 != null) {
            sb.append("|cg:");
            sb.append(str4);
        }
        sb.append("|f:");
        for (AbstractC0139l abstractC0139l : this.f1806c) {
            sb.append(abstractC0139l.a());
        }
        sb.append("|ob:");
        for (A a3 : this.f1805b) {
            sb.append(a3.f1767b.c());
            if (V.c(a3.f1766a, 1)) {
                str2 = "asc";
            } else {
                str2 = "desc";
            }
            sb.append(str2);
        }
        if (e()) {
            sb.append("|l:");
            sb.append(this.f1808f);
        }
        String str5 = "a:";
        C0130c c0130c = this.f1809g;
        if (c0130c != null) {
            sb.append("|lb:");
            if (!c0130c.f1842a) {
                str = "a:";
            } else {
                str = "b:";
            }
            sb.append(str);
            sb.append(c0130c.b());
        }
        C0130c c0130c2 = this.f1810h;
        if (c0130c2 != null) {
            sb.append("|ub:");
            if (!c0130c2.f1842a) {
                str5 = "b:";
            }
            sb.append(str5);
            sb.append(c0130c2.b());
        }
        String sb2 = sb.toString();
        this.f1804a = sb2;
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x000e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair c(Z0.d r11, W0.C0130c r12) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.I.c(Z0.d, W0.c):android.util.Pair");
    }

    public final ArrayList d(Z0.j jVar) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC0139l abstractC0139l : this.f1806c) {
            if (abstractC0139l instanceof C0138k) {
                C0138k c0138k = (C0138k) abstractC0139l;
                if (c0138k.f1874c.equals(jVar)) {
                    arrayList.add(c0138k);
                }
            }
        }
        return arrayList;
    }

    public final boolean e() {
        if (this.f1808f != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || I.class != obj.getClass()) {
            return false;
        }
        I i3 = (I) obj;
        String str = i3.f1807e;
        String str2 = this.f1807e;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (this.f1808f != i3.f1808f || !this.f1805b.equals(i3.f1805b) || !this.f1806c.equals(i3.f1806c) || !this.d.equals(i3.d)) {
            return false;
        }
        C0130c c0130c = i3.f1809g;
        C0130c c0130c2 = this.f1809g;
        if (c0130c2 == null ? c0130c != null : !c0130c2.equals(c0130c)) {
            return false;
        }
        C0130c c0130c3 = i3.f1810h;
        C0130c c0130c4 = this.f1810h;
        if (c0130c4 != null) {
            return c0130c4.equals(c0130c3);
        }
        if (c0130c3 == null) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (Z0.h.e(this.d) && this.f1807e == null && this.f1806c.isEmpty()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int i4;
        int hashCode = this.f1805b.hashCode() * 31;
        int i5 = 0;
        String str = this.f1807e;
        if (str != null) {
            i3 = str.hashCode();
        } else {
            i3 = 0;
        }
        int hashCode2 = this.f1806c.hashCode();
        int hashCode3 = this.d.hashCode();
        long j3 = this.f1808f;
        int i6 = (((hashCode3 + ((hashCode2 + ((hashCode + i3) * 31)) * 31)) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        C0130c c0130c = this.f1809g;
        if (c0130c != null) {
            i4 = c0130c.hashCode();
        } else {
            i4 = 0;
        }
        int i7 = (i6 + i4) * 31;
        C0130c c0130c2 = this.f1810h;
        if (c0130c2 != null) {
            i5 = c0130c2.hashCode();
        }
        return i7 + i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Query(");
        sb.append(this.d.c());
        String str = this.f1807e;
        if (str != null) {
            sb.append(" collectionGroup=");
            sb.append(str);
        }
        List list = this.f1806c;
        if (!list.isEmpty()) {
            sb.append(" where ");
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (i3 > 0) {
                    sb.append(" and ");
                }
                sb.append(list.get(i3));
            }
        }
        List list2 = this.f1805b;
        if (!list2.isEmpty()) {
            sb.append(" order by ");
            for (int i4 = 0; i4 < list2.size(); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(list2.get(i4));
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
