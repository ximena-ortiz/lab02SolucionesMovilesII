package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0776h extends AbstractC0557a {
    public static final Parcelable.Creator<C0776h> CREATOR = new C0760U(9);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5758a;

    public C0776h(boolean z3) {
        this.f5758a = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0776h) || this.f5758a != ((C0776h) obj).f5758a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5758a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5758a ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
