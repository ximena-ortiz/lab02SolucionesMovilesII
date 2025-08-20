package d0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class a extends AbstractC0557a {
    public static final Parcelable.Creator<a> CREATOR = new c(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f4601a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4602b;

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f4603c;

    public a(int i3, int i4, Bundle bundle) {
        this.f4601a = i3;
        this.f4602b = i4;
        this.f4603c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4601a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f4602b);
        AbstractC0822g.s(parcel, 3, this.f4603c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
