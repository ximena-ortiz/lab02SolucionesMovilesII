package a2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class M1 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2822a;

    /* renamed from: b  reason: collision with root package name */
    public final List f2823b;

    /* renamed from: c  reason: collision with root package name */
    public final Collection f2824c;
    public final Collection d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2825e;

    /* renamed from: f  reason: collision with root package name */
    public final P1 f2826f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f2827g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2828h;

    public M1(List list, Collection collection, Collection collection2, P1 p12, boolean z3, boolean z4, boolean z5, int i3) {
        boolean z6;
        boolean z7;
        boolean z8;
        this.f2823b = list;
        AbstractC0832d.h(collection, "drainedSubstreams");
        this.f2824c = collection;
        this.f2826f = p12;
        this.d = collection2;
        this.f2827g = z3;
        this.f2822a = z4;
        this.f2828h = z5;
        this.f2825e = i3;
        boolean z9 = false;
        if (z4 && list != null) {
            z6 = false;
        } else {
            z6 = true;
        }
        AbstractC0832d.l("passThrough should imply buffer is null", z6);
        if (z4 && p12 == null) {
            z7 = false;
        } else {
            z7 = true;
        }
        AbstractC0832d.l("passThrough should imply winningSubstream != null", z7);
        if (z4 && ((collection.size() != 1 || !collection.contains(p12)) && (collection.size() != 0 || !p12.f2857b))) {
            z8 = false;
        } else {
            z8 = true;
        }
        AbstractC0832d.l("passThrough should imply winningSubstream is drained", z8);
        AbstractC0832d.l("cancelled should imply committed", (z3 && p12 == null) ? z9 : true);
    }

    public final M1 a(P1 p12) {
        boolean z3;
        Collection unmodifiableCollection;
        AbstractC0832d.l("hedging frozen", !this.f2828h);
        if (this.f2826f == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("already committed", z3);
        Collection collection = this.d;
        if (collection == null) {
            unmodifiableCollection = Collections.singleton(p12);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(p12);
            unmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new M1(this.f2823b, this.f2824c, unmodifiableCollection, this.f2826f, this.f2827g, this.f2822a, this.f2828h, this.f2825e + 1);
    }

    public final M1 b(P1 p12) {
        ArrayList arrayList = new ArrayList(this.d);
        arrayList.remove(p12);
        return new M1(this.f2823b, this.f2824c, Collections.unmodifiableCollection(arrayList), this.f2826f, this.f2827g, this.f2822a, this.f2828h, this.f2825e);
    }

    public final M1 c(P1 p12, P1 p13) {
        ArrayList arrayList = new ArrayList(this.d);
        arrayList.remove(p12);
        arrayList.add(p13);
        return new M1(this.f2823b, this.f2824c, Collections.unmodifiableCollection(arrayList), this.f2826f, this.f2827g, this.f2822a, this.f2828h, this.f2825e);
    }

    public final M1 d(P1 p12) {
        p12.f2857b = true;
        Collection collection = this.f2824c;
        if (collection.contains(p12)) {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.remove(p12);
            return new M1(this.f2823b, Collections.unmodifiableCollection(arrayList), this.d, this.f2826f, this.f2827g, this.f2822a, this.f2828h, this.f2825e);
        }
        return this;
    }

    public final M1 e(P1 p12) {
        boolean z3;
        List list;
        boolean z4 = true;
        AbstractC0832d.l("Already passThrough", !this.f2822a);
        boolean z5 = p12.f2857b;
        Collection collection = this.f2824c;
        if (!z5) {
            if (collection.isEmpty()) {
                collection = Collections.singletonList(p12);
            } else {
                ArrayList arrayList = new ArrayList(collection);
                arrayList.add(p12);
                collection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection2 = collection;
        P1 p13 = this.f2826f;
        if (p13 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (p13 != p12) {
                z4 = false;
            }
            AbstractC0832d.l("Another RPC attempt has already committed", z4);
            list = null;
        } else {
            list = this.f2823b;
        }
        return new M1(list, collection2, this.d, this.f2826f, this.f2827g, z3, this.f2828h, this.f2825e);
    }
}
