package T0;

import W0.C0133f;
import W0.EnumC0132e;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class b0 implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public final Y f1636a;

    /* renamed from: b  reason: collision with root package name */
    public final W0.O f1637b;

    /* renamed from: c  reason: collision with root package name */
    public final FirebaseFirestore f1638c;
    public List d;

    /* renamed from: e  reason: collision with root package name */
    public int f1639e;

    /* renamed from: f  reason: collision with root package name */
    public final e0 f1640f;

    public b0(Y y3, W0.O o3, FirebaseFirestore firebaseFirestore) {
        y3.getClass();
        this.f1636a = y3;
        o3.getClass();
        this.f1637b = o3;
        firebaseFirestore.getClass();
        this.f1638c = firebaseFirestore;
        this.f1640f = new e0(!o3.f1835f.f1313a.isEmpty(), o3.f1834e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f1638c.equals(b0Var.f1638c) && this.f1636a.equals(b0Var.f1636a) && this.f1637b.equals(b0Var.f1637b) && this.f1640f.equals(b0Var.f1640f)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [T0.p, T0.Z] */
    /* JADX WARN: Type inference failed for: r9v10, types: [T0.p, T0.Z] */
    public final List f() {
        int i3;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        boolean z6;
        Z0.k kVar;
        boolean z7;
        boolean c3 = y.V.c(2, 1);
        W0.O o3 = this.f1637b;
        if (c3 && o3.f1837h) {
            throw new IllegalArgumentException("To include metadata changes with your document changes, you must also pass MetadataChanges.INCLUDE to addSnapshotListener().");
        }
        if (this.d == null || this.f1639e != 1) {
            ArrayList arrayList = new ArrayList();
            boolean isEmpty = o3.f1833c.f2649a.isEmpty();
            ArrayList arrayList2 = o3.d;
            FirebaseFirestore firebaseFirestore = this.f1638c;
            Q0.e eVar = o3.f1835f;
            boolean z8 = o3.f1834e;
            if (isEmpty) {
                Iterator it = arrayList2.iterator();
                Z0.k kVar2 = null;
                int i6 = 0;
                while (it.hasNext()) {
                    C0133f c0133f = (C0133f) it.next();
                    Z0.k kVar3 = c0133f.f1852b;
                    boolean z9 = z8;
                    Iterator it2 = it;
                    Q0.e eVar2 = eVar;
                    ?? c0118p = new C0118p(firebaseFirestore, kVar3.f2653a, kVar3, z8, eVar.f1313a.f(kVar3.f2653a));
                    if (c0133f.f1851a == EnumC0132e.f1848b) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    AbstractC0708h.B("Invalid added event for first snapshot", z6, new Object[0]);
                    if (kVar2 != null) {
                        kVar = kVar3;
                        if (o3.f1831a.a().compare(kVar2, kVar) >= 0) {
                            z7 = false;
                            AbstractC0708h.B("Got added events in wrong order", z7, new Object[0]);
                            arrayList.add(new C0111i(c0118p, 1, -1, i6));
                            eVar = eVar2;
                            i6++;
                            kVar2 = kVar;
                            z8 = z9;
                            it = it2;
                        }
                    } else {
                        kVar = kVar3;
                    }
                    z7 = true;
                    AbstractC0708h.B("Got added events in wrong order", z7, new Object[0]);
                    arrayList.add(new C0111i(c0118p, 1, -1, i6));
                    eVar = eVar2;
                    i6++;
                    kVar2 = kVar;
                    z8 = z9;
                    it = it2;
                }
            } else {
                int i7 = 2;
                Iterator it3 = arrayList2.iterator();
                Z0.i iVar = o3.f1833c;
                while (it3.hasNext()) {
                    C0133f c0133f2 = (C0133f) it3.next();
                    if (c0133f2.f1851a != EnumC0132e.d) {
                        Z0.k kVar4 = c0133f2.f1852b;
                        ?? c0118p2 = new C0118p(firebaseFirestore, kVar4.f2653a, kVar4, z8, eVar.f1313a.f(kVar4.f2653a));
                        EnumC0132e enumC0132e = c0133f2.f1851a;
                        int ordinal = enumC0132e.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (ordinal != i7 && ordinal != 3) {
                                    throw new IllegalArgumentException("Unknown view change type: " + enumC0132e);
                                }
                                i3 = i7;
                            } else {
                                i3 = 1;
                            }
                        } else {
                            i3 = 3;
                        }
                        if (i3 != 1) {
                            Q0.c cVar = iVar.f2649a;
                            Z0.h hVar = kVar4.f2653a;
                            Z0.k kVar5 = (Z0.k) cVar.g(hVar);
                            if (kVar5 == null) {
                                i4 = -1;
                            } else {
                                i4 = iVar.f2650b.f1313a.k(kVar5);
                            }
                            if (i4 >= 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            AbstractC0708h.B("Index for document not found", z5, new Object[0]);
                            iVar = iVar.f(hVar);
                        } else {
                            i4 = -1;
                        }
                        if (i3 != 3) {
                            iVar.getClass();
                            Z0.h hVar2 = kVar4.f2653a;
                            Z0.i f3 = iVar.f(hVar2);
                            Q0.c l3 = f3.f2649a.l(hVar2, kVar4);
                            Q0.e f4 = f3.f2650b.f(kVar4);
                            Z0.i iVar2 = new Z0.i(l3, f4);
                            Z0.k kVar6 = (Z0.k) l3.g(hVar2);
                            if (kVar6 == null) {
                                i5 = -1;
                            } else {
                                i5 = f4.f1313a.k(kVar6);
                            }
                            if (i5 >= 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z3 = false;
                            AbstractC0708h.B("Index for document not found", z4, new Object[0]);
                            iVar = iVar2;
                        } else {
                            z3 = false;
                            i5 = -1;
                        }
                        arrayList.add(new C0111i(c0118p2, i3, i4, i5));
                        i7 = 2;
                    }
                }
            }
            this.d = Collections.unmodifiableList(arrayList);
            this.f1639e = 1;
        }
        return this.d;
    }

    public final ArrayList g() {
        W0.O o3 = this.f1637b;
        ArrayList arrayList = new ArrayList(o3.f1832b.f2649a.size());
        Iterator it = o3.f1832b.f2650b.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                Z0.k kVar = (Z0.k) dVar.next();
                arrayList.add(new C0118p(this.f1638c, kVar.f2653a, kVar, o3.f1834e, o3.f1835f.f1313a.f(kVar.f2653a)));
            } else {
                return arrayList;
            }
        }
    }

    public final int hashCode() {
        int hashCode = this.f1636a.hashCode();
        int hashCode2 = this.f1637b.hashCode();
        return this.f1640f.hashCode() + ((hashCode2 + ((hashCode + (this.f1638c.hashCode() * 31)) * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a0(this, (Q0.d) this.f1637b.f1832b.f2650b.iterator());
    }
}
