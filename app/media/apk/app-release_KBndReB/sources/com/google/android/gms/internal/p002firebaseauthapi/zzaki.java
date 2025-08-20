package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaki  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaki {
    static final Charset zza;
    public static final byte[] zzb;

    static {
        Charset.forName("US-ASCII");
        zza = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        zzb = bArr;
        ByteBuffer.wrap(bArr);
        zzaji.zza(bArr, 0, bArr.length, false);
    }

    public static int zza(long j3) {
        return (int) (j3 ^ (j3 >>> 32));
    }

    public static int zza(boolean z3) {
        return z3 ? 1231 : 1237;
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        int zza2 = zza(length, bArr, 0, length);
        if (zza2 == 0) {
            return 1;
        }
        return zza2;
    }

    public static int zza(int i3, byte[] bArr, int i4, int i5) {
        for (int i6 = i4; i6 < i4 + i5; i6++) {
            i3 = (i3 * 31) + bArr[i6];
        }
        return i3;
    }

    public static <T> T zza(T t2) {
        t2.getClass();
        return t2;
    }

    public static <T> T zza(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    public static boolean zza(zzaln zzalnVar) {
        boolean z3 = zzalnVar instanceof zzaio;
        return false;
    }
}
