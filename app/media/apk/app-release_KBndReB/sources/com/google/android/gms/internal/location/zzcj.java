package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.RemoteException;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import n0.AbstractC0644a;
import v0.AbstractC0813i;
/* loaded from: classes.dex */
final class zzcj extends AbstractC0813i {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ zzda zzb;

    public zzcj(zzda zzdaVar, TaskCompletionSource taskCompletionSource) {
        this.zzb = zzdaVar;
        this.zza = taskCompletionSource;
    }

    @Override // v0.AbstractC0813i
    public final void onLocationResult(LocationResult locationResult) {
        Location location;
        TaskCompletionSource taskCompletionSource = this.zza;
        List list = locationResult.f4204a;
        int size = list.size();
        if (size == 0) {
            location = null;
        } else {
            location = (Location) list.get(size - 1);
        }
        taskCompletionSource.trySetResult(location);
        try {
            this.zzb.zzB(AbstractC0644a.n(this, "GetCurrentLocation"), false, new TaskCompletionSource());
        } catch (RemoteException unused) {
        }
    }
}
