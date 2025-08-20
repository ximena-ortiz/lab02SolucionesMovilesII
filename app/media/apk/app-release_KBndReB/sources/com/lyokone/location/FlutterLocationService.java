package com.lyokone.location;

import A1.b;
import A1.k;
import A1.l;
import A1.o;
import C1.AbstractActivityC0042e;
import L1.i;
import M1.p;
import android.app.Activity;
import android.app.Notification;
import android.app.Service;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.internal.location.zzce;
import com.google.android.gms.location.LocationRequest;
import j2.d;
import java.util.ArrayList;
import java.util.Map;
import k2.r;
import l.AbstractC0613e;
import l.m;
/* loaded from: classes.dex */
public final class FlutterLocationService extends Service implements p {

    /* renamed from: a  reason: collision with root package name */
    public final l f4596a = new l(this);

    /* renamed from: b  reason: collision with root package name */
    public boolean f4597b;

    /* renamed from: c  reason: collision with root package name */
    public AbstractActivityC0042e f4598c;
    public b d;

    /* renamed from: e  reason: collision with root package name */
    public k f4599e;

    /* renamed from: f  reason: collision with root package name */
    public i f4600f;

    public final Map a(o oVar) {
        b bVar = this.d;
        if (bVar != null) {
            boolean z3 = this.f4597b;
            String str = ((o) bVar.f6b).f38a;
            String str2 = oVar.f38a;
            if (!kotlin.jvm.internal.i.a(str2, str)) {
                bVar.n0(str2);
            }
            bVar.o0(oVar, z3);
            bVar.f6b = oVar;
        }
        if (this.f4597b) {
            return r.E(new d("channelId", "flutter_location_channel_01"), new d("notificationId", 75418));
        }
        return null;
    }

    @Override // M1.p
    public final boolean b(int i3, String[] permissions, int[] grantResults) {
        boolean z3;
        kotlin.jvm.internal.i.e(permissions, "permissions");
        kotlin.jvm.internal.i.e(grantResults, "grantResults");
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29 && i3 == 641 && permissions.length == 2 && kotlin.jvm.internal.i.a(permissions[0], "android.permission.ACCESS_FINE_LOCATION") && kotlin.jvm.internal.i.a(permissions[1], "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (grantResults[0] == 0 && grantResults[1] == 0) {
                c();
                i iVar = this.f4600f;
                if (iVar != null) {
                    iVar.c(1);
                }
                this.f4600f = null;
            } else {
                if (i4 >= 29) {
                    AbstractActivityC0042e abstractActivityC0042e = this.f4598c;
                    if (abstractActivityC0042e != null) {
                        z3 = AbstractC0613e.b(abstractActivityC0042e, "android.permission.ACCESS_BACKGROUND_LOCATION");
                    } else {
                        throw new ActivityNotFoundException();
                    }
                } else {
                    z3 = false;
                }
                if (!z3) {
                    i iVar2 = this.f4600f;
                    if (iVar2 != null) {
                        iVar2.a(null, "PERMISSION_DENIED_NEVER_ASK", "Background location permission denied forever - please open app settings");
                    }
                } else {
                    i iVar3 = this.f4600f;
                    if (iVar3 != null) {
                        iVar3.a(null, "PERMISSION_DENIED", "Background location permission denied");
                    }
                }
                this.f4600f = null;
            }
        }
        return false;
    }

    public final void c() {
        if (this.f4597b) {
            Log.d("FlutterLocationService", "Service already in foreground mode.");
            return;
        }
        Log.d("FlutterLocationService", "Start service in foreground mode.");
        b bVar = this.d;
        kotlin.jvm.internal.i.b(bVar);
        bVar.n0(((o) bVar.f6b).f38a);
        Notification a3 = ((m) bVar.f7c).a();
        kotlin.jvm.internal.i.d(a3, "builder.build()");
        startForeground(75418, a3);
        this.f4597b = true;
    }

    public final void d(Activity activity) {
        LocationManager locationManager;
        AbstractActivityC0042e abstractActivityC0042e = (AbstractActivityC0042e) activity;
        this.f4598c = abstractActivityC0042e;
        k kVar = this.f4599e;
        if (kVar != null) {
            kVar.f14a = abstractActivityC0042e;
            if (activity != null) {
                int i3 = v0.k.f5875a;
                kVar.f15b = new zzbp(activity);
                kVar.f16c = new zzce(activity);
                kVar.e();
                kVar.f();
                ArrayList arrayList = new ArrayList();
                LocationRequest locationRequest = kVar.d;
                if (locationRequest != null) {
                    arrayList.add(locationRequest);
                }
                kVar.f17e = new v0.l(arrayList, false, false);
                return;
            }
            zzbp zzbpVar = kVar.f15b;
            if (zzbpVar != null) {
                zzbpVar.removeLocationUpdates(kVar.f18f);
            }
            kVar.f15b = null;
            kVar.f16c = null;
            if (Build.VERSION.SDK_INT >= 24 && (locationManager = kVar.f29q) != null) {
                locationManager.removeNmeaListener(kVar.f19g);
                kVar.f19g = null;
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Log.d("FlutterLocationService", "Binding to location service.");
        return this.f4596a;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, A1.b] */
    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.d("FlutterLocationService", "Creating service.");
        this.f4599e = new k(getApplicationContext());
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.i.d(applicationContext, "applicationContext");
        ?? obj = new Object();
        obj.f5a = applicationContext;
        obj.f6b = new o("Location background service", "Location background service running", "navigation_empty_icon", null, null, null, false);
        m mVar = new m(applicationContext, "flutter_location_channel_01");
        mVar.f5376h = 1;
        obj.f7c = mVar;
        obj.o0((o) obj.f6b, false);
        this.d = obj;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.d("FlutterLocationService", "Destroying service.");
        this.f4599e = null;
        this.d = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        Log.d("FlutterLocationService", "Unbinding from location service.");
        return super.onUnbind(intent);
    }
}
