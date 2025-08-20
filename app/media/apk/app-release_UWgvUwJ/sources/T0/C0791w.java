package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0791w extends AbstractC0557a {
    public static final Parcelable.Creator<C0791w> CREATOR = new d0.c(18);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5784a;

    public C0791w(boolean z3) {
        this.f5784a = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0791w)) {
            return false;
        }
        if (this.f5784a != ((C0791w) obj).f5784a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5784a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5784a ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
