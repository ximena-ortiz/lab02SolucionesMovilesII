package T0;

import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;
import n0.AbstractC0644a;
/* renamed from: T0.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0118p {

    /* renamed from: a  reason: collision with root package name */
    public final FirebaseFirestore f1676a;

    /* renamed from: b  reason: collision with root package name */
    public final Z0.h f1677b;

    /* renamed from: c  reason: collision with root package name */
    public final Z0.k f1678c;
    public final e0 d;

    public C0118p(FirebaseFirestore firebaseFirestore, Z0.h hVar, Z0.k kVar, boolean z3, boolean z4) {
        firebaseFirestore.getClass();
        this.f1676a = firebaseFirestore;
        hVar.getClass();
        this.f1677b = hVar;
        this.f1678c = kVar;
        this.d = new e0(z4, z3);
    }

    public HashMap a(EnumC0117o enumC0117o) {
        AbstractC0644a.j(enumC0117o, "Provided serverTimestampBehavior value must not be null.");
        B.d dVar = new B.d(26, this.f1676a, enumC0117o);
        Z0.k kVar = this.f1678c;
        if (kVar == null) {
            return null;
        }
        return dVar.j(kVar.f2656e.b().N().y());
    }

    public Map b() {
        return a(EnumC0117o.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0118p)) {
            return false;
        }
        C0118p c0118p = (C0118p) obj;
        if (this.f1676a.equals(c0118p.f1676a) && this.f1677b.equals(c0118p.f1677b) && this.d.equals(c0118p.d)) {
            Z0.k kVar = c0118p.f1678c;
            Z0.k kVar2 = this.f1678c;
            if (kVar2 == null) {
                if (kVar == null) {
                    return true;
                }
            } else if (kVar != null && kVar2.f2656e.equals(kVar.f2656e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int hashCode = (this.f1677b.f2648a.hashCode() + (this.f1676a.hashCode() * 31)) * 31;
        int i4 = 0;
        Z0.k kVar = this.f1678c;
        if (kVar != null) {
            i3 = kVar.f2653a.f2648a.hashCode();
        } else {
            i3 = 0;
        }
        int i5 = (hashCode + i3) * 31;
        if (kVar != null) {
            i4 = kVar.f2656e.hashCode();
        }
        return this.d.hashCode() + ((i5 + i4) * 31);
    }

    public final String toString() {
        return "DocumentSnapshot{key=" + this.f1677b + ", metadata=" + this.d + ", doc=" + this.f1678c + '}';
    }
}
