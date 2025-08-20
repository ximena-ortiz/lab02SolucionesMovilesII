package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
import y0.C0867G;
@Deprecated
/* loaded from: classes.dex */
public final class CredentialPickerConfig extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<CredentialPickerConfig> CREATOR = new C0867G(29);

    /* renamed from: a  reason: collision with root package name */
    public final int f3862a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3863b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3864c;
    public final int d;

    public CredentialPickerConfig(int i3, boolean z3, boolean z4, boolean z5, int i4) {
        this.f3862a = i3;
        this.f3863b = z3;
        this.f3864c = z4;
        if (i3 < 2) {
            this.d = true == z5 ? 3 : 1;
        } else {
            this.d = i4;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = 1;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f3863b ? 1 : 0);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f3864c ? 1 : 0);
        int i5 = this.d;
        if (i5 != 3) {
            i4 = 0;
        }
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(i4);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(i5);
        AbstractC0822g.N(parcel, 1000, 4);
        parcel.writeInt(this.f3862a);
        AbstractC0822g.L(H2, parcel);
    }
}
