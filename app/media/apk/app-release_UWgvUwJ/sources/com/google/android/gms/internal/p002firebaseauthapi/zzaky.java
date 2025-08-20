package com.google.android.gms.internal.p002firebaseauthapi;

import C1.AbstractC0046i;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaky  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaky extends zzaiq<Long> implements zzakn<Long>, RandomAccess {
    private static final long[] zza;
    private long[] zzb;
    private int zzc;

    static {
        long[] jArr = new long[0];
        zza = jArr;
        new zzaky(jArr, 0, false);
    }

    public zzaky() {
        this(zza, 0, true);
    }

    private static int zzd(int i3) {
        return Math.max(((i3 * 3) / 2) + 1, 10);
    }

    private final String zze(int i3) {
        return AbstractC0046i.d("Index:", i3, this.zzc, ", Size:");
    }

    private final void zzf(int i3) {
        if (i3 >= 0 && i3 < this.zzc) {
            return;
        }
        throw new IndexOutOfBoundsException(zze(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i3, Object obj) {
        int i4;
        long longValue = ((Long) obj).longValue();
        zza();
        if (i3 >= 0 && i3 <= (i4 = this.zzc)) {
            long[] jArr = this.zzb;
            if (i4 < jArr.length) {
                System.arraycopy(jArr, i3, jArr, i3 + 1, i4 - i3);
            } else {
                long[] jArr2 = new long[zzd(jArr.length)];
                System.arraycopy(this.zzb, 0, jArr2, 0, i3);
                System.arraycopy(this.zzb, i3, jArr2, i3 + 1, this.zzc - i3);
                this.zzb = jArr2;
            }
            this.zzb[i3] = longValue;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zze(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        zza();
        zzaki.zza(collection);
        if (!(collection instanceof zzaky)) {
            return super.addAll(collection);
        }
        zzaky zzakyVar = (zzaky) collection;
        int i3 = zzakyVar.zzc;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.zzc;
        if (f.API_PRIORITY_OTHER - i4 >= i3) {
            int i5 = i4 + i3;
            long[] jArr = this.zzb;
            if (i5 > jArr.length) {
                this.zzb = Arrays.copyOf(jArr, i5);
            }
            System.arraycopy(zzakyVar.zzb, 0, this.zzb, this.zzc, zzakyVar.zzc);
            this.zzc = i5;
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaky)) {
            return super.equals(obj);
        }
        zzaky zzakyVar = (zzaky) obj;
        if (this.zzc != zzakyVar.zzc) {
            return false;
        }
        long[] jArr = zzakyVar.zzb;
        for (int i3 = 0; i3 < this.zzc; i3++) {
            if (this.zzb[i3] != jArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        return Long.valueOf(zzb(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.zzc; i4++) {
            i3 = (i3 * 31) + zzaki.zza(this.zzb[i4]);
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.zzb[i3] == longValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i3) {
        int i4;
        zza();
        zzf(i3);
        long[] jArr = this.zzb;
        long j3 = jArr[i3];
        if (i3 < this.zzc - 1) {
            System.arraycopy(jArr, i3 + 1, jArr, i3, (i4 - i3) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        zza();
        if (i4 >= i3) {
            long[] jArr = this.zzb;
            System.arraycopy(jArr, i4, jArr, i3, this.zzc - i4);
            this.zzc -= i4 - i3;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i3, Object obj) {
        long longValue = ((Long) obj).longValue();
        zza();
        zzf(i3);
        long[] jArr = this.zzb;
        long j3 = jArr[i3];
        jArr[i3] = longValue;
        return Long.valueOf(j3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
    public final /* synthetic */ zzakn<Long> zza(int i3) {
        if (i3 >= this.zzc) {
            return new zzaky(i3 == 0 ? zza : Arrays.copyOf(this.zzb, i3), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final long zzb(int i3) {
        zzf(i3);
        return this.zzb[i3];
    }

    public final void zzc(int i3) {
        long[] jArr = this.zzb;
        if (i3 <= jArr.length) {
            return;
        }
        if (jArr.length == 0) {
            this.zzb = new long[Math.max(i3, 10)];
            return;
        }
        int length = jArr.length;
        while (length < i3) {
            length = zzd(length);
        }
        this.zzb = Arrays.copyOf(this.zzb, length);
    }

    private zzaky(long[] jArr, int i3, boolean z3) {
        super(z3);
        this.zzb = jArr;
        this.zzc = i3;
    }

    public final void zza(long j3) {
        zza();
        int i3 = this.zzc;
        long[] jArr = this.zzb;
        if (i3 == jArr.length) {
            long[] jArr2 = new long[zzd(jArr.length)];
            System.arraycopy(this.zzb, 0, jArr2, 0, this.zzc);
            this.zzb = jArr2;
        }
        long[] jArr3 = this.zzb;
        int i4 = this.zzc;
        this.zzc = i4 + 1;
        jArr3[i4] = j3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Long) obj).longValue());
        return true;
    }
}
