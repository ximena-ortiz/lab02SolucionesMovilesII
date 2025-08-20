package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: com.google.android.gms.common.internal.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0445g extends AbstractC0557a {
    public static final Parcelable.Creator<C0445g> CREATOR = new Y.b(21);

    /* renamed from: a  reason: collision with root package name */
    public final int f4107a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4108b;

    public C0445g(int i3, String str) {
        this.f4107a = i3;
        this.f4108b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0445g)) {
            return false;
        }
        C0445g c0445g = (C0445g) obj;
        if (c0445g.f4107a == this.f4107a && F.k(c0445g.f4108b, this.f4108b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4107a;
    }

    public final String toString() {
        return this.f4107a + ":" + this.f4108b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4107a);
        AbstractC0822g.C(parcel, 2, this.f4108b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
