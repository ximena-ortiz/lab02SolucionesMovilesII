package M0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import w0.AbstractC0822g;
import y0.C0867G;
/* renamed from: M0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0055e extends AbstractC0054d {
    public static final Parcelable.Creator<C0055e> CREATOR = new C0867G(18);

    /* renamed from: a  reason: collision with root package name */
    public final String f1008a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1009b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1010c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1011e;

    public C0055e(String str, String str2, String str3, String str4, boolean z3) {
        com.google.android.gms.common.internal.F.e(str);
        this.f1008a = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.f1009b = str2;
        this.f1010c = str3;
        this.d = str4;
        this.f1011e = z3;
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return "password";
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        if (!TextUtils.isEmpty(this.f1009b)) {
            return "password";
        }
        return "emailLink";
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return new C0055e(this.f1008a, this.f1009b, this.f1010c, this.d, this.f1011e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f1008a, false);
        AbstractC0822g.C(parcel, 2, this.f1009b, false);
        AbstractC0822g.C(parcel, 3, this.f1010c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        boolean z3 = this.f1011e;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
