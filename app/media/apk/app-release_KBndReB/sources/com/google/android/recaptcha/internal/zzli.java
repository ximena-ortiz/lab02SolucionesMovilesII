package com.google.android.recaptcha.internal;
/* loaded from: classes.dex */
public abstract class zzli {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb = zze;
    zzlj zzc;

    private zzli() {
    }

    public static int zzF(int i3) {
        return (i3 >>> 1) ^ (-(i3 & 1));
    }

    public static long zzG(long j3) {
        return (j3 >>> 1) ^ (-(1 & j3));
    }

    public static zzli zzH(byte[] bArr, int i3, int i4, boolean z3) {
        zzlf zzlfVar = new zzlf(bArr, 0, 0, false, null);
        try {
            zzlfVar.zze(0);
            return zzlfVar;
        } catch (zznn e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public abstract void zzA(int i3);

    public abstract boolean zzC();

    public abstract boolean zzD();

    public abstract boolean zzE(int i3);

    public final void zzI() {
        int zzm;
        do {
            zzm = zzm();
            if (zzm != 0) {
                int i3 = this.zza;
                if (i3 < this.zzb) {
                    this.zza = i3 + 1;
                    this.zza--;
                } else {
                    throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
            } else {
                return;
            }
        } while (zzE(zzm));
    }

    public abstract double zzb();

    public abstract float zzc();

    public abstract int zzd();

    public abstract int zze(int i3);

    public abstract int zzf();

    public abstract int zzg();

    public abstract int zzh();

    public abstract int zzk();

    public abstract int zzl();

    public abstract int zzm();

    public abstract int zzn();

    public abstract long zzo();

    public abstract long zzp();

    public abstract long zzt();

    public abstract long zzu();

    public abstract long zzv();

    public abstract zzle zzw();

    public abstract String zzx();

    public abstract String zzy();

    public abstract void zzz(int i3);

    public /* synthetic */ zzli(zzlh zzlhVar) {
    }
}
