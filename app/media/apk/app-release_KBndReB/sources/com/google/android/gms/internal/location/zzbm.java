package com.google.android.gms.internal.location;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.C0447i;
/* loaded from: classes.dex */
final class zzbm extends a {
    @Override // com.google.android.gms.common.api.a
    public final /* synthetic */ g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, InterfaceC0421h interfaceC0421h, r rVar) {
        d dVar = (d) obj;
        return new zzda(context, looper, c0447i, interfaceC0421h, rVar);
    }
}
