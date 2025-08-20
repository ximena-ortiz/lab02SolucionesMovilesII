package a2;

import W1.C0173z;
import Y1.AbstractC0218x;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import b2.C0347c;
import b2.C0357m;
import c1.AbstractC0384b;
import c1.EnumC0403u;
import com.google.android.gms.internal.maps.zzc;
import e0.C0537a;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import w0.BinderC0823h;
import w0.InterfaceC0817b;
import w0.InterfaceC0818c;
import w0.InterfaceC0819d;
import w0.InterfaceC0820e;
import y.AbstractComponentCallbacksC0856t;
import y.DialogInterface$OnCancelListenerC0853p;
/* loaded from: classes.dex */
public final class K implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2803a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2804b;

    public /* synthetic */ K(Object obj, int i3) {
        this.f2803a = i3;
        this.f2804b = obj;
    }

    private final void a() {
        ((C0357m) this.f2804b).getClass();
        C0357m c0357m = (C0357m) this.f2804b;
        c0357m.f3561o.execute(c0357m.f3566t);
        synchronized (((C0357m) this.f2804b).f3557k) {
            C0357m c0357m2 = (C0357m) this.f2804b;
            c0357m2.f3536C = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            c0357m2.v();
        }
        ((C0357m) this.f2804b).getClass();
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.f2803a) {
            case 0:
                ((L) this.f2804b).f2813a.j();
                return;
            case 1:
                ((S) this.f2804b).f2886a.f();
                return;
            case 2:
                C0314w0 c0314w0 = (C0314w0) ((RunnableC0245G) this.f2804b).f2754b;
                InterfaceC0256c1 interfaceC0256c1 = c0314w0.f3322r;
                c0314w0.f3321q = null;
                c0314w0.f3322r = null;
                interfaceC0256c1.e(Y1.m0.f2532n.g("InternalSubchannel closed transport due to address change"));
                return;
            case 3:
                ((U0) ((C0243E) this.f2804b).f2747b).C();
                return;
            case 4:
                U0 u02 = ((M0) this.f2804b).f2821e;
                u02.f2959p.d();
                if (u02.f2968z) {
                    u02.f2967y.k();
                    return;
                }
                return;
            case 5:
                C0314w0 c0314w02 = ((T0) this.f2804b).f2903f;
                Y1.m0 m0Var = U0.f2915k0;
                c0314w02.getClass();
                c0314w02.f3315k.execute(new RunnableC0294p0(c0314w02, m0Var, 0));
                return;
            case 6:
                C0295p1 c0295p1 = (C0295p1) this.f2804b;
                c0295p1.f3249k = null;
                if (c0295p1.f3246h.b()) {
                    c0295p1.e();
                    return;
                }
                return;
            case 7:
                ((AbstractC0218x) ((C0289n1) this.f2804b).f3231c).l();
                return;
            case 8:
                J0 j02 = (J0) this.f2804b;
                if (!j02.f2802z) {
                    j02.u.f();
                    return;
                }
                return;
            case n1.H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                N1 n12 = (N1) this.f2804b;
                P1 p12 = n12.f2836b;
                Y1.W w3 = J0.f2771E;
                ((J0) n12.f2837c.f3194c).r(p12);
                return;
            case n1.H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                ((U1) this.f2804b).k();
                return;
            case 11:
                synchronized (((androidx.lifecycle.y) this.f2804b).f3422a) {
                    obj = ((androidx.lifecycle.y) this.f2804b).f3426f;
                    ((androidx.lifecycle.y) this.f2804b).f3426f = androidx.lifecycle.y.f3421k;
                }
                ((androidx.lifecycle.y) this.f2804b).h(obj);
                return;
            case n1.A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                C0347c c0347c = (C0347c) this.f2804b;
                try {
                    L2.b bVar = c0347c.f3463k;
                    if (bVar != null) {
                        L2.d dVar = c0347c.f3457b;
                        long j3 = dVar.f910b;
                        if (j3 > 0) {
                            bVar.c(dVar, j3);
                        }
                    }
                } catch (IOException e3) {
                    c0347c.d.q(e3);
                }
                L2.d dVar2 = c0347c.f3457b;
                C0357m c0357m = c0347c.d;
                try {
                    L2.b bVar2 = c0347c.f3463k;
                    if (bVar2 != null) {
                        bVar2.close();
                    }
                } catch (IOException e4) {
                    c0357m.q(e4);
                }
                try {
                    Socket socket = c0347c.f3464l;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (IOException e5) {
                    c0357m.q(e5);
                    return;
                }
            case 13:
                C0263f c0263f = (C0263f) this.f2804b;
                long j4 = c0263f.f3127a;
                long max = Math.max(2 * j4, j4);
                C0266g c0266g = (C0266g) c0263f.f3128b;
                if (c0266g.f3136b.compareAndSet(j4, max)) {
                    C0266g.f3134c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{c0266g.f3135a, Long.valueOf(max)});
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                try {
                    c.n.f((c.n) this.f2804b);
                    return;
                } catch (IllegalStateException e6) {
                    if (TextUtils.equals(e6.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        return;
                    }
                    throw e6;
                } catch (NullPointerException e7) {
                    if (!TextUtils.equals(e7.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e7;
                    }
                    return;
                }
            case 16:
                AbstractC0384b abstractC0384b = (AbstractC0384b) this.f2804b;
                if (abstractC0384b.c()) {
                    abstractC0384b.a(EnumC0403u.f3775a, Y1.m0.f2523e);
                    return;
                }
                return;
            case n1.H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                ((com.google.android.gms.common.api.internal.G) this.f2804b).h();
                return;
            case n1.H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                com.google.android.gms.common.api.g gVar = ((com.google.android.gms.common.api.internal.G) ((j1.c) this.f2804b).f5300b).f3954b;
                gVar.disconnect(gVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 19:
                ((com.google.android.gms.common.api.internal.T) this.f2804b).f3990h.f(new C0537a(4));
                return;
            case 20:
                W1.r rVar = (W1.r) this.f2804b;
                C0173z c0173z = rVar.f2154a;
                if (c0173z != null) {
                    x0.f fVar = (x0.f) c0173z.f2207b;
                    try {
                        BinderC0823h binderC0823h = new BinderC0823h((InterfaceC0817b) rVar);
                        Parcel zza = fVar.zza();
                        zzc.zze(zza, binderC0823h);
                        fVar.zzc(32, zza);
                        try {
                            BinderC0823h binderC0823h2 = new BinderC0823h((InterfaceC0818c) rVar);
                            Parcel zza2 = fVar.zza();
                            zzc.zze(zza2, binderC0823h2);
                            fVar.zzc(84, zza2);
                            try {
                                BinderC0823h binderC0823h3 = new BinderC0823h((InterfaceC0819d) rVar);
                                Parcel zza3 = fVar.zza();
                                zzc.zze(zza3, binderC0823h3);
                                fVar.zzc(30, zza3);
                                try {
                                    BinderC0823h binderC0823h4 = new BinderC0823h((InterfaceC0820e) rVar);
                                    Parcel zza4 = fVar.zza();
                                    zzc.zze(zza4, binderC0823h4);
                                    fVar.zzc(31, zza4);
                                    try {
                                        BinderC0823h binderC0823h5 = new BinderC0823h(rVar);
                                        Parcel zza5 = fVar.zza();
                                        zzc.zze(zza5, binderC0823h5);
                                        fVar.zzc(33, zza5);
                                        return;
                                    } catch (RemoteException e8) {
                                        throw new RuntimeException(e8);
                                    }
                                } catch (RemoteException e9) {
                                    throw new RuntimeException(e9);
                                }
                            } catch (RemoteException e10) {
                                throw new RuntimeException(e10);
                            }
                        } catch (RemoteException e11) {
                            throw new RuntimeException(e11);
                        }
                    } catch (RemoteException e12) {
                        throw new RuntimeException(e12);
                    }
                }
                return;
            case 21:
                DialogInterface$OnCancelListenerC0853p dialogInterface$OnCancelListenerC0853p = (DialogInterface$OnCancelListenerC0853p) this.f2804b;
                dialogInterface$OnCancelListenerC0853p.f6110T.onDismiss(dialogInterface$OnCancelListenerC0853p.f6118b0);
                return;
            case 22:
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = (AbstractComponentCallbacksC0856t) this.f2804b;
                if (abstractComponentCallbacksC0856t.f6142H != null) {
                    abstractComponentCallbacksC0856t.l().getClass();
                    return;
                }
                return;
            default:
                ((y.J) this.f2804b).A(true);
                return;
        }
    }
}
