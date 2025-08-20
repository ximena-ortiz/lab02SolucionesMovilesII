package com.google.android.recaptcha.internal;

import j2.c;
import j2.g;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.i;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzfm {
    private final c zza;

    public zzfm() {
        int i3 = zzav.zza;
        this.zza = AbstractC0822g.o(zzfl.zza);
    }

    public final HttpURLConnection zza(String str) {
        if (((zzfk) ((g) this.zza).a()).zzb(str)) {
            URLConnection openConnection = new URL(str).openConnection();
            i.c(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            return (HttpURLConnection) openConnection;
        }
        throw new zzbd(zzbb.zzc, zzba.zzQ, null);
    }
}
