package com.google.android.gms.internal.p001authapi;

import C1.E;
import Z.h;
import Z.m;
import Z.r;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
import f0.InterfaceC0558b;
import java.util.ArrayList;
import x0.AbstractC0832d;
/* renamed from: com.google.android.gms.internal.auth-api.zbaw  reason: invalid package */
/* loaded from: classes.dex */
public final class zbaw extends l implements h {
    private static final com.google.android.gms.common.api.h zba;
    private static final a zbb;
    private static final i zbc;
    private final String zbd;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zba = obj;
        zbat zbatVar = new zbat();
        zbb = zbatVar;
        zbc = new i("Auth.Api.Identity.CredentialSaving.API", zbatVar, obj);
    }

    public zbaw(Activity activity, r rVar) {
        super(activity, activity, zbc, rVar, k.f4053c);
        this.zbd = zbbj.zba();
    }

    public final Status getStatusFromIntent(Intent intent) {
        InterfaceC0558b o3;
        Status status = Status.f3929i;
        if (intent == null) {
            return status;
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        if (byteArrayExtra == null) {
            o3 = null;
        } else {
            o3 = AbstractC0832d.o(byteArrayExtra, creator);
        }
        Status status2 = (Status) o3;
        if (status2 == null) {
            return status;
        }
        return status2;
    }

    public final Task<Z.k> saveAccountLinkingToken(SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest) {
        boolean z3;
        boolean z4;
        F.h(saveAccountLinkingTokenRequest);
        new ArrayList();
        TextUtils.isEmpty(saveAccountLinkingTokenRequest.f3884e);
        String str = this.zbd;
        PendingIntent pendingIntent = saveAccountLinkingTokenRequest.f3881a;
        if (pendingIntent != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("Consent PendingIntent cannot be null", z3);
        String str2 = saveAccountLinkingTokenRequest.f3882b;
        F.a("Invalid tokenType", "auth_code".equals(str2));
        String str3 = saveAccountLinkingTokenRequest.f3883c;
        F.a("serviceId cannot be null or empty", !TextUtils.isEmpty(str3));
        ArrayList arrayList = saveAccountLinkingTokenRequest.d;
        if (arrayList != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        F.a("scopes cannot be null", z4);
        final SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest2 = new SaveAccountLinkingTokenRequest(pendingIntent, str2, str3, arrayList, str, saveAccountLinkingTokenRequest.f3885f);
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zbbi.zbg};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api.zbar
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zbaw zbawVar = zbaw.this;
                SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest3 = saveAccountLinkingTokenRequest2;
                zbau zbauVar = new zbau(zbawVar, (TaskCompletionSource) obj2);
                F.h(saveAccountLinkingTokenRequest3);
                ((zbad) ((zbx) obj).getService()).zbc(zbauVar, saveAccountLinkingTokenRequest3);
            }
        };
        a3.f245a = false;
        a3.f246b = 1535;
        return doRead(a3.a());
    }

    @Override // Z.h
    public final Task<m> savePassword(Z.l lVar) {
        F.h(lVar);
        final Z.l lVar2 = new Z.l(lVar.f2614a, this.zbd, lVar.f2616c);
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zbbi.zbe};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api.zbas
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zbaw zbawVar = zbaw.this;
                Z.l lVar3 = lVar2;
                zbav zbavVar = new zbav(zbawVar, (TaskCompletionSource) obj2);
                F.h(lVar3);
                ((zbad) ((zbx) obj).getService()).zbd(zbavVar, lVar3);
            }
        };
        a3.f245a = false;
        a3.f246b = 1536;
        return doRead(a3.a());
    }

    public zbaw(Context context, r rVar) {
        super(context, null, zbc, rVar, k.f4053c);
        this.zbd = zbbj.zba();
    }
}
