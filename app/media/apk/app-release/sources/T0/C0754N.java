package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import w0.AbstractC0822g;
/* renamed from: t0.N  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0754N extends AbstractC0557a {
    public static final Parcelable.Creator<C0754N> CREATOR = new C0760U(4);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5721a;

    public C0754N(ArrayList arrayList) {
        this.f5721a = arrayList;
    }

    public final boolean equals(Object obj) {
        ArrayList arrayList;
        if (!(obj instanceof C0754N)) {
            return false;
        }
        C0754N c0754n = (C0754N) obj;
        ArrayList arrayList2 = this.f5721a;
        if ((arrayList2 != null || c0754n.f5721a != null) && (arrayList2 == null || (arrayList = c0754n.f5721a) == null || !arrayList2.containsAll(arrayList) || !c0754n.f5721a.containsAll(arrayList2))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f5721a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f5721a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
