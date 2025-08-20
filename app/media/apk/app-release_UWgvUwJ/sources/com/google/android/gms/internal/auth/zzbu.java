package com.google.android.gms.internal.auth;

import b0.C0343b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
/* loaded from: classes.dex */
final class zzbu implements s {
    private final Status zza;
    private C0343b zzb;

    public zzbu(Status status) {
        this.zza = status;
    }

    public final C0343b getResponse() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.s
    public final Status getStatus() {
        return this.zza;
    }

    public zzbu(C0343b c0343b) {
        this.zzb = c0343b;
        this.zza = Status.f3927e;
    }
}
