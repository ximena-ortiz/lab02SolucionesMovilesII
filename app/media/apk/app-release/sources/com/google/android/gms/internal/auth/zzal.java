package com.google.android.gms.internal.auth;

import V.a;
import android.accounts.Account;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.q;
/* loaded from: classes.dex */
public final class zzal {
    private static final Status zza = new Status(13, null, null, null);

    public final q addWorkAccount(o oVar, String str) {
        return ((I) oVar).f3967b.doWrite((l) new zzae(this, a.f1732a, oVar, str));
    }

    public final q removeWorkAccount(o oVar, Account account) {
        return ((I) oVar).f3967b.doWrite((l) new zzag(this, a.f1732a, oVar, account));
    }

    public final void setWorkAuthenticatorEnabled(o oVar, boolean z3) {
        setWorkAuthenticatorEnabledWithResult(oVar, z3);
    }

    public final q setWorkAuthenticatorEnabledWithResult(o oVar, boolean z3) {
        return ((I) oVar).f3967b.doWrite((l) new zzac(this, a.f1732a, oVar, z3));
    }
}
