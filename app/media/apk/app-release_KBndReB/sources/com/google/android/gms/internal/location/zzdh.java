package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Locale;
import v0.InterfaceC0810f;
import w0.AbstractC0822g;
import y.V;
/* loaded from: classes.dex */
public final class zzdh extends AbstractC0557a implements InterfaceC0810f {
    public static final Parcelable.Creator<zzdh> CREATOR = new zzdi();
    private final String zza;
    private final long zzb;
    private final short zzc;
    private final double zzd;
    private final double zze;
    private final float zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;

    public zzdh(String str, int i3, short s2, double d, double d3, float f3, long j3, int i4, int i5) {
        if (str != null && str.length() <= 100) {
            if (f3 > 0.0f) {
                if (d <= 90.0d && d >= -90.0d) {
                    if (d3 <= 180.0d && d3 >= -180.0d) {
                        int i6 = i3 & 7;
                        if (i6 != 0) {
                            this.zzc = s2;
                            this.zza = str;
                            this.zzd = d;
                            this.zze = d3;
                            this.zzf = f3;
                            this.zzb = j3;
                            this.zzg = i6;
                            this.zzh = i4;
                            this.zzi = i5;
                            return;
                        }
                        throw new IllegalArgumentException(V.d(i3, "No supported transition specified: "));
                    }
                    throw new IllegalArgumentException("invalid longitude: " + d3);
                }
                throw new IllegalArgumentException("invalid latitude: " + d);
            }
            throw new IllegalArgumentException("invalid radius: " + f3);
        }
        throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdh) {
            zzdh zzdhVar = (zzdh) obj;
            if (this.zzf == zzdhVar.zzf && this.zzd == zzdhVar.zzd && this.zze == zzdhVar.zze && this.zzc == zzdhVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final long getExpirationTime() {
        return this.zzb;
    }

    public final double getLatitude() {
        return this.zzd;
    }

    public final int getLoiteringDelay() {
        return this.zzi;
    }

    public final double getLongitude() {
        return this.zze;
    }

    public final int getNotificationResponsiveness() {
        return this.zzh;
    }

    public final float getRadius() {
        return this.zzf;
    }

    public final String getRequestId() {
        return this.zza;
    }

    public final int getTransitionTypes() {
        return this.zzg;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.zzd);
        long doubleToLongBits2 = Double.doubleToLongBits(this.zze);
        return ((((Float.floatToIntBits(this.zzf) + ((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31)) * 31) + this.zzc) * 31) + this.zzg;
    }

    public final String toString() {
        String str;
        Locale locale = Locale.US;
        short s2 = this.zzc;
        if (s2 != -1) {
            if (s2 != 1) {
                str = "UNKNOWN";
            } else {
                str = "CIRCLE";
            }
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.zza.replaceAll("\\p{C}", "?"), Integer.valueOf(this.zzg), Double.valueOf(this.zzd), Double.valueOf(this.zze), Float.valueOf(this.zzf), Integer.valueOf(this.zzh / 1000), Integer.valueOf(this.zzi), Long.valueOf(this.zzb));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.zza, false);
        long j3 = this.zzb;
        AbstractC0822g.N(parcel, 2, 8);
        parcel.writeLong(j3);
        short s2 = this.zzc;
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(s2);
        double d = this.zzd;
        AbstractC0822g.N(parcel, 4, 8);
        parcel.writeDouble(d);
        double d3 = this.zze;
        AbstractC0822g.N(parcel, 5, 8);
        parcel.writeDouble(d3);
        float f3 = this.zzf;
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeFloat(f3);
        int i4 = this.zzg;
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(i4);
        int i5 = this.zzh;
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(i5);
        int i6 = this.zzi;
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(i6);
        AbstractC0822g.L(H2, parcel);
    }
}
