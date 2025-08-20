package y0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: y0.x  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0891x extends AbstractC0557a {
    public static final Parcelable.Creator<C0891x> CREATOR = new u0.i(24);

    /* renamed from: a  reason: collision with root package name */
    public final float f6287a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6288b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6289c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final C0890w f6290e;

    public C0891x(float f3, int i3, int i4, boolean z3, C0890w c0890w) {
        this.f6287a = f3;
        this.f6288b = i3;
        this.f6289c = i4;
        this.d = z3;
        this.f6290e = c0890w;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeFloat(this.f6287a);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f6288b);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.f6289c);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.B(parcel, 6, this.f6290e, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
