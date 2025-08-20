package v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class p extends AbstractC0557a {
    public static final Parcelable.Creator<p> CREATOR = new u0.i(5);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5886a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5887b;

    public p(int i3, ArrayList arrayList) {
        this.f5886a = arrayList;
        this.f5887b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (F.k(this.f5886a, pVar.f5886a) && this.f5887b == pVar.f5887b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5886a, Integer.valueOf(this.f5887b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        F.h(parcel);
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f5886a, false);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5887b);
        AbstractC0822g.L(H2, parcel);
    }
}
