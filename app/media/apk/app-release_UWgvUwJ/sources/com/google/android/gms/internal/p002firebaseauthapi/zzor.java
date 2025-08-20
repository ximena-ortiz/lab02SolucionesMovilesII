package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzor  reason: invalid package */
/* loaded from: classes.dex */
public final class zzor {
    public static final zzzn zza = zzzn.zza(new byte[0]);

    public static final zzzn zza(int i3) {
        return zzzn.zza(ByteBuffer.allocate(5).put((byte) 0).putInt(i3).array());
    }

    public static final zzzn zzb(int i3) {
        return zzzn.zza(ByteBuffer.allocate(5).put((byte) 1).putInt(i3).array());
    }
}
