package y0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: y0.y  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0892y extends AbstractC0557a {
    public static final Parcelable.Creator<C0892y> CREATOR = new u0.i(25);

    /* renamed from: a  reason: collision with root package name */
    public final C0891x f6291a;

    /* renamed from: b  reason: collision with root package name */
    public final double f6292b;

    public C0892y(C0891x c0891x, double d) {
        if (d > 0.0d) {
            this.f6291a = c0891x;
            this.f6292b = d;
            return;
        }
        throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f6291a, i3, false);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeDouble(this.f6292b);
        AbstractC0822g.L(H2, parcel);
    }
}
