package c1;

import a.AbstractC0221a;
import com.google.protobuf.M;
import java.util.List;
/* renamed from: c1.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0408z extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final List f3791a;

    /* renamed from: b  reason: collision with root package name */
    public final M f3792b;

    /* renamed from: c  reason: collision with root package name */
    public final Z0.h f3793c;
    public final Z0.k d;

    public C0408z(List list, M m3, Z0.h hVar, Z0.k kVar) {
        this.f3791a = list;
        this.f3792b = m3;
        this.f3793c = hVar;
        this.d = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0408z.class != obj.getClass()) {
            return false;
        }
        C0408z c0408z = (C0408z) obj;
        if (!this.f3791a.equals(c0408z.f3791a) || !this.f3792b.equals(c0408z.f3792b) || !this.f3793c.equals(c0408z.f3793c)) {
            return false;
        }
        Z0.k kVar = c0408z.d;
        Z0.k kVar2 = this.d;
        if (kVar2 != null) {
            return kVar2.equals(kVar);
        }
        if (kVar == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int hashCode = this.f3792b.hashCode();
        int hashCode2 = (this.f3793c.f2648a.hashCode() + ((hashCode + (this.f3791a.hashCode() * 31)) * 31)) * 31;
        Z0.k kVar = this.d;
        if (kVar != null) {
            i3 = kVar.hashCode();
        } else {
            i3 = 0;
        }
        return hashCode2 + i3;
    }

    public final String toString() {
        return "DocumentChange{updatedTargetIds=" + this.f3791a + ", removedTargetIds=" + this.f3792b + ", key=" + this.f3793c + ", newDocument=" + this.d + '}';
    }
}
