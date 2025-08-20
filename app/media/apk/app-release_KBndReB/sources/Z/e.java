package Z;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class e extends AbstractC0557a {
    public static final Parcelable.Creator<e> CREATOR = new Y.b(12);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2599a;

    public e(boolean z3) {
        this.f2599a = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e) || this.f2599a != ((e) obj).f2599a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f2599a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2599a ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
