package com.google.android.gms.internal.p002firebaseauthapi;

import C1.AbstractC0046i;
import com.google.android.gms.common.api.f;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzake  reason: invalid package */
/* loaded from: classes.dex */
public final class zzake extends zzaiq<Float> implements zzakn<Float>, RandomAccess {
    private static final float[] zza;
    private float[] zzb;
    private int zzc;

    static {
        float[] fArr = new float[0];
        zza = fArr;
        new zzake(fArr, 0, false);
    }

    public zzake() {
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
        float floatValue = ((Float) obj).floatValue();
        zza();
        if (i3 >= 0 && i3 <= (i4 = this.zzc)) {
            float[] fArr = this.zzb;
            if (i4 < fArr.length) {
                System.arraycopy(fArr, i3, fArr, i3 + 1, i4 - i3);
            } else {
                float[] fArr2 = new float[zzd(fArr.length)];
                System.arraycopy(this.zzb, 0, fArr2, 0, i3);
                System.arraycopy(this.zzb, i3, fArr2, i3 + 1, this.zzc - i3);
                this.zzb = fArr2;
            }
            this.zzb[i3] = floatValue;
            this.zzc++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(zze(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        zza();
        zzaki.zza(collection);
        if (!(collection instanceof zzake)) {
            return super.addAll(collection);
        }
        zzake zzakeVar = (zzake) collection;
        int i3 = zzakeVar.zzc;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.zzc;
        if (f.API_PRIORITY_OTHER - i4 >= i3) {
            int i5 = i4 + i3;
            float[] fArr = this.zzb;
            if (i5 > fArr.length) {
                this.zzb = Arrays.copyOf(fArr, i5);
            }
            System.arraycopy(zzakeVar.zzb, 0, this.zzb, this.zzc, zzakeVar.zzc);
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
        if (!(obj instanceof zzake)) {
            return super.equals(obj);
        }
        zzake zzakeVar = (zzake) obj;
        if (this.zzc != zzakeVar.zzc) {
            return false;
        }
        float[] fArr = zzakeVar.zzb;
        for (int i3 = 0; i3 < this.zzc; i3++) {
            if (Float.floatToIntBits(this.zzb[i3]) != Float.floatToIntBits(fArr[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i3) {
        return Float.valueOf(zzb(i3));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.zzc; i4++) {
            i3 = (i3 * 31) + Float.floatToIntBits(this.zzb[i4]);
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.zzb[i3] == floatValue) {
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
        float[] fArr = this.zzb;
        float f3 = fArr[i3];
        if (i3 < this.zzc - 1) {
            System.arraycopy(fArr, i3 + 1, fArr, i3, (i4 - i3) - 1);
        }
        this.zzc--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        zza();
        if (i4 >= i3) {
            float[] fArr = this.zzb;
            System.arraycopy(fArr, i4, fArr, i3, this.zzc - i4);
            this.zzc -= i4 - i3;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i3, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        zza();
        zzf(i3);
        float[] fArr = this.zzb;
        float f3 = fArr[i3];
        fArr[i3] = floatValue;
        return Float.valueOf(f3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzakn
    public final /* synthetic */ zzakn<Float> zza(int i3) {
        if (i3 >= this.zzc) {
            return new zzake(i3 == 0 ? zza : Arrays.copyOf(this.zzb, i3), this.zzc, true);
        }
        throw new IllegalArgumentException();
    }

    public final float zzb(int i3) {
        zzf(i3);
        return this.zzb[i3];
    }

    public final void zzc(int i3) {
        float[] fArr = this.zzb;
        if (i3 <= fArr.length) {
            return;
        }
        if (fArr.length == 0) {
            this.zzb = new float[Math.max(i3, 10)];
            return;
        }
        int length = fArr.length;
        while (length < i3) {
            length = zzd(length);
        }
        this.zzb = Arrays.copyOf(this.zzb, length);
    }

    private zzake(float[] fArr, int i3, boolean z3) {
        super(z3);
        this.zzb = fArr;
        this.zzc = i3;
    }

    public final void zza(float f3) {
        zza();
        int i3 = this.zzc;
        float[] fArr = this.zzb;
        if (i3 == fArr.length) {
            float[] fArr2 = new float[zzd(fArr.length)];
            System.arraycopy(this.zzb, 0, fArr2, 0, this.zzc);
            this.zzb = fArr2;
        }
        float[] fArr3 = this.zzb;
        int i4 = this.zzc;
        this.zzc = i4 + 1;
        fArr3[i4] = f3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        zza(((Float) obj).floatValue());
        return true;
    }
}
