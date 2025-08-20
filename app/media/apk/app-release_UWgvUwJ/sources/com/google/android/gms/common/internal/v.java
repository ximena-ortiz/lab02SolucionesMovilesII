package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.List;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class v extends AbstractC0557a {
    public static final Parcelable.Creator<v> CREATOR = new Y.b(22);

    /* renamed from: a  reason: collision with root package name */
    public final int f4160a;

    /* renamed from: b  reason: collision with root package name */
    public List f4161b;

    public v(int i3, List list) {
        this.f4160a = i3;
        this.f4161b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4160a);
        AbstractC0822g.G(parcel, 2, this.f4161b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
