package com.google.android.gms.internal.p001authapi;

import W.b;
import Y.a;
import android.app.PendingIntent;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.internal.F;
/* renamed from: com.google.android.gms.internal.auth-api.zbl  reason: invalid package */
/* loaded from: classes.dex */
public final class zbl {
    public final q delete(o oVar, Credential credential) {
        F.i(oVar, "client must not be null");
        F.i(credential, "credential must not be null");
        return ((I) oVar).f3967b.doWrite((l) new zbi(this, oVar, credential));
    }

    public final q disableAutoSignIn(o oVar) {
        F.i(oVar, "client must not be null");
        return ((I) oVar).f3967b.doWrite((l) new zbj(this, oVar));
    }

    public final PendingIntent getHintPickerIntent(o oVar, HintRequest hintRequest) {
        F.i(oVar, "client must not be null");
        F.i(hintRequest, "request must not be null");
        i iVar = b.f1761a;
        throw new UnsupportedOperationException();
    }

    public final q request(o oVar, a aVar) {
        F.i(oVar, "client must not be null");
        F.i(aVar, "request must not be null");
        return ((I) oVar).f3967b.doRead((l) new zbg(this, oVar, aVar));
    }

    public final q save(o oVar, Credential credential) {
        F.i(oVar, "client must not be null");
        F.i(credential, "credential must not be null");
        return ((I) oVar).f3967b.doWrite((l) new zbh(this, oVar, credential));
    }
}
