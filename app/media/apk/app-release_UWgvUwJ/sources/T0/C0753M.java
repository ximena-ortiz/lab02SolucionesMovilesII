package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.M  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0753M extends AbstractC0557a {
    public static final Parcelable.Creator<C0753M> CREATOR = new C0760U(2);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5720a;

    public C0753M(boolean z3) {
        this.f5720a = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0753M) || this.f5720a != ((C0753M) obj).f5720a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5720a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5720a ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
