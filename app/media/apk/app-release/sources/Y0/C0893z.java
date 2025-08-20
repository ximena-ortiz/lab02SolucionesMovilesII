package y0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: y0.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0893z extends AbstractC0557a {
    public static final Parcelable.Creator<C0893z> CREATOR = new u0.i(26);

    /* renamed from: a  reason: collision with root package name */
    public final int f6293a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6294b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f6295c;

    public C0893z(byte[] bArr, int i3, int i4) {
        this.f6293a = i3;
        this.f6294b = i4;
        this.f6295c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f6293a);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f6294b);
        AbstractC0822g.t(parcel, 4, this.f6295c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
