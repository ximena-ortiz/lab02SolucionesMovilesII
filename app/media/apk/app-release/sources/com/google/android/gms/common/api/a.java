package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.internal.C0447i;
/* loaded from: classes.dex */
public abstract class a extends f {
    @Deprecated
    public g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, m mVar, n nVar) {
        return buildClient(context, looper, c0447i, obj, (InterfaceC0421h) mVar, (com.google.android.gms.common.api.internal.r) nVar);
    }

    public g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, InterfaceC0421h interfaceC0421h, com.google.android.gms.common.api.internal.r rVar) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
