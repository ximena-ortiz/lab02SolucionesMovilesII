package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractC0418e;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.s;
import v0.AbstractC0805a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzv extends AbstractC0418e {
    public zzv(o oVar) {
        super(AbstractC0805a.f5853a, oVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ s createFailedResult(Status status) {
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.internal.InterfaceC0419f
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((zzv) ((s) obj));
    }
}
