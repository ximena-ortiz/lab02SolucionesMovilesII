package y0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: y0.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0878k extends AbstractC0557a {
    public static final Parcelable.Creator<C0878k> CREATOR = new C0866F(2);

    /* renamed from: a  reason: collision with root package name */
    public C0869b f6222a;

    /* renamed from: b  reason: collision with root package name */
    public LatLng f6223b;

    /* renamed from: c  reason: collision with root package name */
    public float f6224c;
    public float d;

    /* renamed from: e  reason: collision with root package name */
    public LatLngBounds f6225e;

    /* renamed from: f  reason: collision with root package name */
    public float f6226f;

    /* renamed from: i  reason: collision with root package name */
    public float f6227i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6228j;

    /* renamed from: k  reason: collision with root package name */
    public float f6229k;

    /* renamed from: l  reason: collision with root package name */
    public float f6230l;

    /* renamed from: m  reason: collision with root package name */
    public float f6231m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6232n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.w(parcel, 2, this.f6222a.f6206a.asBinder());
        AbstractC0822g.B(parcel, 3, this.f6223b, i3, false);
        float f3 = this.f6224c;
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeFloat(f3);
        float f4 = this.d;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeFloat(f4);
        AbstractC0822g.B(parcel, 6, this.f6225e, i3, false);
        float f5 = this.f6226f;
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeFloat(f5);
        float f6 = this.f6227i;
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeFloat(f6);
        boolean z3 = this.f6228j;
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f7 = this.f6229k;
        AbstractC0822g.N(parcel, 10, 4);
        parcel.writeFloat(f7);
        float f8 = this.f6230l;
        AbstractC0822g.N(parcel, 11, 4);
        parcel.writeFloat(f8);
        float f9 = this.f6231m;
        AbstractC0822g.N(parcel, 12, 4);
        parcel.writeFloat(f9);
        boolean z4 = this.f6232n;
        AbstractC0822g.N(parcel, 13, 4);
        parcel.writeInt(z4 ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
