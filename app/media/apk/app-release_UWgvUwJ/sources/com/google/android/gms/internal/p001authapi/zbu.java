package com.google.android.gms.internal.p001authapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: com.google.android.gms.internal.auth-api.zbu  reason: invalid package */
/* loaded from: classes.dex */
public final class zbu extends AbstractC0557a {
    public static final Parcelable.Creator<zbu> CREATOR = new zbv();
    private final Credential zba;

    public zbu(Credential credential) {
        this.zba = credential;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.zba, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
