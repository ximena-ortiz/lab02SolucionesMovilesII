package B0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.A;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class f extends AbstractC0557a {
    public static final Parcelable.Creator<f> CREATOR = new C0867G(3);

    /* renamed from: a  reason: collision with root package name */
    public final int f69a;

    /* renamed from: b  reason: collision with root package name */
    public final A f70b;

    public f(int i3, A a3) {
        this.f69a = i3;
        this.f70b = a3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f69a);
        AbstractC0822g.B(parcel, 2, this.f70b, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
