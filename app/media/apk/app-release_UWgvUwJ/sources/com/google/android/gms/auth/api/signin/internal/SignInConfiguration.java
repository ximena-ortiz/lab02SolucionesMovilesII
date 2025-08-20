package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d0.c;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class SignInConfiguration extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInConfiguration> CREATOR = new c(1);

    /* renamed from: a  reason: collision with root package name */
    public final String f3915a;

    /* renamed from: b  reason: collision with root package name */
    public final GoogleSignInOptions f3916b;

    public SignInConfiguration(String str, GoogleSignInOptions googleSignInOptions) {
        F.e(str);
        this.f3915a = str;
        this.f3916b = googleSignInOptions;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SignInConfiguration)) {
            return false;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) obj;
        if (this.f3915a.equals(signInConfiguration.f3915a)) {
            GoogleSignInOptions googleSignInOptions = signInConfiguration.f3916b;
            GoogleSignInOptions googleSignInOptions2 = this.f3916b;
            if (googleSignInOptions2 == null) {
                if (googleSignInOptions == null) {
                    return true;
                }
            } else if (googleSignInOptions2.equals(googleSignInOptions)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i3 = 31 * 1;
        int i4 = 0;
        String str = this.f3915a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i5 = 31 * (i3 + hashCode);
        GoogleSignInOptions googleSignInOptions = this.f3916b;
        if (googleSignInOptions != null) {
            i4 = googleSignInOptions.hashCode();
        }
        return i5 + i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.f3915a, false);
        AbstractC0822g.B(parcel, 5, this.f3916b, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
