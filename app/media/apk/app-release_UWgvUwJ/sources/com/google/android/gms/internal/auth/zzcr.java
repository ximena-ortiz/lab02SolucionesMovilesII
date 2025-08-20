package com.google.android.gms.internal.auth;

import android.net.Uri;
import i.C0576b;
import i.k;
/* loaded from: classes.dex */
public final class zzcr {
    private static final C0576b zza = new k();

    public static synchronized Uri zza(String str) {
        synchronized (zzcr.class) {
            C0576b c0576b = zza;
            Uri uri = (Uri) c0576b.getOrDefault("com.google.android.gms.auth_account", null);
            if (uri == null) {
                Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
                c0576b.put("com.google.android.gms.auth_account", parse);
                return parse;
            }
            return uri;
        }
    }
}
