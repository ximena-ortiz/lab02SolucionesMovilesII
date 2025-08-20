package M0;

import android.os.Parcel;
import android.os.Parcelable;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class D extends AbstractC0054d {
    public static final Parcelable.Creator<D> CREATOR = new C0867G(13);

    /* renamed from: a  reason: collision with root package name */
    public final String f942a;

    /* renamed from: b  reason: collision with root package name */
    public final String f943b;

    public D(String str, String str2) {
        com.google.android.gms.common.internal.F.e(str);
        this.f942a = str;
        com.google.android.gms.common.internal.F.e(str2);
        this.f943b = str2;
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return "twitter.com";
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        return "twitter.com";
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return new D(this.f942a, this.f943b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f942a, false);
        AbstractC0822g.C(parcel, 2, this.f943b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
