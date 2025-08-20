package M0;

import android.os.Parcel;
import android.os.Parcelable;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class A extends AbstractC0054d {
    public static final Parcelable.Creator<A> CREATOR = new C0867G(11);

    /* renamed from: a  reason: collision with root package name */
    public final String f935a;

    public A(String str) {
        com.google.android.gms.common.internal.F.e(str);
        this.f935a = str;
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return "playgames.google.com";
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        return "playgames.google.com";
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return new A(this.f935a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f935a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
