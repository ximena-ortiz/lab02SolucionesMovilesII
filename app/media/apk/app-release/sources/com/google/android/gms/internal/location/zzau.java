package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.internal.InterfaceC0419f;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import n0.AbstractC0644a;
import v0.AbstractC0813i;
/* loaded from: classes.dex */
public final class zzau {
    public static /* bridge */ /* synthetic */ TaskCompletionSource zza(final InterfaceC0419f interfaceC0419f) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.zzah
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                InterfaceC0419f interfaceC0419f2 = InterfaceC0419f.this;
                if (task.isSuccessful()) {
                    interfaceC0419f2.setResult(Status.f3927e);
                } else if (task.isCanceled()) {
                    interfaceC0419f2.setFailedResult(Status.f3931k);
                } else {
                    Exception exception = task.getException();
                    if (exception instanceof j) {
                        interfaceC0419f2.setFailedResult(((j) exception).getStatus());
                    } else {
                        interfaceC0419f2.setFailedResult(Status.f3929i);
                    }
                }
            }
        });
        return taskCompletionSource;
    }

    public final q flushLocations(o oVar) {
        return ((I) oVar).f3967b.doWrite((l) new zzaj(this, oVar));
    }

    public final Location getLastLocation(o oVar) {
        boolean z3;
        if (oVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("GoogleApiClient parameter is required.", z3);
        i iVar = zzbp.zzb;
        oVar.getClass();
        throw new UnsupportedOperationException();
    }

    public final LocationAvailability getLocationAvailability(o oVar) {
        boolean z3;
        if (oVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("GoogleApiClient parameter is required.", z3);
        i iVar = zzbp.zzb;
        oVar.getClass();
        throw new UnsupportedOperationException();
    }

    public final q removeLocationUpdates(o oVar, PendingIntent pendingIntent) {
        return ((I) oVar).f3967b.doWrite((l) new zzao(this, oVar, pendingIntent));
    }

    public final q requestLocationUpdates(o oVar, LocationRequest locationRequest, PendingIntent pendingIntent) {
        return ((I) oVar).f3967b.doWrite((l) new zzam(this, oVar, pendingIntent, locationRequest));
    }

    public final q setMockLocation(o oVar, Location location) {
        return ((I) oVar).f3967b.doWrite((l) new zzar(this, oVar, location));
    }

    public final q setMockMode(o oVar, boolean z3) {
        return ((I) oVar).f3967b.doWrite((l) new zzaq(this, oVar, z3));
    }

    public final q removeLocationUpdates(o oVar, AbstractC0813i abstractC0813i) {
        return ((I) oVar).f3967b.doWrite((l) new zzap(this, oVar, abstractC0813i));
    }

    public final q requestLocationUpdates(o oVar, LocationRequest locationRequest, AbstractC0813i abstractC0813i, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            F.i(looper, "invalid null looper");
        }
        return ((I) oVar).f3967b.doWrite((l) new zzal(this, oVar, AbstractC0644a.l(looper, abstractC0813i, AbstractC0813i.class.getSimpleName()), locationRequest));
    }

    public final q removeLocationUpdates(o oVar, v0.j jVar) {
        return ((I) oVar).f3967b.doWrite((l) new zzan(this, oVar, jVar));
    }

    public final q requestLocationUpdates(o oVar, LocationRequest locationRequest, v0.j jVar) {
        Looper myLooper = Looper.myLooper();
        F.i(myLooper, "invalid null looper");
        return ((I) oVar).f3967b.doWrite((l) new zzak(this, oVar, AbstractC0644a.l(myLooper, jVar, v0.j.class.getSimpleName()), locationRequest));
    }

    public final q requestLocationUpdates(o oVar, LocationRequest locationRequest, v0.j jVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            F.i(looper, "invalid null looper");
        }
        return ((I) oVar).f3967b.doWrite((l) new zzak(this, oVar, AbstractC0644a.l(looper, jVar, v0.j.class.getSimpleName()), locationRequest));
    }
}
