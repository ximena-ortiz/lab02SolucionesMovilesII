package com.google.android.gms.auth.api.credentials;

import Y.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
@Deprecated
/* loaded from: classes.dex */
public final class IdToken extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<IdToken> CREATOR = new b(2);

    /* renamed from: a  reason: collision with root package name */
    public final String f3872a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3873b;

    public IdToken(String str, String str2) {
        F.a("account type string cannot be null or empty", !TextUtils.isEmpty(str));
        F.a("id token string cannot be null or empty", !TextUtils.isEmpty(str2));
        this.f3872a = str;
        this.f3873b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdToken)) {
            return false;
        }
        IdToken idToken = (IdToken) obj;
        if (F.k(this.f3872a, idToken.f3872a) && F.k(this.f3873b, idToken.f3873b)) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f3872a, false);
        AbstractC0822g.C(parcel, 2, this.f3873b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
