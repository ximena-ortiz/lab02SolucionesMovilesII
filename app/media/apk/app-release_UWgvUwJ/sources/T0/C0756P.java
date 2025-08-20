package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.P  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0756P extends AbstractC0557a {
    public static final Parcelable.Creator<C0756P> CREATOR = new d0.c(16);

    /* renamed from: a  reason: collision with root package name */
    public final long f5725a;

    public C0756P(long j3) {
        this.f5725a = Long.valueOf(j3).longValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0756P) || this.f5725a != ((C0756P) obj).f5725a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5725a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 8);
        parcel.writeLong(this.f5725a);
        AbstractC0822g.L(H2, parcel);
    }
}
