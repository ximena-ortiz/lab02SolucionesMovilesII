package y0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.maps.model.LatLng;
import f0.AbstractC0557a;
import o0.BinderC0690b;
import w0.AbstractC0822g;
/* renamed from: y0.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0882o extends AbstractC0557a {
    public static final Parcelable.Creator<C0882o> CREATOR = new C0866F(6);

    /* renamed from: a  reason: collision with root package name */
    public LatLng f6238a;

    /* renamed from: b  reason: collision with root package name */
    public String f6239b;

    /* renamed from: c  reason: collision with root package name */
    public String f6240c;
    public C0869b d;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6243i;

    /* renamed from: p  reason: collision with root package name */
    public float f6250p;

    /* renamed from: r  reason: collision with root package name */
    public View f6252r;

    /* renamed from: s  reason: collision with root package name */
    public int f6253s;

    /* renamed from: t  reason: collision with root package name */
    public String f6254t;
    public float u;

    /* renamed from: e  reason: collision with root package name */
    public float f6241e = 0.5f;

    /* renamed from: f  reason: collision with root package name */
    public float f6242f = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    public boolean f6244j = true;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6245k = false;

    /* renamed from: l  reason: collision with root package name */
    public float f6246l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    public float f6247m = 0.5f;

    /* renamed from: n  reason: collision with root package name */
    public float f6248n = 0.0f;

    /* renamed from: o  reason: collision with root package name */
    public float f6249o = 1.0f;

    /* renamed from: q  reason: collision with root package name */
    public int f6251q = 0;

    public final void h(LatLng latLng) {
        if (latLng != null) {
            this.f6238a = latLng;
            return;
        }
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        IBinder asBinder;
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f6238a, i3, false);
        AbstractC0822g.C(parcel, 3, this.f6239b, false);
        AbstractC0822g.C(parcel, 4, this.f6240c, false);
        C0869b c0869b = this.d;
        if (c0869b == null) {
            asBinder = null;
        } else {
            asBinder = c0869b.f6206a.asBinder();
        }
        AbstractC0822g.w(parcel, 5, asBinder);
        float f3 = this.f6241e;
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeFloat(f3);
        float f4 = this.f6242f;
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeFloat(f4);
        boolean z3 = this.f6243i;
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f6244j;
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(z4 ? 1 : 0);
        boolean z5 = this.f6245k;
        AbstractC0822g.N(parcel, 10, 4);
        parcel.writeInt(z5 ? 1 : 0);
        float f5 = this.f6246l;
        AbstractC0822g.N(parcel, 11, 4);
        parcel.writeFloat(f5);
        float f6 = this.f6247m;
        AbstractC0822g.N(parcel, 12, 4);
        parcel.writeFloat(f6);
        float f7 = this.f6248n;
        AbstractC0822g.N(parcel, 13, 4);
        parcel.writeFloat(f7);
        float f8 = this.f6249o;
        AbstractC0822g.N(parcel, 14, 4);
        parcel.writeFloat(f8);
        float f9 = this.f6250p;
        AbstractC0822g.N(parcel, 15, 4);
        parcel.writeFloat(f9);
        AbstractC0822g.N(parcel, 17, 4);
        parcel.writeInt(this.f6251q);
        AbstractC0822g.w(parcel, 18, new BinderC0690b(this.f6252r).asBinder());
        int i4 = this.f6253s;
        AbstractC0822g.N(parcel, 19, 4);
        parcel.writeInt(i4);
        AbstractC0822g.C(parcel, 20, this.f6254t, false);
        AbstractC0822g.N(parcel, 21, 4);
        parcel.writeFloat(this.u);
        AbstractC0822g.L(H2, parcel);
    }
}
