package com.google.android.recaptcha.internal;

import java.net.HttpURLConnection;
import kotlin.jvm.internal.e;
/* loaded from: classes.dex */
public final class zzex {
    private final zzfm zza;

    public zzex() {
        this(null, 1, null);
    }

    public final zzew zza(String str) {
        try {
            HttpURLConnection zza = this.zza.zza(str);
            zza.setRequestMethod("POST");
            zza.setDoOutput(true);
            zza.setRequestProperty("Content-Type", "application/x-protobuffer");
            return new zzew(zza);
        } catch (zzbd e3) {
            throw e3;
        } catch (Exception e4) {
            throw new zzbd(zzbb.zzc, zzba.zzai, e4.getMessage());
        }
    }

    public /* synthetic */ zzex(zzfm zzfmVar, int i3, e eVar) {
        this.zza = new zzfm();
    }
}
