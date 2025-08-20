package M0;

import android.os.Parcel;
import android.os.Parcelable;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class r extends AbstractC0054d {
    public static final Parcelable.Creator<r> CREATOR = new C0867G(7);

    /* renamed from: a  reason: collision with root package name */
    public final String f1024a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1025b;

    public r(String str, String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        if (str != null && str.length() == 0) {
            throw new IllegalArgumentException("idToken cannot be empty");
        }
        if (str2 != null && str2.length() == 0) {
            throw new IllegalArgumentException("accessToken cannot be empty");
        }
        this.f1024a = str;
        this.f1025b = str2;
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return "google.com";
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        return "google.com";
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return new r(this.f1024a, this.f1025b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1024a, false);
        AbstractC0822g.C(parcel, 2, this.f1025b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
