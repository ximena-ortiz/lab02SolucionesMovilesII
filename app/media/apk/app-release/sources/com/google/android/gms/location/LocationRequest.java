package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.location.zzd;
import com.google.android.gms.internal.location.zzdj;
import f0.AbstractC0557a;
import java.util.Arrays;
import l0.d;
import u0.i;
import v0.u;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class LocationRequest extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new i(14);

    /* renamed from: a  reason: collision with root package name */
    public int f4189a;

    /* renamed from: b  reason: collision with root package name */
    public long f4190b;

    /* renamed from: c  reason: collision with root package name */
    public long f4191c;
    public final long d;

    /* renamed from: e  reason: collision with root package name */
    public final long f4192e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4193f;

    /* renamed from: i  reason: collision with root package name */
    public float f4194i;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f4195j;

    /* renamed from: k  reason: collision with root package name */
    public long f4196k;

    /* renamed from: l  reason: collision with root package name */
    public final int f4197l;

    /* renamed from: m  reason: collision with root package name */
    public final int f4198m;

    /* renamed from: n  reason: collision with root package name */
    public final String f4199n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f4200o;

    /* renamed from: p  reason: collision with root package name */
    public final WorkSource f4201p;

    /* renamed from: q  reason: collision with root package name */
    public final zzd f4202q;

    public LocationRequest(int i3, long j3, long j4, long j5, long j6, long j7, int i4, float f3, boolean z3, long j8, int i5, int i6, String str, boolean z4, WorkSource workSource, zzd zzdVar) {
        this.f4189a = i3;
        long j9 = j3;
        this.f4190b = j9;
        this.f4191c = j4;
        this.d = j5;
        this.f4192e = j6 == Long.MAX_VALUE ? j7 : Math.min(Math.max(1L, j6 - SystemClock.elapsedRealtime()), j7);
        this.f4193f = i4;
        this.f4194i = f3;
        this.f4195j = z3;
        this.f4196k = j8 != -1 ? j8 : j9;
        this.f4197l = i5;
        this.f4198m = i6;
        this.f4199n = str;
        this.f4200o = z4;
        this.f4201p = workSource;
        this.f4202q = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            int i3 = this.f4189a;
            if (i3 == locationRequest.f4189a && ((i3 == 105 || this.f4190b == locationRequest.f4190b) && this.f4191c == locationRequest.f4191c && h() == locationRequest.h() && ((!h() || this.d == locationRequest.d) && this.f4192e == locationRequest.f4192e && this.f4193f == locationRequest.f4193f && this.f4194i == locationRequest.f4194i && this.f4195j == locationRequest.f4195j && this.f4197l == locationRequest.f4197l && this.f4198m == locationRequest.f4198m && this.f4200o == locationRequest.f4200o && this.f4201p.equals(locationRequest.f4201p) && F.k(this.f4199n, locationRequest.f4199n) && F.k(this.f4202q, locationRequest.f4202q)))) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        long j3 = this.d;
        return j3 > 0 && (j3 >> 1) >= this.f4190b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4189a), Long.valueOf(this.f4190b), Long.valueOf(this.f4191c), this.f4201p});
    }

    public final String toString() {
        String zza;
        boolean z3;
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i3 = this.f4189a;
        if (i3 == 105) {
            sb.append(u.c(i3));
        } else {
            sb.append("@");
            if (h()) {
                zzdj.zzb(this.f4190b, sb);
                sb.append("/");
                zzdj.zzb(this.d, sb);
            } else {
                zzdj.zzb(this.f4190b, sb);
            }
            sb.append(" ");
            sb.append(u.c(this.f4189a));
        }
        String str2 = "∞";
        if (this.f4189a == 105 || this.f4191c != this.f4190b) {
            sb.append(", minUpdateInterval=");
            long j3 = this.f4191c;
            if (j3 == Long.MAX_VALUE) {
                zza = "∞";
            } else {
                zza = zzdj.zza(j3);
            }
            sb.append(zza);
        }
        if (this.f4194i > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f4194i);
        }
        if (this.f4189a == 105) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 ? this.f4196k != this.f4190b : this.f4196k != Long.MAX_VALUE) {
            sb.append(", maxUpdateAge=");
            long j4 = this.f4196k;
            if (j4 != Long.MAX_VALUE) {
                str2 = zzdj.zza(j4);
            }
            sb.append(str2);
        }
        long j5 = this.f4192e;
        if (j5 != Long.MAX_VALUE) {
            sb.append(", duration=");
            zzdj.zzb(j5, sb);
        }
        int i4 = this.f4193f;
        if (i4 != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(i4);
        }
        int i5 = this.f4198m;
        if (i5 != 0) {
            sb.append(", ");
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        str = "THROTTLE_NEVER";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str = "THROTTLE_ALWAYS";
                }
            } else {
                str = "THROTTLE_BACKGROUND";
            }
            sb.append(str);
        }
        int i6 = this.f4197l;
        if (i6 != 0) {
            sb.append(", ");
            sb.append(u.d(i6));
        }
        if (this.f4195j) {
            sb.append(", waitForAccurateLocation");
        }
        if (this.f4200o) {
            sb.append(", bypass");
        }
        String str3 = this.f4199n;
        if (str3 != null) {
            sb.append(", moduleId=");
            sb.append(str3);
        }
        WorkSource workSource = this.f4201p;
        if (!d.a(workSource)) {
            sb.append(", ");
            sb.append(workSource);
        }
        zzd zzdVar = this.f4202q;
        if (zzdVar != null) {
            sb.append(", impersonation=");
            sb.append(zzdVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = this.f4189a;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(i4);
        long j3 = this.f4190b;
        AbstractC0822g.N(parcel, 2, 8);
        parcel.writeLong(j3);
        long j4 = this.f4191c;
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(j4);
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(this.f4193f);
        float f3 = this.f4194i;
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeFloat(f3);
        AbstractC0822g.N(parcel, 8, 8);
        parcel.writeLong(this.d);
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(this.f4195j ? 1 : 0);
        AbstractC0822g.N(parcel, 10, 8);
        parcel.writeLong(this.f4192e);
        long j5 = this.f4196k;
        AbstractC0822g.N(parcel, 11, 8);
        parcel.writeLong(j5);
        AbstractC0822g.N(parcel, 12, 4);
        parcel.writeInt(this.f4197l);
        AbstractC0822g.N(parcel, 13, 4);
        parcel.writeInt(this.f4198m);
        AbstractC0822g.C(parcel, 14, this.f4199n, false);
        AbstractC0822g.N(parcel, 15, 4);
        parcel.writeInt(this.f4200o ? 1 : 0);
        AbstractC0822g.B(parcel, 16, this.f4201p, i3, false);
        AbstractC0822g.B(parcel, 17, this.f4202q, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
