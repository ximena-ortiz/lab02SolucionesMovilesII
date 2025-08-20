package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
/* renamed from: com.google.android.gms.common.api.internal.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0418e extends BasePendingResult implements InterfaceC0419f {
    private final com.google.android.gms.common.api.i mApi;
    private final com.google.android.gms.common.api.c mClientKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0418e(com.google.android.gms.common.api.i iVar, com.google.android.gms.common.api.o oVar) {
        super(oVar);
        com.google.android.gms.common.internal.F.i(oVar, "GoogleApiClient must not be null");
        com.google.android.gms.common.internal.F.i(iVar, "Api must not be null");
        this.mClientKey = iVar.f3937b;
        this.mApi = iVar;
    }

    public abstract void doExecute(com.google.android.gms.common.api.b bVar);

    public final com.google.android.gms.common.api.i getApi() {
        return this.mApi;
    }

    public final com.google.android.gms.common.api.c getClientKey() {
        return this.mClientKey;
    }

    public void onSetFailedResult(com.google.android.gms.common.api.s sVar) {
    }

    public final void run(com.google.android.gms.common.api.b bVar) {
        try {
            doExecute(bVar);
        } catch (DeadObjectException e3) {
            setFailedResult(new Status(8, e3.getLocalizedMessage(), null, null));
            throw e3;
        } catch (RemoteException e4) {
            setFailedResult(new Status(8, e4.getLocalizedMessage(), null, null));
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0419f
    public final void setFailedResult(Status status) {
        com.google.android.gms.common.internal.F.a("Failed result must not be success", !status.h());
        com.google.android.gms.common.api.s createFailedResult = createFailedResult(status);
        setResult((AbstractC0418e) createFailedResult);
        onSetFailedResult(createFailedResult);
    }
}
