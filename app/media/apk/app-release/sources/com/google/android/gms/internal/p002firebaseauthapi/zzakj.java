package com.google.android.gms.internal.p002firebaseauthapi;

import C1.AbstractC0046i;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzakj  reason: invalid package */
/* loaded from: classes.dex */
public final class zzakj extends zzaiq<Integer> implements zzakn<Integer>, RandomAccess {
    private static final int[] zza;
    private int[] zzb;
    private int zzc;

    static {
        int[] iArr = new int[0];
        zza = iArr;
        new zzakj(iArr, 0, false);
    }

    public zzakj() {
        this(zza, 0, true);
    }

    private static int zze(int i3) {
        return Math.max(((i3 * 3) / 2) + 1, 10);
    }

    private final String zzf(int i3) {
        return AbstractC0046i.d("Index:", i3, this.zzc, ", Size:");
    }

    private final void zzg(int i3) {
        if (i3 >= 0 && i3 < this.zzc) {
            return;
        }
        throw new IndexOutOfBoundsException(zzf(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i3, Object obj) {
        int i4;
        int intValue = ((Integer) obj).intValue();
        zza();
        if (i3 >= 0 && i3 <= (i4 = this.zzc)) {
            int[] iArr = this.zzb;
            if (i4 < iArr.length) {
                System.arraycopy(iArr, i3, iArr, i3 + 1, i4 - i3);
            } else {
                int[] iArr2 = new int[zze(iArr.length)];
                System.arraycopy(this.zzb, 0, iArr2, 0, i3);
                System.arraycopy(this.zzb, i3, iArr2, i3 + 1, this.zzc - i3);
                this.zzb = iArr2;
            }
            this.zzb[i3] = intValue;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzf(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        zza();
        zzaki.zza(collection);
        if (!(collection instanceof zzakj)) {
            return super.addAll(collection);
        }
        zzakj zzakjVar = (zzakj) collection;
        int i3 = zzakjVar.zzc;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.zzc;
        if (f.API_PRIORITY_OTHER - i4 >= i3) {
            int i5 = i4 + i3;
            int[] iArr = this.zzb;
            if (i5 > iArr.length) {
                this.zzb = Arrays.copyOf(iArr, i5);
            }
            System.arraycopy(zzakjVar.zzb, 0, this.zzb, this.zzc, zzakjVar.zzc);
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
        if (!(obj instanceof zzakj)) {
            return super.equals(obj);
        }
        zzakj zzakjVar = (zzakj) obj;
        if (this.zzc != zzakjVar.zzc) {
            return false;
        }
        int[] iArr = zzakjVar.zzb;
        for (int i3 = 0; i3 < this.zzc; i3++) {
            if (this.zzb[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        return Integer.valueOf(zzb(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.zzc; i4++) {
            i3 = (i3 * 31) + this.zzb[i4];
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.zzb[i3] == intValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i3) {
        int i4;
        zza();
        zzg(i3);
        int[] iArr = this.zzb;
        int i5 = iArr[i3];
        if (i3 < this.zzc - 1) {
            System.arraycopy(iArr, i3 + 1, iArr, i3, (i4 - i3) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        zza();
        if (i4 >= i3) {
            int[] iArr = this.zzb;
            System.arraycopy(iArr, i4, iArr, i3, this.zzc - i4);
            this.zzc -= i4 - i3;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i3, Object obj) {
        int intValue = ((Integer) obj).intValue();
        zza();
        zzg(i3);
        int[] iArr = this.zzb;
        int i4 = iArr[i3];
        iArr[i3] = intValue;
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
    public final /* synthetic */ zzakn<Integer> zza(int i3) {
        int[] copyOf;
        if (i3 >= this.zzc) {
            if (i3 == 0) {
                copyOf = zza;
            } else {
                copyOf = Arrays.copyOf(this.zzb, i3);
            }
            return new zzakj(copyOf, this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final int zzb(int i3) {
        zzg(i3);
        return this.zzb[i3];
    }

    public final void zzc(int i3) {
        zza();
        int i4 = this.zzc;
        int[] iArr = this.zzb;
        if (i4 == iArr.length) {
            int[] iArr2 = new int[zze(iArr.length)];
            System.arraycopy(this.zzb, 0, iArr2, 0, this.zzc);
            this.zzb = iArr2;
        }
        int[] iArr3 = this.zzb;
        int i5 = this.zzc;
        this.zzc = i5 + 1;
        iArr3[i5] = i3;
    }

    public final void zzd(int i3) {
        int[] iArr = this.zzb;
        if (i3 <= iArr.length) {
            return;
        }
        if (iArr.length == 0) {
            this.zzb = new int[Math.max(i3, 10)];
            return;
        }
        int length = iArr.length;
        while (length < i3) {
            length = zze(length);
        }
        this.zzb = Arrays.copyOf(this.zzb, length);
    }

    private zzakj(int[] iArr, int i3, boolean z3) {
        super(z3);
        this.zzb = iArr;
        this.zzc = i3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zzc(((Integer) obj).intValue());
        return true;
    }
}
