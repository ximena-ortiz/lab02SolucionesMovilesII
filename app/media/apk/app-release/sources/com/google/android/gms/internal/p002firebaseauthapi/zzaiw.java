package com.google.android.gms.internal.p002firebaseauthapi;

import C1.AbstractC0046i;
import W0.z;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaiw  reason: invalid package */
/* loaded from: classes.dex */
public abstract class zzaiw implements Serializable, Iterable<Byte> {
    public static final zzaiw zza = new zzajh(zzaki.zzb);
    private static final zzajd zzb = new zzajg();
    private int zzc = 0;

    static {
        new zzaiy();
    }

    public static /* synthetic */ int zza(byte b3) {
        return b3 & 255;
    }

    public static zzaiw zzb(byte[] bArr) {
        return new zzajh(bArr);
    }

    public static zzajf zzc(int i3) {
        return new zzajf(i3);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i3 = this.zzc;
        if (i3 == 0) {
            int zzb2 = zzb();
            i3 = zzb(zzb2, 0, zzb2);
            if (i3 == 0) {
                i3 = 1;
            }
            this.zzc = i3;
        }
        return i3;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzaiz(this);
    }

    public final String toString() {
        String f3;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int zzb2 = zzb();
        if (zzb() <= 50) {
            f3 = zzamo.zza(this);
        } else {
            f3 = z.f(zzamo.zza(zza(0, 47)), "...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(zzb2);
        sb.append(" contents=\"");
        return z.h(sb, f3, "\">");
    }

    public abstract byte zza(int i3);

    public abstract zzaiw zza(int i3, int i4);

    public abstract void zza(zzaix zzaixVar);

    public abstract void zza(byte[] bArr, int i3, int i4, int i5);

    public abstract byte zzb(int i3);

    public abstract int zzb();

    public abstract int zzb(int i3, int i4, int i5);

    public abstract zzaji zzc();

    public final byte[] zzd() {
        int zzb2 = zzb();
        if (zzb2 == 0) {
            return zzaki.zzb;
        }
        byte[] bArr = new byte[zzb2];
        zza(bArr, 0, 0, zzb2);
        return bArr;
    }

    public static int zza(int i3, int i4, int i5) {
        int i6 = i4 - i3;
        if ((i3 | i4 | i6 | (i5 - i4)) < 0) {
            if (i3 >= 0) {
                if (i4 < i3) {
                    throw new IndexOutOfBoundsException(AbstractC0046i.d("Beginning index larger than ending index: ", i3, i4, ", "));
                }
                throw new IndexOutOfBoundsException(AbstractC0046i.d("End index: ", i4, i5, " >= "));
            }
            throw new IndexOutOfBoundsException(z.e("Beginning index: ", i3, " < 0"));
        }
        return i6;
    }

    public final int zza() {
        return this.zzc;
    }

    public static zzaiw zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    public static zzaiw zza(byte[] bArr, int i3, int i4) {
        zza(i3, i3 + i4, bArr.length);
        return new zzajh(zzb.zza(bArr, i3, i4));
    }

    public static zzaiw zza(String str) {
        return new zzajh(str.getBytes(zzaki.zza));
    }
}
