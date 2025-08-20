package com.google.android.recaptcha.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import k2.r;
import kotlin.jvm.internal.j;
import u2.a;
/* loaded from: classes.dex */
final class zzat extends j implements a {
    public static final zzat zza = new zzat();

    public zzat() {
        super(0);
    }

    public static final Map zza() {
        Map map;
        map = zzav.zzc;
        LinkedHashMap linkedHashMap = new LinkedHashMap(r.D(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((zzaw) entry.getValue()).zzb());
        }
        return linkedHashMap;
    }

    @Override // u2.a
    public final /* bridge */ /* synthetic */ Object invoke() {
        return zza();
    }
}
