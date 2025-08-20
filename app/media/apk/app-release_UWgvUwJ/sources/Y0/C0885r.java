package y0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: y0.r  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0885r extends AbstractC0557a {
    public static final Parcelable.Creator<C0885r> CREATOR = new C0866F(8);

    /* renamed from: a  reason: collision with root package name */
    public final int f6260a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6261b;

    /* renamed from: c  reason: collision with root package name */
    public final C0884q f6262c;

    public C0885r(int i3, int i4, C0884q c0884q) {
        this.f6260a = i3;
        this.f6261b = i4;
        this.f6262c = c0884q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f6260a);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f6261b);
        AbstractC0822g.B(parcel, 4, this.f6262c, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
