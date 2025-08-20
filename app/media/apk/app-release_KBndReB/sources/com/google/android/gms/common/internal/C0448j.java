package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: com.google.android.gms.common.internal.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0448j extends AbstractC0557a {
    public static final Parcelable.Creator<C0448j> CREATOR = new Y.b(28);

    /* renamed from: a  reason: collision with root package name */
    public final u f4118a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4119b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4120c;
    public final int[] d;

    /* renamed from: e  reason: collision with root package name */
    public final int f4121e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f4122f;

    public C0448j(u uVar, boolean z3, boolean z4, int[] iArr, int i3, int[] iArr2) {
        this.f4118a = uVar;
        this.f4119b = z3;
        this.f4120c = z4;
        this.d = iArr;
        this.f4121e = i3;
        this.f4122f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f4118a, i3, false);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f4119b ? 1 : 0);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f4120c ? 1 : 0);
        AbstractC0822g.y(parcel, 4, this.d, false);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f4121e);
        AbstractC0822g.y(parcel, 6, this.f4122f, false);
        AbstractC0822g.L(H2, parcel);
    }
}
