package com.google.android.gms.internal.p002firebaseauthapi;

import C1.AbstractC0046i;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaiu  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaiu extends zzaiq<Boolean> implements zzakn<Boolean>, RandomAccess {
    private static final boolean[] zza;
    private boolean[] zzb;
    private int zzc;

    static {
        boolean[] zArr = new boolean[0];
        zza = zArr;
        new zzaiu(zArr, 0, false);
    }

    public zzaiu() {
        this(zza, 0, true);
    }

    private static int zzc(int i3) {
        return Math.max(((i3 * 3) / 2) + 1, 10);
    }

    private final String zzd(int i3) {
        return AbstractC0046i.d("Index:", i3, this.zzc, ", Size:");
    }

    private final void zze(int i3) {
        if (i3 >= 0 && i3 < this.zzc) {
            return;
        }
        throw new IndexOutOfBoundsException(zzd(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i3, Object obj) {
        int i4;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zza();
        if (i3 >= 0 && i3 <= (i4 = this.zzc)) {
            boolean[] zArr = this.zzb;
            if (i4 < zArr.length) {
                System.arraycopy(zArr, i3, zArr, i3 + 1, i4 - i3);
            } else {
                boolean[] zArr2 = new boolean[zzc(zArr.length)];
                System.arraycopy(this.zzb, 0, zArr2, 0, i3);
                System.arraycopy(this.zzb, i3, zArr2, i3 + 1, this.zzc - i3);
                this.zzb = zArr2;
            }
            this.zzb[i3] = booleanValue;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zzd(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        zza();
        zzaki.zza(collection);
        if (!(collection instanceof zzaiu)) {
            return super.addAll(collection);
        }
        zzaiu zzaiuVar = (zzaiu) collection;
        int i3 = zzaiuVar.zzc;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.zzc;
        if (f.API_PRIORITY_OTHER - i4 >= i3) {
            int i5 = i4 + i3;
            boolean[] zArr = this.zzb;
            if (i5 > zArr.length) {
                this.zzb = Arrays.copyOf(zArr, i5);
            }
            System.arraycopy(zzaiuVar.zzb, 0, this.zzb, this.zzc, zzaiuVar.zzc);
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
        if (!(obj instanceof zzaiu)) {
            return super.equals(obj);
        }
        zzaiu zzaiuVar = (zzaiu) obj;
        if (this.zzc != zzaiuVar.zzc) {
            return false;
        }
        boolean[] zArr = zzaiuVar.zzb;
        for (int i3 = 0; i3 < this.zzc; i3++) {
            if (this.zzb[i3] != zArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        return Boolean.valueOf(zzb(i3));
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
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.zzb[i3] == booleanValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i3) {
        int i4;
        zza();
        zze(i3);
        boolean[] zArr = this.zzb;
        boolean z3 = zArr[i3];
        if (i3 < this.zzc - 1) {
            System.arraycopy(zArr, i3 + 1, zArr, i3, (i4 - i3) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        zza();
        if (i4 >= i3) {
            boolean[] zArr = this.zzb;
            System.arraycopy(zArr, i4, zArr, i3, this.zzc - i4);
            this.zzc -= i4 - i3;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i3, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        zza();
        zze(i3);
        boolean[] zArr = this.zzb;
        boolean z3 = zArr[i3];
        zArr[i3] = booleanValue;
        return Boolean.valueOf(z3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
    public final /* synthetic */ zzakn<Boolean> zza(int i3) {
        if (i3 >= this.zzc) {
            return new zzaiu(i3 == 0 ? zza : Arrays.copyOf(this.zzb, i3), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final boolean zzb(int i3) {
        zze(i3);
        return this.zzb[i3];
    }

    private zzaiu(boolean[] zArr, int i3, boolean z3) {
        super(z3);
        this.zzb = zArr;
        this.zzc = i3;
    }

    public final void zza(boolean z3) {
        zza();
        int i3 = this.zzc;
        boolean[] zArr = this.zzb;
        if (i3 == zArr.length) {
            boolean[] zArr2 = new boolean[zzc(zArr.length)];
            System.arraycopy(this.zzb, 0, zArr2, 0, this.zzc);
            this.zzb = zArr2;
        }
        boolean[] zArr3 = this.zzb;
        int i4 = this.zzc;
        this.zzc = i4 + 1;
        zArr3[i4] = z3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Boolean) obj).booleanValue());
        return true;
    }
}
