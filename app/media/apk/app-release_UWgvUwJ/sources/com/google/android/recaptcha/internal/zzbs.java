package com.google.android.recaptcha.internal;

import android.content.Context;
import e0.C0541e;
/* loaded from: classes.dex */
public final class zzbs {
    private final C0541e zza;

    public zzbs() {
        this.zza = C0541e.f4751b;
    }

    public final int zza(Context context) {
        int b3 = this.zza.b(context);
        if (b3 != 1 && b3 != 3 && b3 != 9) {
            return 3;
        }
        return 4;
    }

    public zzbs(C0541e c0541e) {
        this.zza = c0541e;
    }
}
