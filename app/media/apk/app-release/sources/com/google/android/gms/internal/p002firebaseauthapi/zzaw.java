package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.AbstractMap;
import java.util.Objects;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaw  reason: invalid package */
/* loaded from: classes.dex */
final class zzaw extends zzaj {
    private final /* synthetic */ zzat zza;

    public zzaw(zzat zzatVar) {
        this.zza = zzatVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i3) {
        int i4;
        Object[] objArr;
        Object[] objArr2;
        i4 = this.zza.zzc;
        zzw.zza(i3, i4);
        objArr = this.zza.zzb;
        int i5 = i3 * 2;
        Object obj = objArr[i5];
        Objects.requireNonNull(obj);
        objArr2 = this.zza.zzb;
        Object obj2 = objArr2[i5 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i3;
        i3 = this.zza.zzc;
        return i3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzai
    public final boolean zze() {
        return true;
    }
}
