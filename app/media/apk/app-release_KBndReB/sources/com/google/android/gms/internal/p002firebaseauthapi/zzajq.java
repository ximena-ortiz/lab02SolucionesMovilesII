package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajq  reason: invalid package */
/* loaded from: classes.dex */
public final class zzajq implements zzanm {
    private final zzajo zza;

    private zzajq(zzajo zzajoVar) {
        zzajo zzajoVar2 = (zzajo) zzaki.zza(zzajoVar, "output");
        this.zza = zzajoVar2;
        zzajoVar2.zza = this;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final int zza() {
        return 1;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzb(int i3, List<Double> list, boolean z3) {
        int i4 = 0;
        if (!(list instanceof zzajt)) {
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += zzajo.zza(list.get(i6).doubleValue());
                }
                this.zza.zzl(i5);
                while (i4 < list.size()) {
                    this.zza.zzb(list.get(i4).doubleValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                this.zza.zzb(i3, list.get(i4).doubleValue());
                i4++;
            }
            return;
        }
        zzajt zzajtVar = (zzajt) list;
        if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < zzajtVar.size(); i8++) {
                i7 += zzajo.zza(zzajtVar.zzb(i8));
            }
            this.zza.zzl(i7);
            while (i4 < zzajtVar.size()) {
                this.zza.zzb(zzajtVar.zzb(i4));
                i4++;
            }
            return;
        }
        while (i4 < zzajtVar.size()) {
            this.zza.zzb(i3, zzajtVar.zzb(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzc(int i3, List<Integer> list, boolean z3) {
        int i4 = 0;
        if (!(list instanceof zzakj)) {
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += zzajo.zza(list.get(i6).intValue());
                }
                this.zza.zzl(i5);
                while (i4 < list.size()) {
                    this.zza.zzj(list.get(i4).intValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                this.zza.zzh(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        zzakj zzakjVar = (zzakj) list;
        if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < zzakjVar.size(); i8++) {
                i7 += zzajo.zza(zzakjVar.zzb(i8));
            }
            this.zza.zzl(i7);
            while (i4 < zzakjVar.size()) {
                this.zza.zzj(zzakjVar.zzb(i4));
                i4++;
            }
            return;
        }
        while (i4 < zzakjVar.size()) {
            this.zza.zzh(i3, zzakjVar.zzb(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzd(int i3, List<Integer> list, boolean z3) {
        int i4 = 0;
        if (!(list instanceof zzakj)) {
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += zzajo.zzb(list.get(i6).intValue());
                }
                this.zza.zzl(i5);
                while (i4 < list.size()) {
                    this.zza.zzi(list.get(i4).intValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                this.zza.zzg(i3, list.get(i4).intValue());
                i4++;
            }
            return;
        }
        zzakj zzakjVar = (zzakj) list;
        if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < zzakjVar.size(); i8++) {
                i7 += zzajo.zzb(zzakjVar.zzb(i8));
            }
            this.zza.zzl(i7);
            while (i4 < zzakjVar.size()) {
                this.zza.zzi(zzakjVar.zzb(i4));
                i4++;
            }
            return;
        }
        while (i4 < zzakjVar.size()) {
            this.zza.zzg(i3, zzakjVar.zzb(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zze(int i3, List<Long> list, boolean z3) {
        int i4 = 0;
        if (!(list instanceof zzaky)) {
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += zzajo.zza(list.get(i6).longValue());
                }
                this.zza.zzl(i5);
                while (i4 < list.size()) {
                    this.zza.zzf(list.get(i4).longValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                this.zza.zzf(i3, list.get(i4).longValue());
                i4++;
            }
            return;
        }
        zzaky zzakyVar = (zzaky) list;
        if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < zzakyVar.size(); i8++) {
                i7 += zzajo.zza(zzakyVar.zzb(i8));
            }
            this.zza.zzl(i7);
            while (i4 < zzakyVar.size()) {
                this.zza.zzf(zzakyVar.zzb(i4));
                i4++;
            }
            return;
        }
        while (i4 < zzakyVar.size()) {
            this.zza.zzf(i3, zzakyVar.zzb(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzf(int i3, List<Float> list, boolean z3) {
        int i4 = 0;
        if (!(list instanceof zzake)) {
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += zzajo.zza(list.get(i6).floatValue());
                }
                this.zza.zzl(i5);
                while (i4 < list.size()) {
                    this.zza.zzb(list.get(i4).floatValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                this.zza.zzb(i3, list.get(i4).floatValue());
                i4++;
            }
            return;
        }
        zzake zzakeVar = (zzake) list;
        if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < zzakeVar.size(); i8++) {
                i7 += zzajo.zza(zzakeVar.zzb(i8));
            }
            this.zza.zzl(i7);
            while (i4 < zzakeVar.size()) {
                this.zza.zzb(zzakeVar.zzb(i4));
                i4++;
            }
            return;
        }
        while (i4 < zzakeVar.size()) {
            this.zza.zzb(i3, zzakeVar.zzb(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzg(int i3, List<Integer> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakjVar.size(); i6++) {
                    i5 += zzajo.zzc(zzakjVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakjVar.size()) {
                    this.zza.zzj(zzakjVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakjVar.size()) {
                this.zza.zzh(i3, zzakjVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zzc(list.get(i8).intValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzj(list.get(i4).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzh(i3, list.get(i4).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzh(int i3, List<Long> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzaky) {
            zzaky zzakyVar = (zzaky) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakyVar.size(); i6++) {
                    i5 += zzajo.zzb(zzakyVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakyVar.size()) {
                    this.zza.zzh(zzakyVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakyVar.size()) {
                this.zza.zzh(i3, zzakyVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zzb(list.get(i8).longValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzh(list.get(i4).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzh(i3, list.get(i4).longValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzi(int i3, List<Integer> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakjVar.size(); i6++) {
                    i5 += zzajo.zze(zzakjVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakjVar.size()) {
                    this.zza.zzi(zzakjVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakjVar.size()) {
                this.zza.zzg(i3, zzakjVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zze(list.get(i8).intValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzi(list.get(i4).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzg(i3, list.get(i4).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzj(int i3, List<Long> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzaky) {
            zzaky zzakyVar = (zzaky) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakyVar.size(); i6++) {
                    i5 += zzajo.zzc(zzakyVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakyVar.size()) {
                    this.zza.zzf(zzakyVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakyVar.size()) {
                this.zza.zzf(i3, zzakyVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zzc(list.get(i8).longValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzf(list.get(i4).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzf(i3, list.get(i4).longValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzk(int i3, List<Integer> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakjVar.size(); i6++) {
                    i5 += zzajo.zzf(zzakjVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakjVar.size()) {
                    this.zza.zzk(zzakjVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakjVar.size()) {
                this.zza.zzi(i3, zzakjVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zzf(list.get(i8).intValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzk(list.get(i4).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzi(i3, list.get(i4).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzl(int i3, List<Long> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzaky) {
            zzaky zzakyVar = (zzaky) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakyVar.size(); i6++) {
                    i5 += zzajo.zzd(zzakyVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakyVar.size()) {
                    this.zza.zzg(zzakyVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakyVar.size()) {
                this.zza.zzg(i3, zzakyVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zzd(list.get(i8).longValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzg(list.get(i4).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzg(i3, list.get(i4).longValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzm(int i3, List<Integer> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzakj) {
            zzakj zzakjVar = (zzakj) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakjVar.size(); i6++) {
                    i5 += zzajo.zzh(zzakjVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakjVar.size()) {
                    this.zza.zzl(zzakjVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakjVar.size()) {
                this.zza.zzk(i3, zzakjVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zzh(list.get(i8).intValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzl(list.get(i4).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzk(i3, list.get(i4).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzn(int i3, List<Long> list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzaky) {
            zzaky zzakyVar = (zzaky) list;
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzakyVar.size(); i6++) {
                    i5 += zzajo.zze(zzakyVar.zzb(i6));
                }
                this.zza.zzl(i5);
                while (i4 < zzakyVar.size()) {
                    this.zza.zzh(zzakyVar.zzb(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzakyVar.size()) {
                this.zza.zzh(i3, zzakyVar.zzb(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzajo.zze(list.get(i8).longValue());
            }
            this.zza.zzl(i7);
            while (i4 < list.size()) {
                this.zza.zzh(list.get(i4).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzh(i3, list.get(i4).longValue());
                i4++;
            }
        }
    }

    public static zzajq zza(zzajo zzajoVar) {
        zzajq zzajqVar = zzajoVar.zza;
        return zzajqVar != null ? zzajqVar : new zzajq(zzajoVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, boolean z3) {
        this.zza.zzb(i3, z3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, List<Boolean> list, boolean z3) {
        int i4 = 0;
        if (!(list instanceof zzaiu)) {
            if (z3) {
                this.zza.zzj(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += zzajo.zza(list.get(i6).booleanValue());
                }
                this.zza.zzl(i5);
                while (i4 < list.size()) {
                    this.zza.zzb(list.get(i4).booleanValue());
                    i4++;
                }
                return;
            }
            while (i4 < list.size()) {
                this.zza.zzb(i3, list.get(i4).booleanValue());
                i4++;
            }
            return;
        }
        zzaiu zzaiuVar = (zzaiu) list;
        if (z3) {
            this.zza.zzj(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < zzaiuVar.size(); i8++) {
                i7 += zzajo.zza(zzaiuVar.zzb(i8));
            }
            this.zza.zzl(i7);
            while (i4 < zzaiuVar.size()) {
                this.zza.zzb(zzaiuVar.zzb(i4));
                i4++;
            }
            return;
        }
        while (i4 < zzaiuVar.size()) {
            this.zza.zzb(i3, zzaiuVar.zzb(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzb(int i3, int i4) {
        this.zza.zzg(i3, i4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzd(int i3, int i4) {
        this.zza.zzg(i3, i4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zze(int i3, int i4) {
        this.zza.zzi(i3, i4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzf(int i3, int i4) {
        this.zza.zzk(i3, i4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzb(int i3, long j3) {
        this.zza.zzh(i3, j3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zze(int i3, long j3) {
        this.zza.zzh(i3, j3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzd(int i3, long j3) {
        this.zza.zzg(i3, j3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzb(int i3, Object obj, zzamc zzamcVar) {
        this.zza.zzc(i3, (zzaln) obj, zzamcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, zzaiw zzaiwVar) {
        this.zza.zzc(i3, zzaiwVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzb(int i3, List<?> list, zzamc zzamcVar) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            zzb(i3, list.get(i4), zzamcVar);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzc(int i3, int i4) {
        this.zza.zzh(i3, i4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, List<zzaiw> list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.zza.zzc(i3, list.get(i4));
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzc(int i3, long j3) {
        this.zza.zzf(i3, j3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    @Deprecated
    public final void zzb(int i3) {
        this.zza.zzj(i3, 3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, double d) {
        this.zza.zzb(i3, d);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zzb(int i3, List<String> list) {
        int i4 = 0;
        if (list instanceof zzaku) {
            zzaku zzakuVar = (zzaku) list;
            while (i4 < list.size()) {
                Object zza = zzakuVar.zza(i4);
                if (zza instanceof String) {
                    this.zza.zzb(i3, (String) zza);
                } else {
                    this.zza.zzc(i3, (zzaiw) zza);
                }
                i4++;
            }
            return;
        }
        while (i4 < list.size()) {
            this.zza.zzb(i3, list.get(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    @Deprecated
    public final void zza(int i3) {
        this.zza.zzj(i3, 4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, int i4) {
        this.zza.zzh(i3, i4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, long j3) {
        this.zza.zzf(i3, j3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, float f3) {
        this.zza.zzb(i3, f3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, Object obj, zzamc zzamcVar) {
        zzajo zzajoVar = this.zza;
        zzajoVar.zzj(i3, 3);
        zzamcVar.zza((zzamc) ((zzaln) obj), (zzanm) zzajoVar.zza);
        zzajoVar.zzj(i3, 4);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, List<?> list, zzamc zzamcVar) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            zza(i3, list.get(i4), zzamcVar);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final <K, V> void zza(int i3, zzale<K, V> zzaleVar, Map<K, V> map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zzj(i3, 2);
            this.zza.zzl(zzalf.zza(zzaleVar, entry.getKey(), entry.getValue()));
            zzalf.zza(this.zza, zzaleVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, Object obj) {
        if (obj instanceof zzaiw) {
            this.zza.zzd(i3, (zzaiw) obj);
        } else {
            this.zza.zzb(i3, (zzaln) obj);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanm
    public final void zza(int i3, String str) {
        this.zza.zzb(i3, str);
    }
}
