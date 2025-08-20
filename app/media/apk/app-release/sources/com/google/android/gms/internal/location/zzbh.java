package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import v0.C0808d;
/* loaded from: classes.dex */
public final /* synthetic */ class zzbh implements InterfaceC0433u {
    public final /* synthetic */ C0808d zza;
    public final /* synthetic */ CancellationToken zzb;

    public /* synthetic */ zzbh(C0808d c0808d, CancellationToken cancellationToken) {
        this.zza = c0808d;
        this.zzb = cancellationToken;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
    public final void accept(Object obj, Object obj2) {
        i iVar = zzbp.zzb;
        ((zzda) obj).zzs(this.zza, this.zzb, (TaskCompletionSource) obj2);
    }
}
