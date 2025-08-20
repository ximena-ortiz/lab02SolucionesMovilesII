package v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: v0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0806b extends AbstractC0557a {
    public static final Parcelable.Creator<C0806b> CREATOR = new u0.i(8);

    /* renamed from: a  reason: collision with root package name */
    public final int f5854a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5855b;

    public C0806b(int i3, int i4) {
        this.f5854a = i3;
        this.f5855b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0806b)) {
            return false;
        }
        C0806b c0806b = (C0806b) obj;
        if (this.f5854a == c0806b.f5854a && this.f5855b == c0806b.f5855b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5854a), Integer.valueOf(this.f5855b)});
    }

    public final String toString() {
        return "ActivityTransition [mActivityType=" + this.f5854a + ", mTransitionType=" + this.f5855b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        F.h(parcel);
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5854a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5855b);
        AbstractC0822g.L(H2, parcel);
    }
}
