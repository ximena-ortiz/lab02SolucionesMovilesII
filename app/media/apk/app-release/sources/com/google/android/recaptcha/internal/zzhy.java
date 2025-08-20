package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k2.AbstractC0603f;
import k2.m;
import k2.o;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class zzhy {
    private List zza = o.f5324a;

    public final long zza(long[] jArr) {
        ArrayList arrayList;
        List list = this.zza;
        List R2 = AbstractC0603f.R(jArr);
        i.e(list, "<this>");
        if (R2 instanceof Collection) {
            List list2 = R2;
            arrayList = new ArrayList(list2.size() + list.size());
            arrayList.addAll(list);
            arrayList.addAll(list2);
        } else {
            arrayList = new ArrayList(list);
            m.T(arrayList, R2);
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                next = Long.valueOf(((Number) next).longValue() ^ ((Number) it.next()).longValue());
            }
            return ((Number) next).longValue();
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }

    public final void zzb(long[] jArr) {
        this.zza = AbstractC0603f.R(jArr);
    }
}
