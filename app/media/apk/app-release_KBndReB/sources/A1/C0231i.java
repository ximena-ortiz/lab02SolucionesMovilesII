package a1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p0.AbstractC0708h;
/* renamed from: a1.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0231i {

    /* renamed from: a  reason: collision with root package name */
    public final int f2699a;

    /* renamed from: b  reason: collision with root package name */
    public final J0.q f2700b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f2701c;
    public final List d;

    public C0231i(int i3, J0.q qVar, ArrayList arrayList, List list) {
        AbstractC0708h.B("Cannot create an empty mutation batch", !list.isEmpty(), new Object[0]);
        this.f2699a = i3;
        this.f2700b = qVar;
        this.f2701c = arrayList;
        this.d = list;
    }

    public final C0228f a(Z0.k kVar, C0228f c0228f) {
        J0.q qVar;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f2701c;
            int size = arrayList.size();
            qVar = this.f2700b;
            if (i4 >= size) {
                break;
            }
            AbstractC0230h abstractC0230h = (AbstractC0230h) arrayList.get(i4);
            if (abstractC0230h.f2696a.equals(kVar.f2653a)) {
                c0228f = abstractC0230h.a(kVar, c0228f, qVar);
            }
            i4++;
        }
        while (true) {
            List list = this.d;
            if (i3 < list.size()) {
                AbstractC0230h abstractC0230h2 = (AbstractC0230h) list.get(i3);
                if (abstractC0230h2.f2696a.equals(kVar.f2653a)) {
                    c0228f = abstractC0230h2.a(kVar, c0228f, qVar);
                }
                i3++;
            } else {
                return c0228f;
            }
        }
    }

    public final HashSet b() {
        HashSet hashSet = new HashSet();
        for (AbstractC0230h abstractC0230h : this.d) {
            hashSet.add(abstractC0230h.f2696a);
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0231i.class != obj.getClass()) {
            return false;
        }
        C0231i c0231i = (C0231i) obj;
        if (this.f2699a == c0231i.f2699a && this.f2700b.equals(c0231i.f2700b) && this.f2701c.equals(c0231i.f2701c) && this.d.equals(c0231i.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f2700b.hashCode();
        int hashCode2 = this.f2701c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f2699a * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MutationBatch(batchId=" + this.f2699a + ", localWriteTime=" + this.f2700b + ", baseMutations=" + this.f2701c + ", mutations=" + this.d + ')';
    }
}
