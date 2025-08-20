package com.google.android.recaptcha.internal;

import java.math.RoundingMode;
import java.util.Objects;
import y.V;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzkg extends zzkh {
    final zzkd zza;
    final Character zzb;

    public zzkg(zzkd zzkdVar, Character ch) {
        this.zza = zzkdVar;
        if (ch != null && zzkdVar.zzd('=')) {
            throw new IllegalArgumentException(zzji.zza("Padding character %s was already in alphabet", ch));
        }
        this.zzb = ch;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzkg) {
            zzkg zzkgVar = (zzkg) obj;
            if (this.zza.equals(zzkgVar.zza) && Objects.equals(this.zzb, zzkgVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Character ch = this.zzb;
        return Objects.hashCode(ch) ^ this.zza.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zza);
        if (8 % this.zza.zzb != 0) {
            if (this.zzb == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzb);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public int zza(byte[] bArr, CharSequence charSequence) {
        zzkd zzkdVar;
        CharSequence zze = zze(charSequence);
        if (this.zza.zzc(zze.length())) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < zze.length()) {
                long j3 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    zzkdVar = this.zza;
                    if (i5 >= zzkdVar.zzc) {
                        break;
                    }
                    j3 <<= zzkdVar.zzb;
                    if (i3 + i5 < zze.length()) {
                        j3 |= this.zza.zzb(zze.charAt(i6 + i3));
                        i6++;
                    }
                    i5++;
                }
                int i7 = zzkdVar.zzd;
                int i8 = i6 * zzkdVar.zzb;
                int i9 = (i7 - 1) * 8;
                while (i9 >= (i7 * 8) - i8) {
                    bArr[i4] = (byte) ((j3 >>> i9) & 255);
                    i9 -= 8;
                    i4++;
                }
                i3 += this.zza.zzc;
            }
            return i4;
        }
        throw new zzkf(V.d(zze.length(), "Invalid input length "));
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public void zzb(Appendable appendable, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        zzjf.zzd(0, i4, bArr.length);
        while (i5 < i4) {
            zzf(appendable, bArr, i5, Math.min(this.zza.zzd, i4 - i5));
            i5 += this.zza.zzd;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final int zzc(int i3) {
        return (int) (((this.zza.zzb * i3) + 7) / 8);
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final int zzd(int i3) {
        zzkd zzkdVar = this.zza;
        return zzkdVar.zzc * zzkj.zza(i3, zzkdVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.recaptcha.internal.zzkh
    public final CharSequence zze(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzb == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final void zzf(Appendable appendable, byte[] bArr, int i3, int i4) {
        boolean z3;
        zzjf.zzd(i3, i3 + i4, bArr.length);
        int i5 = 0;
        if (i4 <= this.zza.zzd) {
            z3 = true;
        } else {
            z3 = false;
        }
        zzjf.zza(z3);
        long j3 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            j3 = (j3 | (bArr[i3 + i6] & 255)) << 8;
        }
        int i7 = (i4 + 1) * 8;
        zzkd zzkdVar = this.zza;
        while (i5 < i4 * 8) {
            long j4 = j3 >>> ((i7 - zzkdVar.zzb) - i5);
            zzkd zzkdVar2 = this.zza;
            appendable.append(zzkdVar2.zza(((int) j4) & zzkdVar2.zza));
            i5 += this.zza.zzb;
        }
        if (this.zzb != null) {
            while (i5 < this.zza.zzd * 8) {
                this.zzb.getClass();
                appendable.append('=');
                i5 += this.zza.zzb;
            }
        }
    }

    public zzkg(String str, String str2, Character ch) {
        this(new zzkd(str, str2.toCharArray()), ch);
    }
}
