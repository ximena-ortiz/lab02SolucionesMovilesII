package Z0;

import Y0.C0176c;
import java.util.ArrayList;
import java.util.Iterator;
import y.V;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final c f2629e = new c(0, b.d);

    /* renamed from: f  reason: collision with root package name */
    public static final C0176c f2630f = new C0176c(6);

    /* renamed from: a  reason: collision with root package name */
    public final int f2631a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2632b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f2633c;
    public final c d;

    public a(int i3, String str, ArrayList arrayList, c cVar) {
        this.f2631a = i3;
        if (str != null) {
            this.f2632b = str;
            this.f2633c = arrayList;
            if (cVar != null) {
                this.d = cVar;
                return;
            }
            throw new NullPointerException("Null indexState");
        }
        throw new NullPointerException("Null collectionGroup");
    }

    public final d a() {
        Iterator it = this.f2633c.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (V.c(dVar.f2641b, 3)) {
                return dVar;
            }
        }
        return null;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f2633c.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (!V.c(dVar.f2641b, 3)) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2631a == aVar.f2631a && this.f2632b.equals(aVar.f2632b) && this.f2633c.equals(aVar.f2633c) && this.d.equals(aVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.f2631a ^ 1000003) * 1000003) ^ this.f2632b.hashCode()) * 1000003) ^ this.f2633c.hashCode()) * 1000003);
    }

    public final String toString() {
        return "FieldIndex{indexId=" + this.f2631a + ", collectionGroup=" + this.f2632b + ", segments=" + this.f2633c + ", indexState=" + this.d + "}";
    }
}
