package W0;

import java.util.ArrayList;
/* loaded from: classes.dex */
public final class O {

    /* renamed from: a  reason: collision with root package name */
    public final C f1831a;

    /* renamed from: b  reason: collision with root package name */
    public final Z0.i f1832b;

    /* renamed from: c  reason: collision with root package name */
    public final Z0.i f1833c;
    public final ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1834e;

    /* renamed from: f  reason: collision with root package name */
    public final Q0.e f1835f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f1836g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f1837h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f1838i;

    public O(C c3, Z0.i iVar, Z0.i iVar2, ArrayList arrayList, boolean z3, Q0.e eVar, boolean z4, boolean z5, boolean z6) {
        this.f1831a = c3;
        this.f1832b = iVar;
        this.f1833c = iVar2;
        this.d = arrayList;
        this.f1834e = z3;
        this.f1835f = eVar;
        this.f1836g = z4;
        this.f1837h = z5;
        this.f1838i = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o3 = (O) obj;
        if (this.f1834e != o3.f1834e || this.f1836g != o3.f1836g || this.f1837h != o3.f1837h || !this.f1831a.equals(o3.f1831a) || !this.f1835f.equals(o3.f1835f) || !this.f1832b.equals(o3.f1832b) || !this.f1833c.equals(o3.f1833c) || this.f1838i != o3.f1838i) {
            return false;
        }
        return this.d.equals(o3.d);
    }

    public final int hashCode() {
        int hashCode = this.f1832b.hashCode();
        int hashCode2 = this.f1833c.hashCode();
        int hashCode3 = this.d.hashCode();
        return ((((((((this.f1835f.f1313a.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f1831a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + (this.f1834e ? 1 : 0)) * 31) + (this.f1836g ? 1 : 0)) * 31) + (this.f1837h ? 1 : 0)) * 31) + (this.f1838i ? 1 : 0);
    }

    public final String toString() {
        return "ViewSnapshot(" + this.f1831a + ", " + this.f1832b + ", " + this.f1833c + ", " + this.d + ", isFromCache=" + this.f1834e + ", mutatedKeys=" + this.f1835f.f1313a.size() + ", didSyncStateChange=" + this.f1836g + ", excludesMetadataChanges=" + this.f1837h + ", hasCachedResults=" + this.f1838i + ")";
    }
}
