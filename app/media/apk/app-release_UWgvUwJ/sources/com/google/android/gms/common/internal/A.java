package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class A extends AbstractC0557a {
    public static final Parcelable.Creator<A> CREATOR = new Y.b(24);

    /* renamed from: a  reason: collision with root package name */
    public final int f4061a;

    /* renamed from: b  reason: collision with root package name */
    public final Account f4062b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4063c;
    public final GoogleSignInAccount d;

    public A(int i3, Account account, int i4, GoogleSignInAccount googleSignInAccount) {
        this.f4061a = i3;
        this.f4062b = account;
        this.f4063c = i4;
        this.d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4061a);
        AbstractC0822g.B(parcel, 2, this.f4062b, i3, false);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f4063c);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
