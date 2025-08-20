package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.c0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0771c0 extends AbstractC0557a {
    public static final Parcelable.Creator<C0771c0> CREATOR = new d0.c(15);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5743a;

    public C0771c0(boolean z3) {
        this.f5743a = Boolean.valueOf(z3).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0771c0) || this.f5743a != ((C0771c0) obj).f5743a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5743a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5743a ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
