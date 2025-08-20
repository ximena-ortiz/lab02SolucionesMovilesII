package X;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class a extends AbstractC0557a {
    public static final Parcelable.Creator<a> CREATOR = new C0867G(27);

    /* renamed from: a  reason: collision with root package name */
    public final int f2209a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2210b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2211c;
    public final boolean d;

    public a(int i3, boolean z3, long j3, boolean z4) {
        this.f2209a = i3;
        this.f2210b = z3;
        this.f2211c = j3;
        this.d = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2209a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f2210b ? 1 : 0);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(this.f2211c);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
