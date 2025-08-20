package com.google.android.recaptcha.internal;

import B2.C;
import B2.E;
import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Timer;
import k2.n;
import k2.u;
import kotlin.jvm.internal.i;
/* loaded from: classes.dex */
public final class zzes implements zzeo {
    private static Timer zza;
    private final Context zzb;
    private final zzet zzc;
    private final C zzd;
    private final zzei zze;

    public zzes(Context context, zzet zzetVar, C c3) {
        zzei zzeiVar;
        this.zzb = context;
        this.zzc = zzetVar;
        this.zzd = c3;
        zzei zzeiVar2 = null;
        try {
            zzeiVar = zzei.zzd;
            zzeiVar = zzeiVar == null ? new zzei(context, null) : zzeiVar;
            zzei.zzd = zzeiVar;
            zzeiVar2 = zzeiVar;
        } catch (Exception unused) {
        }
        this.zze = zzeiVar2;
        zzh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [z2.c, java.lang.Object, l2.d] */
    public final void zzg() {
        ArrayList<List> arrayList;
        n nVar;
        zzei zzeiVar;
        zztx zzk;
        int zzN;
        int i3;
        int i4;
        zzei zzeiVar2 = this.zze;
        if (zzeiVar2 != null) {
            List zzd = zzeiVar2.zzd();
            i.e(zzd, "<this>");
            if ((zzd instanceof RandomAccess) && (zzd instanceof List)) {
                List list = zzd;
                int size = list.size();
                int i5 = size / 20;
                if (size % 20 == 0) {
                    i4 = 0;
                } else {
                    i4 = 1;
                }
                arrayList = new ArrayList(i5 + i4);
                for (int i6 = 0; i6 >= 0 && i6 < size; i6 += 20) {
                    int i7 = size - i6;
                    if (20 <= i7) {
                        i7 = 20;
                    }
                    ArrayList arrayList2 = new ArrayList(i7);
                    for (int i8 = 0; i8 < i7; i8++) {
                        arrayList2.add(list.get(i8 + i6));
                    }
                    arrayList.add(arrayList2);
                }
            } else {
                arrayList = new ArrayList();
                Iterator iterator = zzd.iterator();
                i.e(iterator, "iterator");
                if (!iterator.hasNext()) {
                    nVar = n.f5323a;
                } else {
                    u uVar = new u(iterator, null);
                    ?? obj = new Object();
                    obj.f6309c = uVar.create(obj, obj);
                    nVar = obj;
                }
                while (nVar.hasNext()) {
                    arrayList.add((List) nVar.next());
                }
            }
            for (List<zzej> list2 : arrayList) {
                zzrd zzi = zzrf.zzi();
                ArrayList arrayList3 = new ArrayList();
                for (zzej zzejVar : list2) {
                    try {
                        zzk = zztx.zzk(zzkh.zzg().zzj(zzejVar.zzc()));
                        zzN = zzk.zzN();
                        i3 = zzN - 1;
                    } catch (Exception unused) {
                        zzei zzeiVar3 = this.zze;
                        if (zzeiVar3 != null) {
                            zzeiVar3.zzf(zzejVar);
                        }
                    }
                    if (zzN != 0) {
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    throw new RuntimeException();
                                }
                            } else {
                                zzi.zzr(zzk.zzg());
                            }
                        } else {
                            zzi.zzq(zzk.zzf());
                        }
                        arrayList3.add(zzejVar);
                    } else {
                        throw null;
                    }
                }
                if (zzi.zzf() + zzi.zze() != 0) {
                    if (this.zzc.zza(((zzrf) zzi.zzk()).zzd()) && (zzeiVar = this.zze) != null) {
                        zzeiVar.zza(arrayList3);
                    }
                }
            }
        }
    }

    private final void zzh() {
        if (zza == null) {
            Timer timer = new Timer();
            zza = timer;
            timer.schedule(new zzep(this), 120000L, 120000L);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzeo
    public final void zza(zztx zztxVar) {
        E.p(this.zzd, new zzer(this, zztxVar, null));
        zzh();
    }
}
