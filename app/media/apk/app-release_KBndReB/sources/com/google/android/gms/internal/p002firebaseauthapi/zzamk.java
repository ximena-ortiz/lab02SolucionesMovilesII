package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.Map;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzamk  reason: invalid package */
/* loaded from: classes.dex */
final class zzamk implements Iterator {
    private int zza;
    private boolean zzb;
    private Iterator zzc;
    private final /* synthetic */ zzamh zzd;

    private final Iterator zza() {
        Map map;
        if (this.zzc == null) {
            map = this.zzd.zzc;
            this.zzc = map.entrySet().iterator();
        }
        return this.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i3;
        Map map;
        int i4 = this.zza + 1;
        i3 = this.zzd.zzb;
        if (i4 >= i3) {
            map = this.zzd.zzc;
            if (map.isEmpty() || !zza().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i3;
        Object[] objArr;
        this.zzb = true;
        int i4 = this.zza + 1;
        this.zza = i4;
        i3 = this.zzd.zzb;
        if (i4 < i3) {
            objArr = this.zzd.zza;
            return (zzaml) objArr[this.zza];
        }
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i3;
        if (this.zzb) {
            this.zzb = false;
            this.zzd.zzg();
            int i4 = this.zza;
            i3 = this.zzd.zzb;
            if (i4 < i3) {
                zzamh zzamhVar = this.zzd;
                int i5 = this.zza;
                this.zza = i5 - 1;
                zzamhVar.zzb(i5);
                return;
            }
            zza().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }

    private zzamk(zzamh zzamhVar) {
        this.zzd = zzamhVar;
        this.zza = -1;
    }
}
