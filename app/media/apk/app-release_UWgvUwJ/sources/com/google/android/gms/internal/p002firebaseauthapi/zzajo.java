package com.google.android.gms.internal.p002firebaseauthapi;

import C1.AbstractC0046i;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import y.V;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajo  reason: invalid package */
/* loaded from: classes.dex */
public abstract class zzajo extends zzaix {
    private static final Logger zzb = Logger.getLogger(zzajo.class.getName());
    private static final boolean zzc = zzana.zzc();
    zzajq zza;

    /* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajo$zza */
    /* loaded from: classes.dex */
    public static class zza extends zzajo {
        private final byte[] zzb;
        private final int zzc;
        private int zzd;

        public zza(byte[] bArr, int i3, int i4) {
            super();
            if (bArr != null) {
                if (((bArr.length - i4) | i4) >= 0) {
                    this.zzb = bArr;
                    this.zzd = 0;
                    this.zzc = i4;
                    return;
                }
                Locale locale = Locale.US;
                throw new IllegalArgumentException(AbstractC0046i.d("Array range is invalid. Buffer.length=", bArr.length, i4, ", offset=0, length="));
            }
            throw new NullPointerException("buffer");
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final int zza() {
            return this.zzc - this.zzd;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(int i3, boolean z3) {
            zzj(i3, 0);
            zza(z3 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc() {
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzd(int i3, zzaiw zzaiwVar) {
            zzj(1, 3);
            zzk(2, i3);
            zzc(3, zzaiwVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzf(int i3, long j3) {
            zzj(i3, 1);
            zzf(j3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzg(int i3, int i4) {
            zzj(i3, 5);
            zzi(i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzh(int i3, int i4) {
            zzj(i3, 0);
            zzj(i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzi(int i3) {
            int i4 = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i4] = (byte) i3;
                bArr[i4 + 1] = (byte) (i3 >> 8);
                bArr[i4 + 2] = (byte) (i3 >> 16);
                bArr[i4 + 3] = i3 >> 24;
                this.zzd = i4 + 4;
            } catch (IndexOutOfBoundsException e3) {
                throw new zzd(i4, this.zzc, 4, (Throwable) e3);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzj(int i3) {
            if (i3 >= 0) {
                zzl(i3);
            } else {
                zzh(i3);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzk(int i3, int i4) {
            zzj(i3, 0);
            zzl(i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzl(int i3) {
            int i4;
            int i5 = this.zzd;
            while ((i3 & (-128)) != 0) {
                try {
                    i4 = i5 + 1;
                    try {
                        this.zzb[i5] = (byte) (i3 | 128);
                        i3 >>>= 7;
                        i5 = i4;
                    } catch (IndexOutOfBoundsException e3) {
                        e = e3;
                        i5 = i4;
                        throw new zzd(i5, this.zzc, 1, (Throwable) e);
                    }
                } catch (IndexOutOfBoundsException e4) {
                    e = e4;
                    throw new zzd(i5, this.zzc, 1, (Throwable) e);
                }
            }
            i4 = i5 + 1;
            this.zzb[i5] = (byte) i3;
            this.zzd = i4;
        }

        private final void zzc(byte[] bArr, int i3, int i4) {
            try {
                System.arraycopy(bArr, i3, this.zzb, this.zzd, i4);
                this.zzd += i4;
            } catch (IndexOutOfBoundsException e3) {
                throw new zzd(this.zzd, this.zzc, i4, (Throwable) e3);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zza(byte b3) {
            int i3 = this.zzd;
            try {
                int i4 = i3 + 1;
                try {
                    this.zzb[i3] = b3;
                    this.zzd = i4;
                } catch (IndexOutOfBoundsException e3) {
                    e = e3;
                    i3 = i4;
                    throw new zzd(i3, this.zzc, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e4) {
                e = e4;
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(byte[] bArr, int i3, int i4) {
            zzl(i4);
            zzc(bArr, 0, i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzf(long j3) {
            int i3 = this.zzd;
            try {
                byte[] bArr = this.zzb;
                bArr[i3] = (byte) j3;
                bArr[i3 + 1] = (byte) (j3 >> 8);
                bArr[i3 + 2] = (byte) (j3 >> 16);
                bArr[i3 + 3] = (byte) (j3 >> 24);
                bArr[i3 + 4] = (byte) (j3 >> 32);
                bArr[i3 + 5] = (byte) (j3 >> 40);
                bArr[i3 + 6] = (byte) (j3 >> 48);
                bArr[i3 + 7] = (byte) (j3 >> 56);
                this.zzd = i3 + 8;
            } catch (IndexOutOfBoundsException e3) {
                throw new zzd(i3, this.zzc, 8, (Throwable) e3);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzh(int i3, long j3) {
            zzj(i3, 0);
            zzh(j3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzj(int i3, int i4) {
            zzl((i3 << 3) | i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(zzaiw zzaiwVar) {
            zzl(zzaiwVar.zzb());
            zzaiwVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc(int i3, zzaiw zzaiwVar) {
            zzj(i3, 2);
            zzb(zzaiwVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzh(long j3) {
            int i3;
            int i4;
            int i5 = this.zzd;
            if (zzajo.zzc && zza() >= 10) {
                while ((j3 & (-128)) != 0) {
                    zzana.zza(this.zzb, i5, (byte) (((int) j3) | 128));
                    j3 >>>= 7;
                    i5++;
                }
                i3 = i5 + 1;
                zzana.zza(this.zzb, i5, (byte) j3);
            } else {
                while ((j3 & (-128)) != 0) {
                    try {
                        i4 = i5 + 1;
                    } catch (IndexOutOfBoundsException e3) {
                        e = e3;
                    }
                    try {
                        this.zzb[i5] = (byte) (((int) j3) | 128);
                        j3 >>>= 7;
                        i5 = i4;
                    } catch (IndexOutOfBoundsException e4) {
                        e = e4;
                        i5 = i4;
                        throw new zzd(i5, this.zzc, 1, (Throwable) e);
                    }
                }
                i3 = i5 + 1;
                try {
                    this.zzb[i5] = (byte) j3;
                } catch (IndexOutOfBoundsException e5) {
                    e = e5;
                    i5 = i3;
                    throw new zzd(i5, this.zzc, 1, (Throwable) e);
                }
            }
            this.zzd = i3;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaix
        public final void zza(byte[] bArr, int i3, int i4) {
            zzc(bArr, i3, i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(zzaln zzalnVar, zzamc zzamcVar) {
            zzl(((zzain) zzalnVar).zza(zzamcVar));
            zzamcVar.zza((zzamc) zzalnVar, (zzanm) this.zza);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc(int i3, zzaln zzalnVar, zzamc zzamcVar) {
            zzj(i3, 2);
            zzl(((zzain) zzalnVar).zza(zzamcVar));
            zzamcVar.zza((zzamc) zzalnVar, (zzanm) this.zza);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(int i3, zzaln zzalnVar) {
            zzj(1, 3);
            zzk(2, i3);
            zzj(3, 2);
            zzc(zzalnVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc(zzaln zzalnVar) {
            zzl(zzalnVar.zzl());
            zzalnVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(int i3, String str) {
            zzj(i3, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(String str) {
            int i3 = this.zzd;
            try {
                int zzh = zzajo.zzh(str.length() * 3);
                int zzh2 = zzajo.zzh(str.length());
                if (zzh2 == zzh) {
                    int i4 = i3 + zzh2;
                    this.zzd = i4;
                    int zza = zzanb.zza(str, this.zzb, i4, zza());
                    this.zzd = i3;
                    zzl((zza - i3) - zzh2);
                    this.zzd = zza;
                    return;
                }
                zzl(zzanb.zza(str));
                this.zzd = zzanb.zza(str, this.zzb, this.zzd, zza());
            } catch (zzane e3) {
                this.zzd = i3;
                zza(str, e3);
            } catch (IndexOutOfBoundsException e4) {
                throw new zzd(e4);
            }
        }
    }

    /* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajo$zzb */
    /* loaded from: classes.dex */
    public static abstract class zzb extends zzajo {
        final byte[] zzb;
        final int zzc;
        int zzd;
        int zze;

        public zzb(int i3) {
            super();
            if (i3 >= 0) {
                byte[] bArr = new byte[Math.max(i3, 20)];
                this.zzb = bArr;
                this.zzc = bArr.length;
                return;
            }
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final int zza() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final void zzb(byte b3) {
            int i3 = this.zzd;
            this.zzb[i3] = b3;
            this.zzd = i3 + 1;
            this.zze++;
        }

        public final void zzi(long j3) {
            int i3 = this.zzd;
            byte[] bArr = this.zzb;
            bArr[i3] = (byte) j3;
            bArr[i3 + 1] = (byte) (j3 >> 8);
            bArr[i3 + 2] = (byte) (j3 >> 16);
            bArr[i3 + 3] = (byte) (j3 >> 24);
            bArr[i3 + 4] = (byte) (j3 >> 32);
            bArr[i3 + 5] = (byte) (j3 >> 40);
            bArr[i3 + 6] = (byte) (j3 >> 48);
            bArr[i3 + 7] = (byte) (j3 >> 56);
            this.zzd = i3 + 8;
            this.zze += 8;
        }

        public final void zzj(long j3) {
            if (zzajo.zzc) {
                long j4 = this.zzd;
                while ((j3 & (-128)) != 0) {
                    byte[] bArr = this.zzb;
                    int i3 = this.zzd;
                    this.zzd = i3 + 1;
                    zzana.zza(bArr, i3, (byte) (((int) j3) | 128));
                    j3 >>>= 7;
                }
                byte[] bArr2 = this.zzb;
                int i4 = this.zzd;
                this.zzd = i4 + 1;
                zzana.zza(bArr2, i4, (byte) j3);
                this.zze += (int) (this.zzd - j4);
                return;
            }
            while ((j3 & (-128)) != 0) {
                byte[] bArr3 = this.zzb;
                int i5 = this.zzd;
                this.zzd = i5 + 1;
                bArr3[i5] = (byte) (((int) j3) | 128);
                this.zze++;
                j3 >>>= 7;
            }
            byte[] bArr4 = this.zzb;
            int i6 = this.zzd;
            this.zzd = i6 + 1;
            bArr4[i6] = (byte) j3;
            this.zze++;
        }

        public final void zzl(int i3, int i4) {
            zzn((i3 << 3) | i4);
        }

        public final void zzm(int i3) {
            int i4 = this.zzd;
            byte[] bArr = this.zzb;
            bArr[i4] = (byte) i3;
            bArr[i4 + 1] = (byte) (i3 >> 8);
            bArr[i4 + 2] = (byte) (i3 >> 16);
            bArr[i4 + 3] = i3 >> 24;
            this.zzd = i4 + 4;
            this.zze += 4;
        }

        public final void zzn(int i3) {
            if (zzajo.zzc) {
                long j3 = this.zzd;
                while ((i3 & (-128)) != 0) {
                    byte[] bArr = this.zzb;
                    int i4 = this.zzd;
                    this.zzd = i4 + 1;
                    zzana.zza(bArr, i4, (byte) (i3 | 128));
                    i3 >>>= 7;
                }
                byte[] bArr2 = this.zzb;
                int i5 = this.zzd;
                this.zzd = i5 + 1;
                zzana.zza(bArr2, i5, (byte) i3);
                this.zze += (int) (this.zzd - j3);
                return;
            }
            while ((i3 & (-128)) != 0) {
                byte[] bArr3 = this.zzb;
                int i6 = this.zzd;
                this.zzd = i6 + 1;
                bArr3[i6] = (byte) (i3 | 128);
                this.zze++;
                i3 >>>= 7;
            }
            byte[] bArr4 = this.zzb;
            int i7 = this.zzd;
            this.zzd = i7 + 1;
            bArr4[i7] = (byte) i3;
            this.zze++;
        }
    }

    /* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajo$zzd */
    /* loaded from: classes.dex */
    public static class zzd extends IOException {
        public zzd() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zzd(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        private zzd(String str, Throwable th) {
            super(V.e("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public zzd(int i3, int i4, int i5, Throwable th) {
            this(i3, i4, i5, th);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        private zzd(long j3, long j4, int i3, Throwable th) {
            this("Pos: " + j3 + ", limit: " + j4 + ", len: " + i3, th);
            Locale locale = Locale.US;
        }
    }

    public static int zza(double d) {
        return 8;
    }

    public static int zzb(int i3) {
        return 4;
    }

    public static int zzc(long j3) {
        return 8;
    }

    public static int zzd(int i3) {
        if (i3 > 4096) {
            return 4096;
        }
        return i3;
    }

    public static int zze(int i3) {
        return 4;
    }

    public static int zzf(int i3) {
        return zzh(zzm(i3));
    }

    public static int zzg(int i3) {
        return zzh(i3 << 3);
    }

    public static int zzh(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    private static long zzi(long j3) {
        return (j3 >> 63) ^ (j3 << 1);
    }

    private static int zzm(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b3);

    public abstract void zzb(int i3, zzaln zzalnVar);

    public abstract void zzb(int i3, String str);

    public abstract void zzb(int i3, boolean z3);

    public abstract void zzb(zzaiw zzaiwVar);

    public abstract void zzb(zzaln zzalnVar, zzamc zzamcVar);

    public abstract void zzb(String str);

    public abstract void zzb(byte[] bArr, int i3, int i4);

    public abstract void zzc();

    public abstract void zzc(int i3, zzaiw zzaiwVar);

    public abstract void zzc(int i3, zzaln zzalnVar, zzamc zzamcVar);

    public abstract void zzc(zzaln zzalnVar);

    public abstract void zzd(int i3, zzaiw zzaiwVar);

    public abstract void zzf(int i3, long j3);

    public abstract void zzf(long j3);

    public abstract void zzg(int i3, int i4);

    public abstract void zzh(int i3, int i4);

    public abstract void zzh(int i3, long j3);

    public abstract void zzh(long j3);

    public abstract void zzi(int i3);

    public abstract void zzj(int i3);

    public abstract void zzj(int i3, int i4);

    public final void zzk(int i3) {
        zzl(zzm(i3));
    }

    public abstract void zzk(int i3, int i4);

    public abstract void zzl(int i3);

    /* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajo$zzc */
    /* loaded from: classes.dex */
    public static final class zzc extends zzb {
        private final OutputStream zzf;

        public zzc(OutputStream outputStream, int i3) {
            super(i3);
            if (outputStream != null) {
                this.zzf = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }

        private final void zze() {
            this.zzf.write(this.zzb, 0, this.zzd);
            this.zzd = 0;
        }

        private final void zzo(int i3) {
            if (this.zzc - this.zzd < i3) {
                zze();
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zza(byte b3) {
            if (this.zzd == this.zzc) {
                zze();
            }
            zzb(b3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(int i3, boolean z3) {
            zzo(11);
            zzl(i3, 0);
            zzb(z3 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc() {
            if (this.zzd > 0) {
                zze();
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzd(int i3, zzaiw zzaiwVar) {
            zzj(1, 3);
            zzk(2, i3);
            zzc(3, zzaiwVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzf(int i3, long j3) {
            zzo(18);
            zzl(i3, 1);
            zzi(j3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzg(int i3, int i4) {
            zzo(14);
            zzl(i3, 5);
            zzm(i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzh(int i3, int i4) {
            zzo(20);
            zzl(i3, 0);
            if (i4 >= 0) {
                zzn(i4);
            } else {
                zzj(i4);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzi(int i3) {
            zzo(4);
            zzm(i3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzj(int i3) {
            if (i3 >= 0) {
                zzl(i3);
            } else {
                zzh(i3);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzk(int i3, int i4) {
            zzo(20);
            zzl(i3, 0);
            zzn(i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzl(int i3) {
            zzo(5);
            zzn(i3);
        }

        private final void zzc(byte[] bArr, int i3, int i4) {
            int i5 = this.zzc;
            int i6 = this.zzd;
            if (i5 - i6 >= i4) {
                System.arraycopy(bArr, i3, this.zzb, i6, i4);
                this.zzd += i4;
            } else {
                int i7 = i5 - i6;
                System.arraycopy(bArr, i3, this.zzb, i6, i7);
                int i8 = i3 + i7;
                i4 -= i7;
                this.zzd = this.zzc;
                this.zze += i7;
                zze();
                if (i4 <= this.zzc) {
                    System.arraycopy(bArr, i8, this.zzb, 0, i4);
                    this.zzd = i4;
                } else {
                    this.zzf.write(bArr, i8, i4);
                }
            }
            this.zze += i4;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzj(int i3, int i4) {
            zzl((i3 << 3) | i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaix
        public final void zza(byte[] bArr, int i3, int i4) {
            zzc(bArr, i3, i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(byte[] bArr, int i3, int i4) {
            zzl(i4);
            zzc(bArr, 0, i4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzf(long j3) {
            zzo(8);
            zzi(j3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzh(int i3, long j3) {
            zzo(20);
            zzl(i3, 0);
            zzj(j3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(zzaiw zzaiwVar) {
            zzl(zzaiwVar.zzb());
            zzaiwVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(zzaln zzalnVar, zzamc zzamcVar) {
            zzl(((zzain) zzalnVar).zza(zzamcVar));
            zzamcVar.zza((zzamc) zzalnVar, (zzanm) this.zza);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzh(long j3) {
            zzo(10);
            zzj(j3);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(int i3, zzaln zzalnVar) {
            zzj(1, 3);
            zzk(2, i3);
            zzj(3, 2);
            zzc(zzalnVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(int i3, String str) {
            zzj(i3, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc(int i3, zzaiw zzaiwVar) {
            zzj(i3, 2);
            zzb(zzaiwVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzb(String str) {
            int zza;
            try {
                int length = str.length() * 3;
                int zzh = zzajo.zzh(length);
                int i3 = zzh + length;
                int i4 = this.zzc;
                if (i3 > i4) {
                    byte[] bArr = new byte[length];
                    int zza2 = zzanb.zza(str, bArr, 0, length);
                    zzl(zza2);
                    zza(bArr, 0, zza2);
                    return;
                }
                if (i3 > i4 - this.zzd) {
                    zze();
                }
                int zzh2 = zzajo.zzh(str.length());
                int i5 = this.zzd;
                try {
                    if (zzh2 == zzh) {
                        int i6 = i5 + zzh2;
                        this.zzd = i6;
                        int zza3 = zzanb.zza(str, this.zzb, i6, this.zzc - i6);
                        this.zzd = i5;
                        zza = (zza3 - i5) - zzh2;
                        zzn(zza);
                        this.zzd = zza3;
                    } else {
                        zza = zzanb.zza(str);
                        zzn(zza);
                        this.zzd = zzanb.zza(str, this.zzb, this.zzd, zza);
                    }
                    this.zze += zza;
                } catch (zzane e3) {
                    this.zze -= this.zzd - i5;
                    this.zzd = i5;
                    throw e3;
                } catch (ArrayIndexOutOfBoundsException e4) {
                    throw new zzd(e4);
                }
            } catch (zzane e5) {
                zza(str, e5);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc(int i3, zzaln zzalnVar, zzamc zzamcVar) {
            zzj(i3, 2);
            zzb(zzalnVar, zzamcVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajo
        public final void zzc(zzaln zzalnVar) {
            zzl(zzalnVar.zzl());
            zzalnVar.zza(this);
        }
    }

    private zzajo() {
    }

    public static int zza(float f3) {
        return 4;
    }

    public static int zzb(int i3, int i4) {
        return zzh(i3 << 3) + 4;
    }

    public static int zzc(int i3, int i4) {
        return zze(i4) + zzh(i3 << 3);
    }

    public static int zze(int i3, int i4) {
        return zzh(zzm(i4)) + zzh(i3 << 3);
    }

    public static int zzf(int i3, int i4) {
        return zzh(i4) + zzh(i3 << 3);
    }

    public final void zzg(int i3, long j3) {
        zzh(i3, zzi(j3));
    }

    public final void zzi(int i3, int i4) {
        zzk(i3, zzm(i4));
    }

    public static int zza(long j3) {
        return 8;
    }

    public static int zzb(int i3, long j3) {
        return zze(j3) + zzh(i3 << 3);
    }

    public static int zzd(int i3, int i4) {
        return zzh(i3 << 3) + 4;
    }

    public final void zzg(long j3) {
        zzh(zzi(j3));
    }

    public static int zza(boolean z3) {
        return 1;
    }

    public static int zzc(int i3) {
        return zze(i3);
    }

    public static int zzd(int i3, long j3) {
        return zze(zzi(j3)) + zzh(i3 << 3);
    }

    public static int zze(int i3, long j3) {
        return zze(j3) + zzh(i3 << 3);
    }

    public static int zza(int i3, boolean z3) {
        return zzh(i3 << 3) + 1;
    }

    public static int zzb(long j3) {
        return zze(j3);
    }

    public static int zzc(int i3, long j3) {
        return zzh(i3 << 3) + 8;
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzh(length) + length;
    }

    public static int zzb(int i3, zzakv zzakvVar) {
        int zzh = zzh(i3 << 3);
        int zza2 = zzakvVar.zza();
        return zzh(zza2) + zza2 + zzh;
    }

    public static int zzd(long j3) {
        return zze(zzi(j3));
    }

    public static int zze(long j3) {
        return (640 - (Long.numberOfLeadingZeros(j3) * 9)) >>> 6;
    }

    public static int zza(int i3, zzaiw zzaiwVar) {
        int zzh = zzh(i3 << 3);
        int zzb2 = zzaiwVar.zzb();
        return zzh(zzb2) + zzb2 + zzh;
    }

    public static int zzb(int i3, zzaln zzalnVar, zzamc zzamcVar) {
        return zza(zzalnVar, zzamcVar) + zzh(i3 << 3);
    }

    public static int zza(zzaiw zzaiwVar) {
        int zzb2 = zzaiwVar.zzb();
        return zzh(zzb2) + zzb2;
    }

    public static int zzb(zzaln zzalnVar) {
        int zzl = zzalnVar.zzl();
        return zzh(zzl) + zzl;
    }

    public static int zza(int i3, double d) {
        return zzh(i3 << 3) + 8;
    }

    public static int zzb(int i3, zzaiw zzaiwVar) {
        int zzf = zzf(2, i3);
        return zza(3, zzaiwVar) + zzf + (zzh(8) << 1);
    }

    public static int zza(int i3, int i4) {
        return zze(i4) + zzh(i3 << 3);
    }

    public static int zza(int i3) {
        return zze(i3);
    }

    public static zzajo zzb(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zza(int i3, long j3) {
        return zzh(i3 << 3) + 8;
    }

    public static int zza(int i3, float f3) {
        return zzh(i3 << 3) + 4;
    }

    public final void zzb() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    @Deprecated
    public static int zza(int i3, zzaln zzalnVar, zzamc zzamcVar) {
        return ((zzain) zzalnVar).zza(zzamcVar) + (zzh(i3 << 3) << 1);
    }

    public final void zzb(boolean z3) {
        zza(z3 ? (byte) 1 : (byte) 0);
    }

    @Deprecated
    public static int zza(zzaln zzalnVar) {
        return zzalnVar.zzl();
    }

    public final void zzb(int i3, double d) {
        zzf(i3, Double.doubleToRawLongBits(d));
    }

    public static int zza(int i3, zzakv zzakvVar) {
        int zzf = zzf(2, i3);
        return zzb(3, zzakvVar) + zzf + (zzh(8) << 1);
    }

    public final void zzb(double d) {
        zzf(Double.doubleToRawLongBits(d));
    }

    public final void zzb(int i3, float f3) {
        zzg(i3, Float.floatToRawIntBits(f3));
    }

    public final void zzb(float f3) {
        zzi(Float.floatToRawIntBits(f3));
    }

    public static int zza(zzakv zzakvVar) {
        int zza2 = zzakvVar.zza();
        return zzh(zza2) + zza2;
    }

    public static int zza(int i3, zzaln zzalnVar) {
        return zzb(zzalnVar) + zzh(24) + zzf(2, i3) + (zzh(8) << 1);
    }

    public static int zza(zzaln zzalnVar, zzamc zzamcVar) {
        int zza2 = ((zzain) zzalnVar).zza(zzamcVar);
        return zzh(zza2) + zza2;
    }

    public static int zza(int i3, String str) {
        return zza(str) + zzh(i3 << 3);
    }

    public static int zza(String str) {
        int length;
        try {
            length = zzanb.zza(str);
        } catch (zzane unused) {
            length = str.getBytes(zzaki.zza).length;
        }
        return zzh(length) + length;
    }

    public static zzajo zza(OutputStream outputStream, int i3) {
        return new zzc(outputStream, i3);
    }

    public final void zza(String str, zzane zzaneVar) {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzaneVar);
        byte[] bytes = str.getBytes(zzaki.zza);
        try {
            zzl(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzd(e3);
        }
    }
}
