package com.google.android.gms.internal.p001authapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.InterfaceC0419f;
/* renamed from: com.google.android.gms.internal.auth-api.zbk  reason: invalid package */
/* loaded from: classes.dex */
final class zbk extends zbd {
    private final InterfaceC0419f zba;

    public zbk(InterfaceC0419f interfaceC0419f) {
        this.zba = interfaceC0419f;
    }

    @Override // com.google.android.gms.internal.p001authapi.zbd, com.google.android.gms.internal.p001authapi.zbs
    public final void zbc(Status status) {
        this.zba.setResult(status);
    }
}
