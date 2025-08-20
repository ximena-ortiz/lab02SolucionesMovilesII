package A1;

import C1.AbstractActivityC0042e;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Build;
import android.os.WorkSource;
import android.util.SparseArray;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.internal.location.zzce;
import com.google.android.gms.location.LocationRequest;
import l.AbstractC0613e;
import v0.u;
/* loaded from: classes.dex */
public final class k implements M1.p, M1.o {

    /* renamed from: a  reason: collision with root package name */
    public AbstractActivityC0042e f14a;

    /* renamed from: b  reason: collision with root package name */
    public zzbp f15b;

    /* renamed from: c  reason: collision with root package name */
    public zzce f16c;
    public LocationRequest d;

    /* renamed from: e  reason: collision with root package name */
    public v0.l f17e;

    /* renamed from: f  reason: collision with root package name */
    public j f18f;

    /* renamed from: g  reason: collision with root package name */
    public f f19g;

    /* renamed from: h  reason: collision with root package name */
    public Double f20h;

    /* renamed from: i  reason: collision with root package name */
    public long f21i = 5000;

    /* renamed from: j  reason: collision with root package name */
    public long f22j = 2500;

    /* renamed from: k  reason: collision with root package name */
    public Integer f23k = 100;

    /* renamed from: l  reason: collision with root package name */
    public float f24l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    public M1.g f25m;

    /* renamed from: n  reason: collision with root package name */
    public L1.i f26n;

    /* renamed from: o  reason: collision with root package name */
    public L1.i f27o;

    /* renamed from: p  reason: collision with root package name */
    public L1.i f28p;

    /* renamed from: q  reason: collision with root package name */
    public final LocationManager f29q;

    /* renamed from: r  reason: collision with root package name */
    public final h f30r;

    /* JADX WARN: Type inference failed for: r1v1, types: [android.util.SparseArray, A1.h] */
    public k(Context context) {
        ?? sparseArray = new SparseArray();
        sparseArray.put(0, 105);
        sparseArray.put(1, 104);
        sparseArray.put(2, 102);
        sparseArray.put(3, 100);
        sparseArray.put(4, 100);
        sparseArray.put(5, 104);
        this.f30r = sparseArray;
        this.f14a = null;
        this.f29q = (LocationManager) context.getSystemService("location");
    }

    @Override // M1.o
    public final boolean a(int i3, int i4, Intent intent) {
        L1.i iVar;
        if (i3 != 1) {
            if (i3 != 4097 || (iVar = this.f27o) == null) {
                return false;
            }
            if (i4 == -1) {
                iVar.c(1);
            } else {
                iVar.c(0);
            }
            this.f27o = null;
            return true;
        }
        L1.i iVar2 = this.f26n;
        if (iVar2 == null) {
            return false;
        }
        if (i4 == -1) {
            i();
            return true;
        }
        iVar2.a(null, "SERVICE_STATUS_DISABLED", "Failed to get location. Location services disabled");
        this.f26n = null;
        return true;
    }

    @Override // M1.p
    public final boolean b(int i3, String[] strArr, int[] iArr) {
        boolean b3;
        if (i3 != 34 || strArr.length != 1 || !strArr[0].equals("android.permission.ACCESS_FINE_LOCATION")) {
            return false;
        }
        if (iArr[0] == 0) {
            if (this.f28p != null || this.f25m != null) {
                i();
            }
            L1.i iVar = this.f26n;
            if (iVar != null) {
                iVar.c(1);
                this.f26n = null;
            }
        } else {
            AbstractActivityC0042e abstractActivityC0042e = this.f14a;
            if (abstractActivityC0042e == null) {
                b3 = false;
            } else {
                b3 = AbstractC0613e.b(abstractActivityC0042e, "android.permission.ACCESS_FINE_LOCATION");
            }
            if (!b3) {
                h("PERMISSION_DENIED_NEVER_ASK", "Location permission denied forever - please open app settings");
                L1.i iVar2 = this.f26n;
                if (iVar2 != null) {
                    iVar2.c(2);
                    this.f26n = null;
                }
            } else {
                h("PERMISSION_DENIED", "Location permission denied");
                L1.i iVar3 = this.f26n;
                if (iVar3 != null) {
                    iVar3.c(0);
                    this.f26n = null;
                }
            }
        }
        return true;
    }

