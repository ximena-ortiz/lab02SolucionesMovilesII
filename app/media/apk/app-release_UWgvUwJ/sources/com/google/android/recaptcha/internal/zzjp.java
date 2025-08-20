package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
final class zzjp extends zzjk {
    final /* synthetic */ Iterable zza;
    final /* synthetic */ int zzb;

    public zzjp(Iterable iterable, int i3) {
        this.zza = iterable;
        this.zzb = i3;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        boolean z3;
        Iterable iterable = this.zza;
        if (iterable instanceof List) {
            List list = (List) iterable;
            return list.subList(Math.min(list.size(), this.zzb), list.size()).iterator();
        }
        int i3 = this.zzb;
        Iterator it = iterable.iterator();
        it.getClass();
        if (i3 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        zzjf.zzb(z3, "numberToAdvance must be nonnegative");
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            it.next();
        }
        return new zzjo(this, it);
    }
}
