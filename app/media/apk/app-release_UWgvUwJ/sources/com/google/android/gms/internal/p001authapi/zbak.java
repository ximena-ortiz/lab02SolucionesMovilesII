package com.google.android.gms.internal.p001authapi;

import Z.m;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
/* renamed from: com.google.android.gms.internal.auth-api.zbak  reason: invalid package */
/* loaded from: classes.dex */
public abstract class zbak extends zbb implements zbal {
    public zbak() {
        super("com.google.android.gms.auth.api.identity.internal.ISavePasswordCallback");
    }

    @Override // com.google.android.gms.internal.p001authapi.zbb
    public final boolean zba(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 == 1) {
            zbc.zbb(parcel);
            zbb((Status) zbc.zba(parcel, Status.CREATOR), (m) zbc.zba(parcel, m.CREATOR));
            return true;
        }
        return false;
    }
}
