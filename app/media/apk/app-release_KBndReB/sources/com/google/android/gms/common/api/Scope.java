package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class Scope extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new z(0);

    /* renamed from: a  reason: collision with root package name */
    public final int f3925a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3926b;

    public Scope(int i3, String str) {
        F.f(str, "scopeUri must not be null or empty");
        this.f3925a = i3;
        this.f3926b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f3926b.equals(((Scope) obj).f3926b);
    }

    public final int hashCode() {
        return this.f3926b.hashCode();
    }

    public final String toString() {
        return this.f3926b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f3925a);
        AbstractC0822g.C(parcel, 2, this.f3926b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
