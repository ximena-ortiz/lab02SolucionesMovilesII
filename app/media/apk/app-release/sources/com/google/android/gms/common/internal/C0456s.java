package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: com.google.android.gms.common.internal.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0456s extends AbstractC0557a {
    public static final Parcelable.Creator<C0456s> CREATOR = new Y.b(23);

    /* renamed from: a  reason: collision with root package name */
    public final int f4145a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4146b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4147c;
    public final long d;

    /* renamed from: e  reason: collision with root package name */
    public final long f4148e;

    /* renamed from: f  reason: collision with root package name */
    public final String f4149f;

    /* renamed from: i  reason: collision with root package name */
    public final String f4150i;

    /* renamed from: j  reason: collision with root package name */
    public final int f4151j;

    /* renamed from: k  reason: collision with root package name */
    public final int f4152k;

    public C0456s(int i3, int i4, int i5, long j3, long j4, String str, String str2, int i6, int i7) {
        this.f4145a = i3;
        this.f4146b = i4;
        this.f4147c = i5;
        this.d = j3;
        this.f4148e = j4;
        this.f4149f = str;
        this.f4150i = str2;
        this.f4151j = i6;
        this.f4152k = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4145a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f4146b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f4147c);
        AbstractC0822g.N(parcel, 4, 8);
        parcel.writeLong(this.d);
        AbstractC0822g.N(parcel, 5, 8);
        parcel.writeLong(this.f4148e);
        AbstractC0822g.C(parcel, 6, this.f4149f, false);
        AbstractC0822g.C(parcel, 7, this.f4150i, false);
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(this.f4151j);
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(this.f4152k);
        AbstractC0822g.L(H2, parcel);
    }
}
