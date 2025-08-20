package com.google.android.gms.auth.api.identity;

import Y.b;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public class AuthorizationRequest extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new b(3);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3874a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3875b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3876c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final Account f3877e;

    /* renamed from: f  reason: collision with root package name */
    public final String f3878f;

    /* renamed from: i  reason: collision with root package name */
    public final String f3879i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f3880j;

    public AuthorizationRequest(ArrayList arrayList, String str, boolean z3, boolean z4, Account account, String str2, String str3, boolean z5) {
        boolean z6 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            z6 = true;
        }
        F.a("requestedScopes cannot be null or empty", z6);
        this.f3874a = arrayList;
        this.f3875b = str;
        this.f3876c = z3;
        this.d = z4;
        this.f3877e = account;
        this.f3878f = str2;
        this.f3879i = str3;
        this.f3880j = z5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        ArrayList arrayList = this.f3874a;
        if (arrayList.size() != authorizationRequest.f3874a.size() || !arrayList.containsAll(authorizationRequest.f3874a) || this.f3876c != authorizationRequest.f3876c || this.f3880j != authorizationRequest.f3880j || this.d != authorizationRequest.d || !F.k(this.f3875b, authorizationRequest.f3875b) || !F.k(this.f3877e, authorizationRequest.f3877e) || !F.k(this.f3878f, authorizationRequest.f3878f) || !F.k(this.f3879i, authorizationRequest.f3879i)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.f3876c);
        Boolean valueOf2 = Boolean.valueOf(this.f3880j);
        Boolean valueOf3 = Boolean.valueOf(this.d);
        return Arrays.hashCode(new Object[]{this.f3874a, this.f3875b, valueOf, valueOf2, valueOf3, this.f3877e, this.f3878f, this.f3879i});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f3874a, false);
        AbstractC0822g.C(parcel, 2, this.f3875b, false);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f3876c ? 1 : 0);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.B(parcel, 5, this.f3877e, i3, false);
        AbstractC0822g.C(parcel, 6, this.f3878f, false);
        AbstractC0822g.C(parcel, 7, this.f3879i, false);
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(this.f3880j ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
