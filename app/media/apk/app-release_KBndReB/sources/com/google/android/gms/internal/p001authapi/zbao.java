package com.google.android.gms.internal.p001authapi;

import Z.q;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.C0447i;
/* renamed from: com.google.android.gms.internal.auth-api.zbao  reason: invalid package */
/* loaded from: classes.dex */
final class zbao extends a {
    @Override // com.google.android.gms.common.api.a
    public final /* synthetic */ g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, InterfaceC0421h interfaceC0421h, r rVar) {
        return new zbw(context, looper, (q) obj, c0447i, interfaceC0421h, rVar);
    }
}
