package com.google.android.gms.internal.p000authapiphone;

import C1.E;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzr  reason: invalid package */
/* loaded from: classes.dex */
public final class zzr extends l {
    private static final h zza;
    private static final a zzb;
    private static final i zzc;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zza = obj;
        zzn zznVar = new zzn();
        zzb = zznVar;
        zzc = new i("SmsCodeAutofill.API", zznVar, obj);
    }

    public zzr(Activity activity) {
        super(activity, activity, zzc, e.f3935h, k.f4053c);
    }

    public final Task<Integer> checkPermissionState() {
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zzac.zza};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api-phone.zzk
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzc(new zzp(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        a3.f246b = 1564;
        return doRead(a3.a());
    }

    public final Task<Boolean> hasOngoingSmsRequest(final String str) {
        F.h(str);
        F.a("The package name cannot be empty.", !str.isEmpty());
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zzac.zza};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api-phone.zzl
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzd(str, new zzq(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        a3.f246b = 1565;
        return doRead(a3.a());
    }

    public final Task<Void> startSmsCodeRetriever() {
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zzac.zza};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api-phone.zzm
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zze(new zzo(zzr.this, (TaskCompletionSource) obj2));
            }
        };
        a3.f246b = 1563;
        return doWrite(a3.a());
    }

    public zzr(Context context) {
        super(context, null, zzc, e.f3935h, k.f4053c);
    }
}
