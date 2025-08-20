package com.google.android.gms.internal.p000authapiphone;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.C0447i;
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzn  reason: invalid package */
/* loaded from: classes.dex */
final class zzn extends a {
    @Override // com.google.android.gms.common.api.a
    public final /* synthetic */ g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, InterfaceC0421h interfaceC0421h, r rVar) {
        d dVar = (d) obj;
        return new zzw(context, looper, c0447i, interfaceC0421h, rVar);
    }
}
