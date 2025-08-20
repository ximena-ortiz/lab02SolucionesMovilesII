package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.q;
/* loaded from: classes.dex */
public final class zzw {
    public final q removeActivityUpdates(o oVar, PendingIntent pendingIntent) {
        return ((I) oVar).f3967b.doWrite((l) new zzu(this, oVar, pendingIntent));
    }

    public final q requestActivityUpdates(o oVar, long j3, PendingIntent pendingIntent) {
        return ((I) oVar).f3967b.doWrite((l) new zzt(this, oVar, j3, pendingIntent));
    }
}
