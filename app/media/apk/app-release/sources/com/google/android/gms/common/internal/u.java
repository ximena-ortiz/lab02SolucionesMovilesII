package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class u extends AbstractC0557a {
    public static final Parcelable.Creator<u> CREATOR = new Y.b(26);

    /* renamed from: a  reason: collision with root package name */
    public final int f4156a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4157b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4158c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4159e;

    public u(int i3, boolean z3, boolean z4, int i4, int i5) {
        this.f4156a = i3;
        this.f4157b = z3;
        this.f4158c = z4;
        this.d = i4;
        this.f4159e = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4156a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f4157b ? 1 : 0);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f4158c ? 1 : 0);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f4159e);
        AbstractC0822g.L(H2, parcel);
    }
}
