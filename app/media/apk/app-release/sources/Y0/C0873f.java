package y0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
/* renamed from: y0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0873f extends AbstractC0557a {
    public static final Parcelable.Creator<C0873f> CREATOR = new C0866F(0);

    /* renamed from: a  reason: collision with root package name */
    public LatLng f6211a;

    /* renamed from: b  reason: collision with root package name */
    public double f6212b;

    /* renamed from: c  reason: collision with root package name */
    public float f6213c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public int f6214e;

    /* renamed from: f  reason: collision with root package name */
    public float f6215f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6216i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6217j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f6218k;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f6211a, i3, false);
        double d = this.f6212b;
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeDouble(d);
        float f3 = this.f6213c;
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeFloat(f3);
        int i4 = this.d;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(i4);
        int i5 = this.f6214e;
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(i5);
        float f4 = this.f6215f;
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeFloat(f4);
        boolean z3 = this.f6216i;
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f6217j;
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        AbstractC0822g.G(parcel, 10, this.f6218k, false);
        AbstractC0822g.L(H2, parcel);
    }
}
