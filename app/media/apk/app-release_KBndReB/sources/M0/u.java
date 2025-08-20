package M0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class u extends AbstractC0054d implements Cloneable {
    public static final Parcelable.Creator<u> CREATOR = new C0867G(9);

    /* renamed from: a  reason: collision with root package name */
    public final String f1026a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1027b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1028c;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final String f1029e;

    public u(String str, String str2, String str3, String str4, boolean z3) {
        boolean z4;
        if ((!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) || (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4))) {
            z4 = true;
        } else {
            z4 = false;
        }
        com.google.android.gms.common.internal.F.a("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", z4);
        this.f1026a = str;
        this.f1027b = str2;
        this.f1028c = str3;
        this.d = z3;
        this.f1029e = str4;
    }

    public static u k(String str, String str2) {
        return new u(str, str2, null, null, true);
    }

    public final Object clone() {
        boolean z3 = this.d;
        return new u(this.f1026a, this.f1027b, this.f1028c, this.f1029e, z3);
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return "phone";
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        return "phone";
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return (u) clone();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1026a, false);
        AbstractC0822g.C(parcel, 2, this.f1027b, false);
        AbstractC0822g.C(parcel, 4, this.f1028c, false);
        boolean z3 = this.d;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0822g.C(parcel, 6, this.f1029e, false);
        AbstractC0822g.L(H2, parcel);
    }
}
