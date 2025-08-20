package B0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.B;
import e0.C0537a;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class g extends AbstractC0557a {
    public static final Parcelable.Creator<g> CREATOR = new C0867G(4);

    /* renamed from: a  reason: collision with root package name */
    public final int f71a;

    /* renamed from: b  reason: collision with root package name */
    public final C0537a f72b;

    /* renamed from: c  reason: collision with root package name */
    public final B f73c;

    public g(int i3, C0537a c0537a, B b3) {
        this.f71a = i3;
        this.f72b = c0537a;
        this.f73c = b3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f71a);
        AbstractC0822g.B(parcel, 2, this.f72b, i3, false);
        AbstractC0822g.B(parcel, 3, this.f73c, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
