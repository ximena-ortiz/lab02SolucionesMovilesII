package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* loaded from: classes.dex */
final class zzci extends zzl {
    final /* synthetic */ TaskCompletionSource zza;

    public zzci(TaskCompletionSource taskCompletionSource) {
        this.zza = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.location.zzm
    public final void zzb(int i3, String[] strArr) {
        if (i3 != 0 && (i3 < 1000 || i3 >= 1006)) {
            i3 = 13;
        }
        C.z(new Status(i3, null, null, null), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzm
    public final void zzc(int i3, PendingIntent pendingIntent) {
        if (i3 != 0 && (i3 < 1000 || i3 >= 1006)) {
            i3 = 13;
        }
        C.z(new Status(i3, null, null, null), null, this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzm
    public final void zzd(int i3, String[] strArr) {
        if (i3 != 0 && (i3 < 1000 || i3 >= 1006)) {
            i3 = 13;
        }
        C.z(new Status(i3, null, null, null), null, this.zza);
    }
}
