package com.google.android.gms.internal.location;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.C0445g;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.location.LocationRequest;
import f0.AbstractC0557a;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import l0.d;
import w0.AbstractC0822g;
@Deprecated
/* loaded from: classes.dex */
public final class zzdd extends AbstractC0557a {
    public static final Parcelable.Creator<zzdd> CREATOR = new zzde();
    LocationRequest zza;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    public zzdd(LocationRequest locationRequest, List list, boolean z3, boolean z4, String str, boolean z5, boolean z6, String str2, long j3) {
        boolean z7;
        long j4;
        long j5;
        int i3;
        boolean z8;
        int i4;
        boolean z9;
        WorkSource workSource;
        boolean z10;
        int i5;
        boolean z11;
        int i6;
        Object[] objArr;
        int i7 = locationRequest.f4189a;
        long j6 = locationRequest.f4190b;
        long j7 = locationRequest.f4191c;
        long j8 = locationRequest.d;
        long j9 = locationRequest.f4192e;
        int i8 = locationRequest.f4193f;
        float f3 = locationRequest.f4194i;
        boolean z12 = locationRequest.f4195j;
        long j10 = locationRequest.f4196k;
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
                z7 = z12;
                j4 = j10;
                j5 = j9;
                i3 = i8;
                z8 = true;
                i4 = 2;
                z9 = false;
            } else {
                WorkSource workSource2 = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C0445g c0445g = (C0445g) it.next();
                    boolean z13 = z12;
                    int i9 = c0445g.f4107a;
                    long j11 = j10;
                    Method method = d.f5406b;
                    long j12 = j9;
                    if (method != null) {
                        String str3 = c0445g.f4108b;
                        try {
                            i6 = i8;
                        } catch (Exception e3) {
                            e = e3;
                            i6 = i8;
                        }
                        try {
                            method.invoke(workSource2, Integer.valueOf(i9), str3 == null ? "" : str3);
                        } catch (Exception e4) {
                            e = e4;
                            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                            i8 = i6;
                            z12 = z13;
                            j10 = j11;
                            j9 = j12;
                        }
                    } else {
                        i6 = i8;
                        Method method2 = d.f5405a;
                        if (method2 != null) {
                            try {
                            } catch (Exception e5) {
                                e = e5;
                            }
                            try {
                                objArr = new Object[1];
                            } catch (Exception e6) {
                                e = e6;
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                                i8 = i6;
                                z12 = z13;
                                j10 = j11;
                                j9 = j12;
                            }
                            try {
                                objArr[0] = Integer.valueOf(i9);
                                method2.invoke(workSource2, objArr);
                            } catch (Exception e7) {
                                e = e7;
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                                i8 = i6;
                                z12 = z13;
                                j10 = j11;
                                j9 = j12;
                            }
                            i8 = i6;
                            z12 = z13;
                            j10 = j11;
                            j9 = j12;
                        }
                    }
                    i8 = i6;
                    z12 = z13;
                    j10 = j11;
                    j9 = j12;
                }
                z7 = z12;
                j4 = j10;
                j5 = j9;
                i3 = i8;
                z8 = true;
                i4 = 2;
                z9 = false;
                workSource = workSource2;
            }
        } else {
            z7 = z12;
            j4 = j10;
            j5 = j9;
            i3 = i8;
            z8 = true;
            i4 = 2;
            z9 = false;
            workSource = locationRequest.f4201p;
        }
        if (z3) {
            z10 = z8;
        } else {
            z10 = locationRequest.f4197l;
        }
        if (z4) {
            i5 = i4;
        } else {
            i5 = locationRequest.f4198m;
        }
        String str4 = locationRequest.f4199n;
        if (str != null) {
            if (Build.VERSION.SDK_INT < 30) {
                str4 = str;
            }
        } else if (str2 != null && Build.VERSION.SDK_INT < 30) {
            str4 = str2;
        }
        String str5 = str4;
        if (z5) {
            z11 = z8;
        } else {
            z11 = locationRequest.f4200o;
        }
        z7 = z6 ? z8 : z7;
        if (j3 != Long.MAX_VALUE) {
            if (j3 != -1 && j3 < 0) {
                z8 = z9;
            }
            F.a("maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE", z8);
            j4 = j3;
        }
        if (j7 == -1) {
            j7 = j6;
        } else if (i7 != 105) {
            j7 = Math.min(j7, j6);
        }
        this.zza = new LocationRequest(i7, j6, j7, Math.max(j8, j6), Long.MAX_VALUE, j5, i3, f3, z7, j4 == -1 ? j6 : j4, z10, i5, str5, z11, new WorkSource(workSource), locationRequest.f4202q);
    }

    @Deprecated
    public static zzdd zza(String str, LocationRequest locationRequest) {
        return new zzdd(locationRequest, null, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzdd) {
            return F.k(this.zza, ((zzdd) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.zza, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
