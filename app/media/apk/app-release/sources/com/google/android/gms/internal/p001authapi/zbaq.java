package com.google.android.gms.internal.p001authapi;

import C1.E;
import Z.q;
import android.accounts.Account;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
import f0.InterfaceC0558b;
import java.util.ArrayList;
import x0.AbstractC0832d;
/* renamed from: com.google.android.gms.internal.auth-api.zbaq  reason: invalid package */
/* loaded from: classes.dex */
public final class zbaq extends l {
    private static final h zba;
    private static final a zbb;
    private static final i zbc;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zba = obj;
        zbao zbaoVar = new zbao();
        zbb = zbaoVar;
        zbc = new i("Auth.Api.Identity.Authorization.API", zbaoVar, obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zbaq(android.app.Activity r7, Z.q r8) {
        /*
            r6 = this;
            com.google.android.gms.common.api.i r3 = com.google.android.gms.internal.p001authapi.zbaq.zbc
            java.lang.String r8 = r8.f2628a
            if (r8 == 0) goto L9
            com.google.android.gms.common.internal.F.e(r8)
        L9:
            java.lang.String r8 = com.google.android.gms.internal.p001authapi.zbbj.zba()
            com.google.android.gms.common.internal.F.e(r8)
            Z.q r4 = new Z.q
            r4.<init>(r8)
            com.google.android.gms.common.api.k r5 = com.google.android.gms.common.api.k.f4053c
            r0 = r6
            r1 = r7
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p001authapi.zbaq.<init>(android.app.Activity, Z.q):void");
    }

    public final Task<Z.a> authorize(AuthorizationRequest authorizationRequest) {
        boolean z3;
        String str;
        Account account;
        boolean z4;
        boolean z5;
        boolean z6;
        String str2;
        boolean z7;
        F.h(authorizationRequest);
        ArrayList arrayList = authorizationRequest.f3874a;
        if (arrayList != null && !arrayList.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("requestedScopes cannot be null or empty", z3);
        String str3 = null;
        String str4 = authorizationRequest.f3878f;
        if (str4 != null) {
            F.e(str4);
            str = str4;
        } else {
            str = null;
        }
        Account account2 = authorizationRequest.f3877e;
        if (account2 != null) {
            account = account2;
        } else {
            account = null;
        }
        boolean z8 = authorizationRequest.d;
        String str5 = authorizationRequest.f3875b;
        if (z8 && str5 != null) {
            z4 = true;
            str3 = str5;
        } else {
            z4 = false;
        }
        if (authorizationRequest.f3876c && str5 != null) {
            if (str3 == null || str3.equals(str5)) {
                z7 = true;
            } else {
                z7 = false;
            }
            F.a("two different server client ids provided", z7);
            z6 = authorizationRequest.f3880j;
            str2 = str5;
            z5 = true;
        } else {
            z5 = false;
            z6 = false;
            str2 = str3;
        }
        final AuthorizationRequest authorizationRequest2 = new AuthorizationRequest(arrayList, str2, z5, z4, account, str, ((q) getApiOptions()).f2628a, z6);
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zbbi.zbc};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api.zban
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zbaq zbaqVar = zbaq.this;
                AuthorizationRequest authorizationRequest3 = authorizationRequest2;
                zbap zbapVar = new zbap(zbaqVar, (TaskCompletionSource) obj2);
                F.h(authorizationRequest3);
                ((zbaa) ((zbw) obj).getService()).zbc(zbapVar, authorizationRequest3);
            }
        };
        a3.f245a = false;
        a3.f246b = 1534;
        return doRead(a3.a());
    }

    public final Z.a getAuthorizationResultFromIntent(Intent intent) {
        InterfaceC0558b o3;
        Status status = Status.f3929i;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            InterfaceC0558b interfaceC0558b = null;
            if (byteArrayExtra == null) {
                o3 = null;
            } else {
                o3 = AbstractC0832d.o(byteArrayExtra, creator);
            }
            Status status2 = (Status) o3;
            if (status2 != null) {
                if (status2.h()) {
                    Parcelable.Creator<Z.a> creator2 = Z.a.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("authorization_result");
                    if (byteArrayExtra2 != null) {
                        interfaceC0558b = AbstractC0832d.o(byteArrayExtra2, creator2);
                    }
                    Z.a aVar = (Z.a) interfaceC0558b;
                    if (aVar != null) {
                        return aVar;
                    }
                    throw new j(status);
                }
                throw new j(status2);
            }
            throw new j(Status.f3931k);
        }
        throw new j(status);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zbaq(android.content.Context r7, Z.q r8) {
        /*
            r6 = this;
            com.google.android.gms.common.api.i r3 = com.google.android.gms.internal.p001authapi.zbaq.zbc
            java.lang.String r8 = r8.f2628a
            if (r8 == 0) goto L9
            com.google.android.gms.common.internal.F.e(r8)
        L9:
            java.lang.String r8 = com.google.android.gms.internal.p001authapi.zbbj.zba()
            com.google.android.gms.common.internal.F.e(r8)
            Z.q r4 = new Z.q
            r4.<init>(r8)
            com.google.android.gms.common.api.k r5 = com.google.android.gms.common.api.k.f4053c
            r2 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p001authapi.zbaq.<init>(android.content.Context, Z.q):void");
    }
}
