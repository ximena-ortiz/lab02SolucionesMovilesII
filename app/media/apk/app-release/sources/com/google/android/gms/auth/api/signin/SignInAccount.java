package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import c0.C0377d;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public class SignInAccount extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new C0377d(2);

    /* renamed from: a  reason: collision with root package name */
    public final String f3912a;

    /* renamed from: b  reason: collision with root package name */
    public final GoogleSignInAccount f3913b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3914c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f3913b = googleSignInAccount;
        F.f(str, "8.3 and 8.4 SDKs require non-null email");
        this.f3912a = str;
        F.f(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f3914c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 4, this.f3912a, false);
        AbstractC0822g.B(parcel, 7, this.f3913b, i3, false);
        AbstractC0822g.C(parcel, 8, this.f3914c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
