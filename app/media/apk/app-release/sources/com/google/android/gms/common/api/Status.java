package com.google.android.gms.common.api;

import W1.C0173z;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import e0.C0537a;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class Status extends AbstractC0557a implements s, ReflectedParcelable {

    /* renamed from: a  reason: collision with root package name */
    public final int f3932a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3933b;

    /* renamed from: c  reason: collision with root package name */
    public final PendingIntent f3934c;
    public final C0537a d;

    /* renamed from: e  reason: collision with root package name */
    public static final Status f3927e = new Status(0, null, null, null);

    /* renamed from: f  reason: collision with root package name */
    public static final Status f3928f = new Status(14, null, null, null);

    /* renamed from: i  reason: collision with root package name */
    public static final Status f3929i = new Status(8, null, null, null);

    /* renamed from: j  reason: collision with root package name */
    public static final Status f3930j = new Status(15, null, null, null);

    /* renamed from: k  reason: collision with root package name */
    public static final Status f3931k = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new z(1);

    public Status(int i3, String str, PendingIntent pendingIntent, C0537a c0537a) {
        this.f3932a = i3;
        this.f3933b = str;
        this.f3934c = pendingIntent;
        this.d = c0537a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        if (this.f3932a != status.f3932a || !F.k(this.f3933b, status.f3933b) || !F.k(this.f3934c, status.f3934c) || !F.k(this.d, status.d)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this;
    }

    public final boolean h() {
        return this.f3932a <= 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f3932a), this.f3933b, this.f3934c, this.d});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        String str = this.f3933b;
        if (str == null) {
            str = v0.u.a(this.f3932a);
        }
        c0173z.g(str, "statusCode");
        c0173z.g(this.f3934c, "resolution");
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f3932a);
        AbstractC0822g.C(parcel, 2, this.f3933b, false);
        AbstractC0822g.B(parcel, 3, this.f3934c, i3, false);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
