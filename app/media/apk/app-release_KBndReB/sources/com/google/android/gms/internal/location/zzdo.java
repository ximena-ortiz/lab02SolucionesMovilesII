package com.google.android.gms.internal.location;

import java.util.NoSuchElementException;
/* loaded from: classes.dex */
abstract class zzdo extends zzdv {
    private final int zza;
    private int zzb;

    public zzdo(int i3, int i4) {
        zzdm.zzb(i4, i3, "index");
        this.zza = i3;
        this.zzb = i4;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.zzb < this.zza;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.zzb > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (hasNext()) {
            int i3 = this.zzb;
            this.zzb = i3 + 1;
            return zza(i3);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.zzb;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i3 = this.zzb - 1;
            this.zzb = i3;
            return zza(i3);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.zzb - 1;
    }

    public abstract Object zza(int i3);
}
