package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import k2.AbstractC0604g;
import kotlin.jvm.internal.i;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public final class zzfu {
    private Set zza;
    private Set zzb;
    private Long zzc;
    private int zzd;

    private static final boolean zzc(String str, Set set) {
        List<String> list;
        i.e(str, "<this>");
        String valueOf = String.valueOf(new char[]{'.'}[0]);
        int N2 = A2.i.N(0, str, valueOf, false);
        if (N2 != -1) {
            ArrayList arrayList = new ArrayList(10);
            int i3 = 0;
            do {
                arrayList.add(str.subSequence(i3, N2).toString());
                i3 = valueOf.length() + N2;
                N2 = A2.i.N(i3, str, valueOf, false);
            } while (N2 != -1);
            arrayList.add(str.subSequence(i3, str.length()).toString());
            list = arrayList;
        } else {
            list = AbstractC0644a.D(str.toString());
        }
        String str2 = "";
        for (String str3 : list) {
            String concat = str2.concat(String.valueOf(str3));
            if (set.contains(concat)) {
                return true;
            }
            str2 = concat.concat(".");
        }
        return false;
    }

    public final void zza(zzrv zzrvVar) {
        this.zza = AbstractC0604g.c0(zzrvVar.zzf().zzi());
        this.zzb = AbstractC0604g.c0(zzrvVar.zzg().zzi());
    }

    public final boolean zzb(String str) {
        Set set = this.zza;
        if (set != null && this.zzb != null) {
            if (set.isEmpty()) {
                return true;
            }
            Set set2 = this.zzb;
            i.c(set2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            if (zzc(str, set2)) {
                return false;
            }
            return zzc(str, set);
        }
        if (this.zzc == null) {
            this.zzc = Long.valueOf(System.currentTimeMillis());
        }
        this.zzd++;
        return true;
    }
}
