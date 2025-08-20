package com.google.android.gms.internal.auth;
/* loaded from: classes.dex */
abstract class zzhk {
    public abstract int zza(int i3, byte[] bArr, int i4, int i5);

    public final boolean zzb(byte[] bArr, int i3, int i4) {
        if (zza(0, bArr, i3, i4) != 0) {
            return false;
        }
        return true;
    }
}
