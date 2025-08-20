package i0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class c extends AbstractC0557a {
    public static final Parcelable.Creator<c> CREATOR = new d0.c(8);

    /* renamed from: a  reason: collision with root package name */
    public final int f4943a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4944b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4945c;

    public c(int i3, String str, int i4) {
        this.f4943a = i3;
        this.f4944b = str;
        this.f4945c = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4943a);
        AbstractC0822g.C(parcel, 2, this.f4944b, false);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f4945c);
        AbstractC0822g.L(H2, parcel);
    }

    public c(String str, int i3) {
        this.f4943a = 1;
        this.f4944b = str;
        this.f4945c = i3;
    }
}
