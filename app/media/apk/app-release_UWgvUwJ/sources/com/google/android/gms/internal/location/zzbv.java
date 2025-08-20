package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.internal.InterfaceC0419f;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import v0.C0811g;
import v0.InterfaceC0810f;
/* loaded from: classes.dex */
public final class zzbv {
    public static /* bridge */ /* synthetic */ TaskCompletionSource zza(final InterfaceC0419f interfaceC0419f) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.gms.internal.location.zzbq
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

    @Deprecated
    public final q addGeofences(o oVar, List<InterfaceC0810f> list, PendingIntent pendingIntent) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (InterfaceC0810f interfaceC0810f : list) {
                if (interfaceC0810f != null) {
                    F.a("Geofence must be created using Geofence.Builder.", interfaceC0810f instanceof zzdh);
                    arrayList.add((zzdh) interfaceC0810f);
                }
            }
        }
        F.a("No geofence has been added to this request.", !arrayList.isEmpty());
        return ((I) oVar).f3967b.doWrite((l) new zzbr(this, oVar, new C0811g(arrayList, 5, "", null), pendingIntent));
    }

    public final q removeGeofences(o oVar, PendingIntent pendingIntent) {
        return ((I) oVar).f3967b.doWrite((l) new zzbs(this, oVar, pendingIntent));
    }

    public final q removeGeofences(o oVar, List<String> list) {
        return ((I) oVar).f3967b.doWrite((l) new zzbt(this, oVar, list));
    }

    public final q addGeofences(o oVar, C0811g c0811g, PendingIntent pendingIntent) {
        return ((I) oVar).f3967b.doWrite((l) new zzbr(this, oVar, c0811g, pendingIntent));
    }
}
