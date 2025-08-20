package N0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.InterfaceC0558b;
import i.C0576b;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class N implements InterfaceC0558b {
    public static final Parcelable.Creator<N> CREATOR = new C0070b(6);

    /* renamed from: a  reason: collision with root package name */
    public final String f1127a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1128b;

    /* renamed from: c  reason: collision with root package name */
    public final C0576b f1129c;
    public final boolean d;

    public N(boolean z3) {
        this.d = z3;
        this.f1128b = null;
        this.f1127a = null;
        this.f1129c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1127a, false);
        AbstractC0822g.C(parcel, 2, this.f1128b, false);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }

    public N(String str, String str2, boolean z3) {
        com.google.android.gms.common.internal.F.e(str);
        com.google.android.gms.common.internal.F.e(str2);
        this.f1127a = str;
        this.f1128b = str2;
        this.f1129c = r.d(str2);
        this.d = z3;
    }
}
