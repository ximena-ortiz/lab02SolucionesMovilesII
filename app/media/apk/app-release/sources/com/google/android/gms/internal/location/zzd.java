package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import f0.AbstractC0557a;
import java.util.Arrays;
import java.util.List;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzd extends AbstractC0557a {
    public static final Parcelable.Creator<zzd> CREATOR = new zze();
    private final int zza;
    private final int zzb;
    private final String zzc;
    private final String zzd;
    private final int zze;
    private final String zzf;
    private final zzd zzg;
    private final List zzh;

    static {
        Process.myUid();
        Process.myPid();
    }

    public zzd(int i3, int i4, String str, String str2, String str3, int i5, List list, zzd zzdVar) {
        this.zza = i3;
        this.zzb = i4;
        this.zzc = str;
        this.zzd = str2;
        this.zzf = str3;
        this.zze = i5;
        this.zzh = zzds.zzj(list);
        this.zzg = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzd) {
            zzd zzdVar = (zzd) obj;
            if (this.zza == zzdVar.zza && this.zzb == zzdVar.zzb && this.zze == zzdVar.zze && this.zzc.equals(zzdVar.zzc) && zzdl.zza(this.zzd, zzdVar.zzd) && zzdl.zza(this.zzf, zzdVar.zzf) && zzdl.zza(this.zzg, zzdVar.zzg) && this.zzh.equals(zzdVar.zzh)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), this.zzc, this.zzd, this.zzf});
    }

    public final String toString() {
        int length = this.zzc.length() + 18;
        String str = this.zzd;
        if (str != null) {
            length += str.length();
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(this.zza);
        sb.append("/");
        sb.append(this.zzc);
        if (this.zzd != null) {
            sb.append("[");
            if (this.zzd.startsWith(this.zzc)) {
                sb.append((CharSequence) this.zzd, this.zzc.length(), this.zzd.length());
            } else {
                sb.append(this.zzd);
            }
            sb.append("]");
        }
        if (this.zzf != null) {
            sb.append("/");
            sb.append(Integer.toHexString(this.zzf.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = this.zza;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(i4);
        int i5 = this.zzb;
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(i5);
        AbstractC0822g.C(parcel, 3, this.zzc, false);
        AbstractC0822g.C(parcel, 4, this.zzd, false);
        int i6 = this.zze;
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(i6);
        AbstractC0822g.C(parcel, 6, this.zzf, false);
        AbstractC0822g.B(parcel, 7, this.zzg, i3, false);
        AbstractC0822g.G(parcel, 8, this.zzh, false);
        AbstractC0822g.L(H2, parcel);
    }
}
