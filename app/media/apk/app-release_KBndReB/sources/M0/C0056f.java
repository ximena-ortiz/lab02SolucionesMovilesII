package M0;

import android.os.Parcel;
import android.os.Parcelable;
import w0.AbstractC0822g;
import y0.C0867G;
/* renamed from: M0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0056f extends AbstractC0054d {
    public static final Parcelable.Creator<C0056f> CREATOR = new C0867G(19);

    /* renamed from: a  reason: collision with root package name */
    public final String f1012a;

    public C0056f(String str) {
        com.google.android.gms.common.internal.F.e(str);
        this.f1012a = str;
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return "facebook.com";
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        return "facebook.com";
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return new C0056f(this.f1012a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1012a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
