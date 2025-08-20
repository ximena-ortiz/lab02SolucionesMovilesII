package M0;

import android.os.Parcel;
import android.os.Parcelable;
import w0.AbstractC0822g;
import y0.C0867G;
/* renamed from: M0.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0067q extends AbstractC0054d {
    public static final Parcelable.Creator<C0067q> CREATOR = new C0867G(6);

    /* renamed from: a  reason: collision with root package name */
    public final String f1023a;

    public C0067q(String str) {
        com.google.android.gms.common.internal.F.e(str);
        this.f1023a = str;
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return "github.com";
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        return "github.com";
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return new C0067q(this.f1023a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1023a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
