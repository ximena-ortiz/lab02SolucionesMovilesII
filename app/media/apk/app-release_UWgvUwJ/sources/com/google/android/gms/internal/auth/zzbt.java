package com.google.android.gms.internal.auth;

import b0.C0342a;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.F;
/* loaded from: classes.dex */
public final class zzbt {
    public final q getSpatulaHeader(o oVar) {
        F.h(oVar);
        return ((I) oVar).f3967b.doWrite((l) new zzbs(this, oVar));
    }

    public final q performProxyRequest(o oVar, C0342a c0342a) {
        F.h(oVar);
        F.h(c0342a);
        return ((I) oVar).f3967b.doWrite((l) new zzbq(this, oVar, c0342a));
    }
}
