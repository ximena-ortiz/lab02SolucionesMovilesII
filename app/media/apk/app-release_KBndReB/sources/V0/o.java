package v0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class o extends AbstractC0557a {
    public static final Parcelable.Creator<o> CREATOR = new u0.i(3);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5881a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5882b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5883c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5884e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f5885f;

    public o(boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.f5881a = z3;
        this.f5882b = z4;
        this.f5883c = z5;
        this.d = z6;
        this.f5884e = z7;
        this.f5885f = z8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5881a ? 1 : 0);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5882b ? 1 : 0);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f5883c ? 1 : 0);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f5884e ? 1 : 0);
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(this.f5885f ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
