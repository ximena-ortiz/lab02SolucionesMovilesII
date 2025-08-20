package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.common.api.internal.C0427n;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
import i.k;
import java.util.List;
import v0.C0811g;
import v0.C0812h;
import v0.u;
import y.V;
/* loaded from: classes.dex */
public final class zzda extends AbstractC0450l {
    public static final /* synthetic */ int zze = 0;
    private final k zzf;
    private final k zzg;
    private final k zzh;

    public zzda(Context context, Looper looper, C0447i c0447i, InterfaceC0421h interfaceC0421h, r rVar) {
        super(context, looper, 23, c0447i, interfaceC0421h, rVar);
        this.zzf = new k();
        this.zzg = new k();
        this.zzh = new k();
    }

    private final boolean zzE(C0539c c0539c) {
        C0539c c0539c2;
        C0539c[] availableFeatures = getAvailableFeatures();
        if (availableFeatures == null) {
            return false;
        }
        int length = availableFeatures.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                c0539c2 = availableFeatures[i3];
                if (c0539c.f4746a.equals(c0539c2.f4746a)) {
                    break;
                }
                i3++;
            } else {
                c0539c2 = null;
                break;
            }
        }
        if (c0539c2 == null || c0539c2.h() < c0539c.h()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof zzo) {
            return (zzo) queryLocalInterface;
        }
        return new zzn(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final C0539c[] getApiFeatures() {
        return u.f5907g;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final void onConnectionSuspended(int i3) {
        super.onConnectionSuspended(i3);
        synchronized (this.zzf) {
            this.zzf.clear();
        }
        synchronized (this.zzg) {
            this.zzg.clear();
        }
        synchronized (this.zzh) {
            this.zzh.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final boolean usesClientTelemetry() {
        return true;
    }

    public final void zzA(boolean z3, TaskCompletionSource taskCompletionSource) {
        if (zzE(u.d)) {
            ((zzo) getService()).zzx(z3, new zzcl(this, null, taskCompletionSource));
            return;
        }
        ((zzo) getService()).zzw(z3);
        taskCompletionSource.setResult(null);
    }

    public final void zzB(C0427n c0427n, boolean z3, TaskCompletionSource taskCompletionSource) {
        synchronized (this.zzg) {
            try {
                zzcw zzcwVar = (zzcw) this.zzg.remove(c0427n);
                if (zzcwVar == null) {
                    taskCompletionSource.setResult(Boolean.FALSE);
                    return;
                }
                zzcwVar.zzh();
                if (z3) {
                    if (zzE(u.f5906f)) {
                        ((zzo) getService()).zzy(zzdb.zzb(null, zzcwVar, null, null), new zzcl(this, Boolean.TRUE, taskCompletionSource));
                    } else {
                        ((zzo) getService()).zzz(new zzdf(2, null, null, zzcwVar, null, new zzcn(Boolean.TRUE, taskCompletionSource), null));
                    }
                } else {
                    taskCompletionSource.setResult(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzC(C0427n c0427n, boolean z3, TaskCompletionSource taskCompletionSource) {
        synchronized (this.zzf) {
            try {
                zzcz zzczVar = (zzcz) this.zzf.remove(c0427n);
                if (zzczVar == null) {
                    taskCompletionSource.setResult(Boolean.FALSE);
                    return;
                }
                zzczVar.zzg();
                if (z3) {
                    if (zzE(u.f5906f)) {
                        ((zzo) getService()).zzy(zzdb.zzc(null, zzczVar, null, null), new zzcl(this, Boolean.TRUE, taskCompletionSource));
                    } else {
                        ((zzo) getService()).zzz(new zzdf(2, null, zzczVar, null, null, new zzcn(Boolean.TRUE, taskCompletionSource), null));
                    }
                } else {
                    taskCompletionSource.setResult(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzD(PendingIntent pendingIntent, TaskCompletionSource taskCompletionSource, Object obj) {
        if (zzE(u.f5906f)) {
            ((zzo) getService()).zzy(zzdb.zza(pendingIntent, null, null), new zzcl(this, null, taskCompletionSource));
        } else {
            ((zzo) getService()).zzz(new zzdf(2, null, null, null, pendingIntent, new zzcn(null, taskCompletionSource), null));
        }
    }

    public final LocationAvailability zzp() {
        return ((zzo) getService()).zzf(getContext().getPackageName());
    }

    public final void zzq(C0811g c0811g, PendingIntent pendingIntent, TaskCompletionSource taskCompletionSource) {
        F.i(c0811g, "geofencingRequest can't be null.");
        F.i(pendingIntent, "PendingIntent must be specified.");
        ((zzo) getService()).zzg(c0811g, pendingIntent, new zzci(taskCompletionSource));
    }

    public final void zzr(TaskCompletionSource taskCompletionSource) {
        ((zzo) getService()).zzi(new zzcn(null, taskCompletionSource));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzs(v0.C0808d r39, com.google.android.gms.tasks.CancellationToken r40, final com.google.android.gms.tasks.TaskCompletionSource r41) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.location.zzda.zzs(v0.d, com.google.android.gms.tasks.CancellationToken, com.google.android.gms.tasks.TaskCompletionSource):void");
    }

    public final void zzt(C0812h c0812h, TaskCompletionSource taskCompletionSource) {
        getContext();
        if (zzE(u.f5904c)) {
            ((zzo) getService()).zzj(c0812h, new zzcm(this, taskCompletionSource));
        } else {
            taskCompletionSource.setResult(((zzo) getService()).zzd());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e A[Catch: all -> 0x002c, TryCatch #1 {all -> 0x002c, blocks: (B:4:0x0018, B:8:0x0026, B:12:0x003d, B:14:0x005e, B:15:0x0073, B:11:0x0030), top: B:38:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0073 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:4:0x0018, B:8:0x0026, B:12:0x003d, B:14:0x005e, B:15:0x0073, B:11:0x0030), top: B:38:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzu(com.google.android.gms.internal.location.zzcs r41, com.google.android.gms.location.LocationRequest r42, com.google.android.gms.tasks.TaskCompletionSource r43) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.location.zzda.zzu(com.google.android.gms.internal.location.zzcs, com.google.android.gms.location.LocationRequest, com.google.android.gms.tasks.TaskCompletionSource):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e A[Catch: all -> 0x002c, TryCatch #1 {all -> 0x002c, blocks: (B:4:0x0018, B:8:0x0026, B:12:0x003d, B:14:0x005e, B:15:0x0073, B:11:0x0030), top: B:38:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0073 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:4:0x0018, B:8:0x0026, B:12:0x003d, B:14:0x005e, B:15:0x0073, B:11:0x0030), top: B:38:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzv(com.google.android.gms.internal.location.zzcs r40, com.google.android.gms.location.LocationRequest r41, com.google.android.gms.tasks.TaskCompletionSource r42) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.location.zzda.zzv(com.google.android.gms.internal.location.zzcs, com.google.android.gms.location.LocationRequest, com.google.android.gms.tasks.TaskCompletionSource):void");
    }

    public final void zzw(PendingIntent pendingIntent, LocationRequest locationRequest, TaskCompletionSource taskCompletionSource) {
        String str;
        long j3;
        getContext();
        if (zzE(u.f5906f)) {
            ((zzo) getService()).zzk(zzdb.zza(pendingIntent, null, null), locationRequest, new zzcl(this, null, taskCompletionSource));
            return;
        }
        zzo zzoVar = (zzo) getService();
        int i3 = locationRequest.f4189a;
        long j4 = locationRequest.f4190b;
        long j5 = locationRequest.f4191c;
        float f3 = locationRequest.f4194i;
        long j6 = locationRequest.f4196k;
        if (Build.VERSION.SDK_INT < 30) {
            str = null;
        } else {
            str = locationRequest.f4199n;
        }
        if (j5 == -1) {
            j3 = j4;
        } else {
            if (i3 != 105) {
                j5 = Math.min(j5, j4);
            }
            j3 = j5;
        }
        long max = Math.max(locationRequest.d, j4);
        if (j6 == -1) {
            j6 = j4;
        }
        zzoVar.zzz(new zzdf(1, zzdd.zza(null, new LocationRequest(i3, j4, j3, max, Long.MAX_VALUE, locationRequest.f4192e, locationRequest.f4193f, f3, locationRequest.f4195j, j6, locationRequest.f4197l, locationRequest.f4198m, str, locationRequest.f4200o, new WorkSource(locationRequest.f4201p), locationRequest.f4202q)), null, null, pendingIntent, new zzcn(null, taskCompletionSource), V.d(pendingIntent.hashCode(), "PendingIntent@")));
    }

    public final void zzx(PendingIntent pendingIntent, TaskCompletionSource taskCompletionSource) {
        F.i(pendingIntent, "PendingIntent must be specified.");
        ((zzo) getService()).zzn(pendingIntent, new zzci(taskCompletionSource), getContext().getPackageName());
    }

    public final void zzy(List list, TaskCompletionSource taskCompletionSource) {
        boolean z3;
        if (list != null && !list.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("geofenceRequestIds can't be null nor empty.", z3);
        ((zzo) getService()).zzo((String[]) list.toArray(new String[0]), new zzci(taskCompletionSource), getContext().getPackageName());
    }

    public final void zzz(Location location, TaskCompletionSource taskCompletionSource) {
        if (zzE(u.f5905e)) {
            ((zzo) getService()).zzv(location, new zzcl(this, null, taskCompletionSource));
            return;
        }
        ((zzo) getService()).zzu(location);
        taskCompletionSource.setResult(null);
    }
}