    public final boolean c() {
        AbstractActivityC0042e abstractActivityC0042e = this.f14a;
        if (abstractActivityC0042e != null) {
            if (m.h.checkSelfPermission(abstractActivityC0042e, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                return true;
            }
            return false;
        }
        this.f26n.a(null, "MISSING_ACTIVITY", "You should not checkPermissions activation outside of an activity.");
        throw new ActivityNotFoundException();
    }

    public final boolean d() {
        boolean isLocationEnabled;
        int i3 = Build.VERSION.SDK_INT;
        LocationManager locationManager = this.f29q;
        if (i3 >= 28) {
            isLocationEnabled = locationManager.isLocationEnabled();
            return isLocationEnabled;
        }
        boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean isProviderEnabled2 = locationManager.isProviderEnabled("network");
        if (!isProviderEnabled && !isProviderEnabled2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [A1.f] */
    public final void e() {
        j jVar = this.f18f;
        if (jVar != null) {
            this.f15b.removeLocationUpdates(jVar);
            this.f18f = null;
        }
        this.f18f = new j(this);
        if (Build.VERSION.SDK_INT >= 24) {
            this.f19g = new OnNmeaMessageListener() { // from class: A1.f
                @Override // android.location.OnNmeaMessageListener
                public final void onNmeaMessage(String str, long j3) {
                    k kVar = k.this;
                    kVar.getClass();
                    if (str.startsWith("$")) {
                        String[] split = str.split(",");
                        if (split[0].startsWith("$GPGGA") && split.length > 9 && !split[9].isEmpty()) {
                            kVar.f20h = Double.valueOf(Double.parseDouble(split[9]));
                        }
                    }
                }
            };
        }
    }

    public final void f() {
        boolean z3;
        boolean z4;
        LocationRequest locationRequest = new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        this.d = locationRequest;
        long j3 = this.f21i;
        if (j3 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("intervalMillis must be greater than or equal to 0", z3);
        long j4 = locationRequest.f4191c;
        long j5 = locationRequest.f4190b;
        if (j4 == j5 / 6) {
            locationRequest.f4191c = j3 / 6;
        }
        if (locationRequest.f4196k == j5) {
            locationRequest.f4196k = j3;
        }
        locationRequest.f4190b = j3;
        LocationRequest locationRequest2 = this.d;
        long j6 = this.f22j;
        locationRequest2.getClass();
        if (j6 >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        F.b("illegal fastest interval: %d", z4, Long.valueOf(j6));
        locationRequest2.f4191c = j6;
        LocationRequest locationRequest3 = this.d;
        int intValue = this.f23k.intValue();
        locationRequest3.getClass();
        u.b(intValue);
        locationRequest3.f4189a = intValue;
        LocationRequest locationRequest4 = this.d;
        float f3 = this.f24l;
        if (f3 >= 0.0f) {
            locationRequest4.f4194i = f3;
            return;
        }
        locationRequest4.getClass();
        throw new IllegalArgumentException("invalid displacement: " + f3);
    }

    public final void g() {
        if (this.f14a != null) {
            if (c()) {
                this.f26n.c(1);
                return;
            } else {
                AbstractC0613e.a(this.f14a, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 34);
                return;
            }
        }
        this.f26n.a(null, "MISSING_ACTIVITY", "You should not requestPermissions activation outside of an activity.");
        throw new ActivityNotFoundException();
    }

    public final void h(String str, String str2) {
        L1.i iVar = this.f28p;
        if (iVar != null) {
            iVar.a(null, str, str2);
            this.f28p = null;
        }
        M1.g gVar = this.f25m;
        if (gVar != null) {
            gVar.b(str, str2, null);
            this.f25m = null;
        }
    }

    public final void i() {
        if (this.f14a != null) {
            this.f16c.checkLocationSettings(this.f17e).addOnSuccessListener(this.f14a, new e(this)).addOnFailureListener(this.f14a, new e(this));
        } else {
            this.f26n.a(null, "MISSING_ACTIVITY", "You should not requestLocation activation outside of an activity.");
            throw new ActivityNotFoundException();
        }
    }
}
