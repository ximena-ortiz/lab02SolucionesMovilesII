package y0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.maps.zzap;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: y0.B  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0862B extends AbstractC0557a {
    public static final Parcelable.Creator<C0862B> CREATOR = new u0.i(27);

    /* renamed from: a  reason: collision with root package name */
    public zzap f6194a;

    /* renamed from: c  reason: collision with root package name */
    public float f6196c;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6195b = true;
    public boolean d = true;

    /* renamed from: e  reason: collision with root package name */
    public float f6197e = 0.0f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        IBinder asBinder;
        int H2 = AbstractC0822g.H(20293, parcel);
        zzap zzapVar = this.f6194a;
        if (zzapVar == null) {
            asBinder = null;
        } else {
            asBinder = zzapVar.asBinder();
        }
        AbstractC0822g.w(parcel, 2, asBinder);
        boolean z3 = this.f6195b;
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.f6196c;
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeFloat(f3);
        boolean z4 = this.d;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(z4 ? 1 : 0);
        float f4 = this.f6197e;
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeFloat(f4);
        AbstractC0822g.L(H2, parcel);
    }
}
