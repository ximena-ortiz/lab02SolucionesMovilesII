package com.google.android.gms.common.internal;

import android.accounts.Account;
import com.google.android.gms.common.api.Scope;
import e0.C0539c;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
/* renamed from: com.google.android.gms.common.internal.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0450l extends AbstractC0444f implements com.google.android.gms.common.api.g {
    private static volatile Executor zaa;
    private final C0447i zab;
    private final Set zac;
    private final Account zad;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC0450l(android.content.Context r10, android.os.Looper r11, int r12, com.google.android.gms.common.internal.C0447i r13, com.google.android.gms.common.api.internal.InterfaceC0421h r14, com.google.android.gms.common.api.internal.r r15) {
        /*
            r9 = this;
            java.lang.Object r0 = com.google.android.gms.common.internal.AbstractC0451m.f4138a
            monitor-enter(r0)
            com.google.android.gms.common.internal.P r1 = com.google.android.gms.common.internal.AbstractC0451m.f4139b     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L19
            com.google.android.gms.common.internal.P r1 = new com.google.android.gms.common.internal.P     // Catch: java.lang.Throwable -> L17
            android.content.Context r2 = r10.getApplicationContext()     // Catch: java.lang.Throwable -> L17
            android.os.Looper r3 = r10.getMainLooper()     // Catch: java.lang.Throwable -> L17
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L17
            com.google.android.gms.common.internal.AbstractC0451m.f4139b = r1     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r10 = move-exception
            goto L64
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            com.google.android.gms.common.internal.P r4 = com.google.android.gms.common.internal.AbstractC0451m.f4139b
            java.lang.Object r0 = e0.C0540d.f4749c
            com.google.android.gms.common.internal.F.h(r14)
            com.google.android.gms.common.internal.F.h(r15)
            com.google.android.gms.common.internal.t r6 = new com.google.android.gms.common.internal.t
            r6.<init>(r14)
            com.google.android.gms.common.internal.t r7 = new com.google.android.gms.common.internal.t
            r7.<init>(r15)
            java.lang.String r8 = r13.f4115e
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.zab = r13
            r10 = 0
            r9.zad = r10
            java.util.Set r10 = r13.f4113b
            java.util.Set r11 = r9.validateScopes(r10)
            java.util.Iterator r12 = r11.iterator()
        L46:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L61
            java.lang.Object r13 = r12.next()
            com.google.android.gms.common.api.Scope r13 = (com.google.android.gms.common.api.Scope) r13
            boolean r13 = r10.contains(r13)
            if (r13 == 0) goto L59
            goto L46
        L59:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Expanding scopes is not permitted, use implied scopes instead"
            r10.<init>(r11)
            throw r10
        L61:
            r9.zac = r11
            return
        L64:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.AbstractC0450l.<init>(android.content.Context, android.os.Looper, int, com.google.android.gms.common.internal.i, com.google.android.gms.common.api.internal.h, com.google.android.gms.common.api.internal.r):void");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Executor getBindServiceExecutor() {
        return null;
    }

    public final C0447i getClientSettings() {
        return this.zab;
    }

    public C0539c[] getRequiredFeatures() {
        return new C0539c[0];
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // com.google.android.gms.common.api.g
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        if (requiresSignIn()) {
            return this.zac;
        }
        return Collections.emptySet();
    }

    public Set<Scope> validateScopes(Set<Scope> set) {
        return set;
    }
}
