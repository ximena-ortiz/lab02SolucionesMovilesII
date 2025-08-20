package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import e0.C0539c;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class L extends AbstractC0557a {
    public static final Parcelable.Creator<L> CREATOR = new Y.b(27);

    /* renamed from: a  reason: collision with root package name */
    public Bundle f4085a;

    /* renamed from: b  reason: collision with root package name */
    public C0539c[] f4086b;

    /* renamed from: c  reason: collision with root package name */
    public int f4087c;
    public C0448j d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.s(parcel, 1, this.f4085a, false);
        AbstractC0822g.F(parcel, 2, this.f4086b, i3);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f4087c);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
