package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import e0.C0537a;
import e0.C0539c;
import e0.C0540d;
import e0.C0541e;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
/* renamed from: com.google.android.gms.common.internal.f */
/* loaded from: classes.dex */
public abstract class AbstractC0444f {
    public static final int CONNECT_STATE_CONNECTED = 4;
    public static final int CONNECT_STATE_DISCONNECTED = 1;
    public static final int CONNECT_STATE_DISCONNECTING = 5;
    public static final String DEFAULT_ACCOUNT = "<<default account>>";
    public static final String KEY_PENDING_INTENT = "pendingIntent";
    private volatile String zzA;
    private C0537a zzB;
    private boolean zzC;
    private volatile L zzD;
    Q zza;
    final Handler zzb;
    protected InterfaceC0442d zzc;
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final AbstractC0451m zzn;
    private final C0541e zzo;
    private final Object zzp;
    private final Object zzq;
    private InterfaceC0455q zzr;
    private IInterface zzs;
    private final ArrayList zzt;
    private I zzu;
    private int zzv;
    private final InterfaceC0440b zzw;
    private final InterfaceC0441c zzx;
    private final int zzy;
    private final String zzz;
    private static final C0539c[] zze = new C0539c[0];
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};

    public AbstractC0444f(Context context, Looper looper, P p3, int i3, C0457t c0457t, C0457t c0457t2, String str) {
        C0540d c0540d = C0540d.d;
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzB = null;
        this.zzC = false;
        this.zzD = null;
        this.zzd = new AtomicInteger(0);
        F.i(context, "Context must not be null");
        this.zzl = context;
        F.i(looper, "Looper must not be null");
        this.zzm = looper;
        F.i(p3, "Supervisor must not be null");
        this.zzn = p3;
        this.zzo = c0540d;
        this.zzb = new G(this, looper);
        this.zzy = i3;
        this.zzw = c0457t;
        this.zzx = c0457t2;
        this.zzz = str;
    }

    public static void zzj(AbstractC0444f abstractC0444f, L l3) {
        u uVar;
        abstractC0444f.zzD = l3;
        if (abstractC0444f.usesClientTelemetry()) {
            C0448j c0448j = l3.d;
            C0457t b3 = C0457t.b();
            if (c0448j == null) {
                uVar = null;
            } else {
                uVar = c0448j.f4118a;
            }
            synchronized (b3) {
                if (uVar == null) {
                    uVar = C0457t.f4154c;
                } else {
                    u uVar2 = (u) b3.f4155a;
                    if (uVar2 != null) {
                        if (uVar2.f4156a < uVar.f4156a) {
                        }
                    }
                }
                b3.f4155a = uVar;
            }
        }
    }

    public static /* bridge */ /* synthetic */ void zzk(AbstractC0444f abstractC0444f, int i3) {
        int i4;
        int i5;
        synchronized (abstractC0444f.zzp) {
            i4 = abstractC0444f.zzv;
        }
        if (i4 == 3) {
            abstractC0444f.zzC = true;
            i5 = 5;
        } else {
            i5 = 4;
        }
        Handler handler = abstractC0444f.zzb;
        handler.sendMessage(handler.obtainMessage(i5, abstractC0444f.zzd.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean zzn(AbstractC0444f abstractC0444f, int i3, int i4, IInterface iInterface) {
        synchronized (abstractC0444f.zzp) {
            try {
                if (abstractC0444f.zzv != i3) {
                    return false;
                }
                abstractC0444f.a(i4, iInterface);
                return true;
            } finally {
            }
        }
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot read field "wordsInUse" because "set" is null
        	at java.base/java.util.BitSet.or(BitSet.java:943)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:732)
        	at jadx.core.utils.BlockUtils.getPathCross(BlockUtils.java:811)
        	at jadx.core.dex.visitors.regions.IfMakerHelper.restructureIf(IfMakerHelper.java:88)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:706)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:730)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:155)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:94)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public static /* bridge */ /* synthetic */ boolean zzo(com.google.android.gms.common.internal.AbstractC0444f r2) {
        /*
            boolean r0 = r2.zzC
            r1 = 0
            if (r0 == 0) goto L6
            goto L24
        L6:
            java.lang.String r0 = r2.getServiceDescriptor()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L11
            goto L24
        L11:
            java.lang.String r0 = r2.getLocalStartServiceAction()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1c
            goto L24
        L1c:
            java.lang.String r2 = r2.getServiceDescriptor()     // Catch: java.lang.ClassNotFoundException -> L24
            java.lang.Class.forName(r2)     // Catch: java.lang.ClassNotFoundException -> L24
            r1 = 1
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.AbstractC0444f.zzo(com.google.android.gms.common.internal.f):boolean");
    }

    public final void a(int i3, IInterface iInterface) {
        boolean z3;
        boolean z4;
        boolean z5;
        Q q3;
        Q q4;
        if (i3 != 4) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (iInterface == null) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z3 == z4) {
            z5 = true;
        } else {
            z5 = false;
        }
        F.c(z5);
        synchronized (this.zzp) {
            try {
                this.zzv = i3;
                this.zzs = iInterface;
                if (i3 != 1) {
                    if (i3 != 2 && i3 != 3) {
                        if (i3 == 4) {
                            F.h(iInterface);
                            onConnectedLocked(iInterface);
                        }
                    } else {
                        I i4 = this.zzu;
                        if (i4 != null && (q4 = this.zza) != null) {
                            Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + q4.f4103a + " on " + q4.f4104b);
                            AbstractC0451m abstractC0451m = this.zzn;
                            String str = this.zza.f4103a;
                            F.h(str);
                            String str2 = this.zza.f4104b;
                            zze();
                            abstractC0451m.b(str, str2, i4, this.zza.f4105c);
                            this.zzd.incrementAndGet();
                        }
                        I i5 = new I(this, this.zzd.get());
                        this.zzu = i5;
                        if (this.zzv == 3 && getLocalStartServiceAction() != null) {
                            q3 = new Q(getContext().getPackageName(), getLocalStartServiceAction(), false);
                        } else {
                            q3 = new Q(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup());
                        }
                        this.zza = q3;
                        if (q3.f4105c && getMinApkVersion() < 17895000) {
                            throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.f4103a)));
                        }
                        AbstractC0451m abstractC0451m2 = this.zzn;
                        String str3 = this.zza.f4103a;
                        F.h(str3);
                        if (!abstractC0451m2.c(new M(str3, this.zza.f4104b, this.zza.f4105c), i5, zze(), getBindServiceExecutor())) {
                            Q q5 = this.zza;
                            Log.w("GmsClient", "unable to connect to service: " + q5.f4103a + " on " + q5.f4104b);
                            zzl(16, null, this.zzd.get());
                        }
                    }
                } else {
                    I i6 = this.zzu;
                    if (i6 != null) {
                        AbstractC0451m abstractC0451m3 = this.zzn;
                        String str4 = this.zza.f4103a;
                        F.h(str4);
                        String str5 = this.zza.f4104b;
                        zze();
                        abstractC0451m3.b(str4, str5, i6, this.zza.f4105c);
                        this.zzu = null;
                    }
                }
            } finally {
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int c3 = this.zzo.c(this.zzl, getMinApkVersion());
        if (c3 != 0) {
            a(1, null);
            triggerNotAvailable(new C0457t(this), c3, null);
            return;
        }
        connect(new C0457t(this));
    }

    public final void checkConnected() {
        if (isConnected()) {
            return;
        }
        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public void connect(InterfaceC0442d interfaceC0442d) {
        F.i(interfaceC0442d, "Connection progress callbacks cannot be null.");
        this.zzc = interfaceC0442d;
        a(2, null);
    }

    public abstract IInterface createServiceInterface(IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        synchronized (this.zzt) {
            try {
                int size = this.zzt.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((C) this.zzt.get(i3)).c();
                }
                this.zzt.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        a(1, null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i3;
        IInterface iInterface;
        InterfaceC0455q interfaceC0455q;
        synchronized (this.zzp) {
            i3 = this.zzv;
            iInterface = this.zzs;
        }
        synchronized (this.zzq) {
            interfaceC0455q = this.zzr;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            printWriter.print("UNKNOWN");
                        } else {
                            printWriter.print("DISCONNECTING");
                        }
                    } else {
                        printWriter.print("CONNECTED");
                    }
                } else {
                    printWriter.print("LOCAL_CONNECTING");
                }
            } else {
                printWriter.print("REMOTE_CONNECTING");
            }
        } else {
            printWriter.print("DISCONNECTED");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) getServiceDescriptor()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (interfaceC0455q == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(((E) interfaceC0455q).asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzh > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j3 = this.zzh;
            String format = simpleDateFormat.format(new Date(j3));
            append.println(j3 + " " + format);
        }
        if (this.zzg > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i4 = this.zzf;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        printWriter.append((CharSequence) String.valueOf(i4));
                    } else {
                        printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
                    }
                } else {
                    printWriter.append("CAUSE_NETWORK_LOST");
                }
            } else {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            }
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j4 = this.zzg;
            String format2 = simpleDateFormat.format(new Date(j4));
            append2.println(j4 + " " + format2);
        }
        if (this.zzj > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) v0.u.a(this.zzi));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j5 = this.zzj;
            String format3 = simpleDateFormat.format(new Date(j5));
            append3.println(j5 + " " + format3);
        }
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public abstract Account getAccount();

    public C0539c[] getApiFeatures() {
        return zze;
    }

    public final C0539c[] getAvailableFeatures() {
        L l3 = this.zzD;
        if (l3 == null) {
            return null;
        }
        return l3.f4086b;
    }

    public abstract Executor getBindServiceExecutor();

    public Bundle getConnectionHint() {
        return null;
    }

    public final Context getContext() {
        return this.zzl;
    }

    public String getEndpointPackageName() {
        Q q3;
        if (isConnected() && (q3 = this.zza) != null) {
            return q3.f4104b;
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public final Looper getLooper() {
        return this.zzm;
    }

    public abstract int getMinApkVersion();

    public void getRemoteService(InterfaceC0452n interfaceC0452n, Set<Scope> set) {
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        String str = this.zzA;
        int i3 = C0541e.f4750a;
        Scope[] scopeArr = C0449k.f4123q;
        Bundle bundle = new Bundle();
        int i4 = this.zzy;
        C0539c[] c0539cArr = C0449k.f4124r;
        C0449k c0449k = new C0449k(6, i4, i3, null, null, scopeArr, bundle, null, c0539cArr, c0539cArr, true, 0, false, str);
        c0449k.d = this.zzl.getPackageName();
        c0449k.f4130i = getServiceRequestExtraArgs;
        if (set != null) {
            c0449k.f4129f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account(DEFAULT_ACCOUNT, "com.google");
            }
            c0449k.f4131j = account;
            if (interfaceC0452n != null) {
                c0449k.f4128e = interfaceC0452n.asBinder();
            }
        } else if (requiresAccount()) {
            c0449k.f4131j = getAccount();
        }
        c0449k.f4132k = zze;
        c0449k.f4133l = getApiFeatures();
        if (usesClientTelemetry()) {
            c0449k.f4136o = true;
        }
        try {
            synchronized (this.zzq) {
                try {
                    InterfaceC0455q interfaceC0455q = this.zzr;
                    if (interfaceC0455q != null) {
                        ((E) interfaceC0455q).a(new H(this, this.zzd.get()), c0449k);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e3) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e3);
            triggerConnectionSuspended(3);
        } catch (RemoteException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        } catch (SecurityException e5) {
            throw e5;
        } catch (RuntimeException e6) {
            e = e6;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        }
    }

    public abstract Set getScopes();

    public final IInterface getService() {
        IInterface iInterface;
        synchronized (this.zzp) {
            try {
                if (this.zzv != 5) {
                    checkConnected();
                    iInterface = this.zzs;
                    F.i(iInterface, "Client is connected but service is null");
                } else {
                    throw new DeadObjectException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public IBinder getServiceBrokerBinder() {
        synchronized (this.zzq) {
            try {
                InterfaceC0455q interfaceC0455q = this.zzr;
                if (interfaceC0455q == null) {
                    return null;
                }
                return ((E) interfaceC0455q).asBinder();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract String getServiceDescriptor();

    public Intent getSignInIntent() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public abstract String getStartServiceAction();

    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public C0448j getTelemetryConfiguration() {
        L l3 = this.zzD;
        if (l3 == null) {
            return null;
        }
        return l3.d;
    }

    public boolean getUseDynamicLookup() {
        if (getMinApkVersion() >= 211700000) {
            return true;
        }
        return false;
    }

    public boolean hasConnectionInfo() {
        return this.zzD != null;
    }

    public boolean isConnected() {
        boolean z3;
        synchronized (this.zzp) {
            if (this.zzv == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    public boolean isConnecting() {
        boolean z3;
        synchronized (this.zzp) {
            int i3 = this.zzv;
            z3 = true;
            if (i3 != 2 && i3 != 3) {
                z3 = false;
            }
        }
        return z3;
    }

    public void onConnectedLocked(IInterface iInterface) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(C0537a c0537a) {
        this.zzi = c0537a.f4741b;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i3) {
        this.zzf = i3;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i3, IBinder iBinder, Bundle bundle, int i4) {
        this.zzb.sendMessage(this.zzb.obtainMessage(1, i4, -1, new J(this, i3, iBinder, bundle)));
    }

    public void onUserSignOut(InterfaceC0443e interfaceC0443e) {
        j1.c cVar = (j1.c) interfaceC0443e;
        ((com.google.android.gms.common.api.internal.G) cVar.f5300b).f3964n.f4036n.post(new a2.K(cVar, 18));
    }

    public boolean providesSignIn() {
        return false;
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionTag(String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i3) {
        this.zzb.sendMessage(this.zzb.obtainMessage(6, this.zzd.get(), i3));
    }

    public void triggerNotAvailable(InterfaceC0442d interfaceC0442d, int i3, PendingIntent pendingIntent) {
        F.i(interfaceC0442d, "Connection progress callbacks cannot be null.");
        this.zzc = interfaceC0442d;
        this.zzb.sendMessage(this.zzb.obtainMessage(3, this.zzd.get(), i3, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    public final String zze() {
        String str = this.zzz;
        if (str == null) {
            return this.zzl.getClass().getName();
        }
        return str;
    }

    public final void zzl(int i3, Bundle bundle, int i4) {
        this.zzb.sendMessage(this.zzb.obtainMessage(7, i4, -1, new K(this, i3)));
    }

    public void disconnect(String str) {
        this.zzk = str;
        disconnect();
    }
}
