package com.google.android.gms.internal.fido;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.C0447i;
/* loaded from: classes.dex */
public final class zzab extends a {
    @Override // com.google.android.gms.common.api.a
    public final /* synthetic */ g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, m mVar, n nVar) {
        d dVar = (d) obj;
        return new zzac(context, looper, c0447i, mVar, nVar);
    }
}
