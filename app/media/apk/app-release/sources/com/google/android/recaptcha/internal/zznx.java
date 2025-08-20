package com.google.android.recaptcha.internal;

import C1.AbstractC0046i;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zznx extends zzkr implements RandomAccess, zznj, zzor {
    private static final long[] zza;
    private static final zznx zzb;
    private long[] zzc;
    private int zzd;

    static {
        long[] jArr = new long[0];
        zza = jArr;
        zzb = new zznx(jArr, 0, false);
    }

    public zznx() {
        this(zza, 0, true);
    }

    public static zznx zzf() {
        return zzb;
    }

    private static int zzi(int i3) {
        return Math.max(((i3 * 3) / 2) + 1, 10);
    }

    private final String zzj(int i3) {
        return AbstractC0046i.d("Index:", i3, this.zzd, ", Size:");
    }

    private final void zzk(int i3) {
        if (i3 >= 0 && i3 < this.zzd) {
            return;
        }
        throw new IndexOutOfBoundsException(zzj(i3));
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i3, Object obj) {
        int i4;
        long longValue = ((Long) obj).longValue();
        zza();
        if (i3 >= 0 && i3 <= (i4 = this.zzd)) {
            int i5 = i3 + 1;
            long[] jArr = this.zzc;
            int length = jArr.length;
            if (i4 < length) {
                System.arraycopy(jArr, i3, jArr, i5, i4 - i3);
            } else {
                long[] jArr2 = new long[zzi(length)];
                System.arraycopy(this.zzc, 0, jArr2, 0, i3);
                System.arraycopy(this.zzc, i3, jArr2, i5, this.zzd - i3);
                this.zzc = jArr2;
            }
            this.zzc[i3] = longValue;
            this.zzd++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzj(i3));
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        byte[] bArr = zznl.zzb;
        collection.getClass();
        if (!(collection instanceof zznx)) {
            return super.addAll(collection);
        }
        zznx zznxVar = (zznx) collection;
        int i3 = zznxVar.zzd;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.zzd;
        if (f.API_PRIORITY_OTHER - i4 >= i3) {
            int i5 = i4 + i3;
            long[] jArr = this.zzc;
            if (i5 > jArr.length) {
                this.zzc = Arrays.copyOf(jArr, i5);
            }
            System.arraycopy(zznxVar.zzc, 0, this.zzc, this.zzd, zznxVar.zzd);
            this.zzd = i5;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zznx)) {
            return super.equals(obj);
        }
        zznx zznxVar = (zznx) obj;
        if (this.zzd != zznxVar.zzd) {
            return false;
        }
        long[] jArr = zznxVar.zzc;
        for (int i3 = 0; i3 < this.zzd; i3++) {
            if (this.zzc[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        zzk(i3);
        return Long.valueOf(this.zzc[i3]);
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.zzd; i4++) {
            long j3 = this.zzc[i4];
            byte[] bArr = zznl.zzb;
            i3 = (i3 * 31) + ((int) (j3 ^ (j3 >>> 32)));
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i3 = this.zzd;
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.zzc[i4] == longValue) {
                return i4;
            }
        }
        return -1;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i3) {
        int i4;
        zza();
        zzk(i3);
        long[] jArr = this.zzc;
        long j3 = jArr[i3];
        if (i3 < this.zzd - 1) {
            System.arraycopy(jArr, i3 + 1, jArr, i3, (i4 - i3) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        zza();
        if (i4 >= i3) {
            long[] jArr = this.zzc;
            System.arraycopy(jArr, i4, jArr, i3, this.zzd - i4);
            this.zzd -= i4 - i3;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i3, Object obj) {
        long longValue = ((Long) obj).longValue();
        zza();
        zzk(i3);
        long[] jArr = this.zzc;
        long j3 = jArr[i3];
        jArr[i3] = longValue;
        return Long.valueOf(j3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zznk
    public final /* bridge */ /* synthetic */ zznk zzd(int i3) {
        long[] copyOf;
        if (i3 >= this.zzd) {
            if (i3 == 0) {
                copyOf = zza;
            } else {
                copyOf = Arrays.copyOf(this.zzc, i3);
            }
            return new zznx(copyOf, this.zzd, true);
        }
        throw new IllegalArgumentException();
    }

    public final long zze(int i3) {
        zzk(i3);
        return this.zzc[i3];
    }

    public final void zzg(long j3) {
        zza();
        int i3 = this.zzd;
        int length = this.zzc.length;
        if (i3 == length) {
            long[] jArr = new long[zzi(length)];
            System.arraycopy(this.zzc, 0, jArr, 0, this.zzd);
            this.zzc = jArr;
        }
        long[] jArr2 = this.zzc;
        int i4 = this.zzd;
        this.zzd = i4 + 1;
        jArr2[i4] = j3;
    }

    public final void zzh(int i3) {
        int length = this.zzc.length;
        if (i3 <= length) {
            return;
        }
        if (length != 0) {
            while (length < i3) {
                length = zzi(length);
            }
            this.zzc = Arrays.copyOf(this.zzc, length);
            return;
        }
        this.zzc = new long[Math.max(i3, 10)];
    }

    private zznx(long[] jArr, int i3, boolean z3) {
        super(z3);
        this.zzc = jArr;
        this.zzd = i3;
    }

    @Override // com.google.android.recaptcha.internal.zzkr, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzg(((Long) obj).longValue());
        return true;
    }
}
