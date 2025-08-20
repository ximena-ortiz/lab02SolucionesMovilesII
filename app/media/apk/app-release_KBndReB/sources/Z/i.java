package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class i extends AbstractC0557a {
    public static final Parcelable.Creator<i> CREATOR = new Y.b(7);

    /* renamed from: a  reason: collision with root package name */
    public final int f2607a;

    public i(int i3) {
        this.f2607a = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        return F.k(Integer.valueOf(this.f2607a), Integer.valueOf(((i) obj).f2607a));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2607a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2607a);
        AbstractC0822g.L(H2, parcel);
    }
}
