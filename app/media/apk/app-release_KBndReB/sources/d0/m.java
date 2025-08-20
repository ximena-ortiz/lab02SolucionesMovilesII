package d0;

import W0.z;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.api.y;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p001authapi.zbb;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.AbstractC0544h;
import e0.C0545i;
import h0.C0573a;
import n0.C0645b;
/* loaded from: classes.dex */
public final class m extends zbb {

    /* renamed from: a  reason: collision with root package name */
    public final RevocationBoundService f4628a;

    public m(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        this.f4628a = revocationBoundService;
    }

    public final void a() {
        AppOpsManager appOpsManager;
        int callingUid = Binder.getCallingUid();
        RevocationBoundService revocationBoundService = this.f4628a;
        j a3 = C0645b.a(revocationBoundService);
        a3.getClass();
        try {
            appOpsManager = (AppOpsManager) ((Context) a3.f4627b).getSystemService("appops");
        } catch (SecurityException unused) {
        }
        if (appOpsManager != null) {
            appOpsManager.checkPackage(callingUid, "com.google.android.gms");
            try {
                PackageInfo packageInfo = revocationBoundService.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                C0545i w3 = C0545i.w(revocationBoundService);
                w3.getClass();
                if (packageInfo != null) {
                    if (!C0545i.C(packageInfo, false)) {
                        if (C0545i.C(packageInfo, true)) {
                            Context context = (Context) w3.f4759b;
                            try {
                                if (!AbstractC0544h.f4755c) {
                                    try {
                                        PackageInfo packageInfo2 = ((Context) C0645b.a(context).f4627b).getPackageManager().getPackageInfo("com.google.android.gms", 64);
                                        C0545i.w(context);
                                        if (packageInfo2 != null && !C0545i.C(packageInfo2, false) && C0545i.C(packageInfo2, true)) {
                                            AbstractC0544h.f4754b = true;
                                        } else {
                                            AbstractC0544h.f4754b = false;
                                        }
                                        AbstractC0544h.f4755c = true;
                                    } catch (PackageManager.NameNotFoundException e3) {
                                        Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e3);
                                        AbstractC0544h.f4755c = true;
                                    }
                                }
                                if (!AbstractC0544h.f4754b && "user".equals(Build.TYPE)) {
                                    Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                                } else {
                                    return;
                                }
                            } catch (Throwable th) {
                                AbstractC0544h.f4755c = true;
                                throw th;
                            }
                        }
                    } else {
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
            throw new SecurityException(z.e("Calling UID ", Binder.getCallingUid(), " is not Google Play services."));
        }
        throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.google.android.gms.common.api.internal.a] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Object, i2.c] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.google.android.gms.common.api.l, c0.a] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object, i2.c] */
    @Override // com.google.android.gms.internal.p001authapi.zbb
    public final boolean zba(int i3, Parcel parcel, Parcel parcel2, int i4) {
        boolean z3;
        BasePendingResult doWrite;
        boolean z4;
        BasePendingResult doWrite2;
        RevocationBoundService revocationBoundService = this.f4628a;
        if (i3 != 1) {
            if (i3 != 2) {
                return false;
            }
            a();
            j.A(revocationBoundService).B();
        } else {
            a();
            b a3 = b.a(revocationBoundService);
            GoogleSignInAccount b3 = a3.b();
            GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.f3898m;
            if (b3 != null) {
                googleSignInOptions = a3.c();
            }
            GoogleSignInOptions googleSignInOptions2 = googleSignInOptions;
            F.h(googleSignInOptions2);
            ?? lVar = new com.google.android.gms.common.api.l(this.f4628a, null, W.b.f1762b, googleSignInOptions2, new com.google.android.gms.common.api.k(new Object(), Looper.getMainLooper()));
            if (b3 != null) {
                o asGoogleApiClient = lVar.asGoogleApiClient();
                Context applicationContext = lVar.getApplicationContext();
                if (lVar.c() == 3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                i.f4624a.a("Revoking access", new Object[0]);
                String e3 = b.a(applicationContext).e("refreshToken");
                i.a(applicationContext);
                if (z4) {
                    if (e3 == null) {
                        C0573a c0573a = d.f4608c;
                        Status status = new Status(4, null, null, null);
                        F.a("Status code must not be SUCCESS", !status.h());
                        doWrite2 = new y(status);
                        doWrite2.setResult((BasePendingResult) status);
                    } else {
                        d dVar = new d(e3);
                        new Thread(dVar).start();
                        doWrite2 = dVar.f4610b;
                    }
                } else {
                    doWrite2 = ((I) asGoogleApiClient).f3967b.doWrite((com.google.android.gms.common.api.l) new h(asGoogleApiClient, 1));
                }
                ?? obj = new Object();
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                doWrite2.addStatusListener(new com.google.android.gms.common.internal.z(doWrite2, taskCompletionSource, obj));
                taskCompletionSource.getTask();
            } else {
                o asGoogleApiClient2 = lVar.asGoogleApiClient();
                Context applicationContext2 = lVar.getApplicationContext();
                if (lVar.c() == 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                i.f4624a.a("Signing out", new Object[0]);
                i.a(applicationContext2);
                if (z3) {
                    Status status2 = Status.f3927e;
                    doWrite = new BasePendingResult(asGoogleApiClient2);
                    doWrite.setResult((BasePendingResult) status2);
                } else {
                    doWrite = ((I) asGoogleApiClient2).f3967b.doWrite((com.google.android.gms.common.api.l) new h(asGoogleApiClient2, 0));
                }
                ?? obj2 = new Object();
                TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                doWrite.addStatusListener(new com.google.android.gms.common.internal.z(doWrite, taskCompletionSource2, obj2));
                taskCompletionSource2.getTask();
            }
        }
        return true;
    }
}
