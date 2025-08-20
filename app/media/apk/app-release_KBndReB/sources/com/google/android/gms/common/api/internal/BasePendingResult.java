package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.s;
import com.google.android.gms.common.internal.InterfaceC0454p;
import com.google.android.gms.internal.base.zau;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.s> extends com.google.android.gms.common.api.q {
    static final ThreadLocal zaa = new e0(0);
    public static final /* synthetic */ int zad = 0;
    private f0 mResultGuardian;
    protected final HandlerC0420g zab;
    protected final WeakReference zac;
    private com.google.android.gms.common.api.t zah;
    private com.google.android.gms.common.api.s zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;
    private InterfaceC0454p zao;
    private volatile W zap;
    private final Object zae = new Object();
    private final CountDownLatch zaf = new CountDownLatch(1);
    private final ArrayList zag = new ArrayList();
    private final AtomicReference zai = new AtomicReference();
    private boolean zaq = false;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.base.zau, com.google.android.gms.common.api.internal.g] */
    public BasePendingResult(com.google.android.gms.common.api.o oVar) {
        Looper mainLooper;
        if (oVar != null) {
            mainLooper = ((I) oVar).f3967b.getLooper();
        } else {
            mainLooper = Looper.getMainLooper();
        }
        this.zab = new zau(mainLooper);
        this.zac = new WeakReference(oVar);
    }

    public static void zal(com.google.android.gms.common.api.s sVar) {
    }

    public final com.google.android.gms.common.api.s a() {
        com.google.android.gms.common.api.s sVar;
        synchronized (this.zae) {
            com.google.android.gms.common.internal.F.j("Result has already been consumed.", !this.zal);
            com.google.android.gms.common.internal.F.j("Result is not ready.", isReady());
            sVar = this.zaj;
            this.zaj = null;
            this.zah = null;
            this.zal = true;
        }
        if (this.zai.getAndSet(null) == null) {
            com.google.android.gms.common.internal.F.h(sVar);
            return sVar;
        }
        throw new ClassCastException();
    }

    public final void addStatusListener(com.google.android.gms.common.api.p pVar) {
        boolean z3;
        if (pVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        com.google.android.gms.common.internal.F.a("Callback cannot be null.", z3);
        synchronized (this.zae) {
            try {
                if (isReady()) {
                    pVar.a(this.zak);
                } else {
                    this.zag.add(pVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final R await() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            com.google.android.gms.common.internal.F.j("Result has already been consumed", !this.zal);
            com.google.android.gms.common.internal.F.j("Cannot await if then() has been called.", this.zap == null);
            try {
                this.zaf.await();
            } catch (InterruptedException unused) {
                forceFailureUnlessReady(Status.f3928f);
            }
            com.google.android.gms.common.internal.F.j("Result is not ready.", isReady());
            return (R) a();
        }
        throw new IllegalStateException("await must not be called on the UI thread");
    }

    public final void b(com.google.android.gms.common.api.s sVar) {
        this.zaj = sVar;
        this.zak = sVar.getStatus();
        this.zao = null;
        this.zaf.countDown();
        if (this.zam) {
            this.zah = null;
        } else {
            com.google.android.gms.common.api.t tVar = this.zah;
            if (tVar != null) {
                this.zab.removeMessages(2);
                this.zab.a(tVar, a());
            }
        }
        ArrayList arrayList = this.zag;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((com.google.android.gms.common.api.p) arrayList.get(i3)).a(this.zak);
        }
        this.zag.clear();
    }

    public void cancel() {
        synchronized (this.zae) {
            try {
                if (!this.zam && !this.zal) {
                    InterfaceC0454p interfaceC0454p = this.zao;
                    if (interfaceC0454p != null) {
                        try {
                            com.google.android.gms.common.internal.T t2 = (com.google.android.gms.common.internal.T) interfaceC0454p;
                            t2.zzD(2, t2.zza());
                        } catch (RemoteException unused) {
                        }
                    }
                    zal(this.zaj);
                    this.zam = true;
                    b(createFailedResult(Status.f3931k));
                }
            } finally {
            }
        }
    }

    public abstract R createFailedResult(Status status);

    @Deprecated
    public final void forceFailureUnlessReady(Status status) {
        synchronized (this.zae) {
            try {
                if (!isReady()) {
                    setResult((BasePendingResult<R>) createFailedResult(status));
                    this.zan = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isCanceled() {
        boolean z3;
        synchronized (this.zae) {
            z3 = this.zam;
        }
        return z3;
    }

    public final boolean isReady() {
        if (this.zaf.getCount() == 0) {
            return true;
        }
        return false;
    }

    public final void setCancelToken(InterfaceC0454p interfaceC0454p) {
        synchronized (this.zae) {
            this.zao = interfaceC0454p;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ void setResult(Object obj) {
        setResult((BasePendingResult<R>) ((com.google.android.gms.common.api.s) obj));
    }

    public final void setResultCallback(com.google.android.gms.common.api.t tVar) {
        synchronized (this.zae) {
            try {
                if (tVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z3 = true;
                com.google.android.gms.common.internal.F.j("Result has already been consumed.", !this.zal);
                if (this.zap != null) {
                    z3 = false;
                }
                com.google.android.gms.common.internal.F.j("Cannot set callbacks if then() has been called.", z3);
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(tVar, a());
                } else {
                    this.zah = tVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <S extends com.google.android.gms.common.api.s> com.google.android.gms.common.api.v then(com.google.android.gms.common.api.u uVar) {
        boolean z3;
        W a3;
        com.google.android.gms.common.internal.F.j("Result has already been consumed.", !this.zal);
        synchronized (this.zae) {
            try {
                boolean z4 = false;
                if (this.zap == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                com.google.android.gms.common.internal.F.j("Cannot call then() twice.", z3);
                if (this.zah == null) {
                    z4 = true;
                }
                com.google.android.gms.common.internal.F.j("Cannot call then() if callbacks are set.", z4);
                com.google.android.gms.common.internal.F.j("Cannot call then() if result was canceled.", !this.zam);
                this.zaq = true;
                this.zap = new W(this.zac);
                a3 = this.zap.a();
                if (isReady()) {
                    this.zab.a(this.zap, a());
                } else {
                    this.zah = this.zap;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a3;
    }

    public final void zak() {
        boolean z3 = true;
        if (!this.zaq && !((Boolean) zaa.get()).booleanValue()) {
            z3 = false;
        }
        this.zaq = z3;
    }

    public final boolean zam() {
        boolean isCanceled;
        synchronized (this.zae) {
            try {
                if (((com.google.android.gms.common.api.o) this.zac.get()) != null) {
                    if (!this.zaq) {
                    }
                    isCanceled = isCanceled();
                }
                cancel();
                isCanceled = isCanceled();
            } catch (Throwable th) {
                throw th;
            }
        }
        return isCanceled;
    }

    public final void zan(X x3) {
        this.zai.set(x3);
    }

    public final void setResult(R r3) {
        synchronized (this.zae) {
            try {
                if (!this.zan && !this.zam) {
                    isReady();
                    com.google.android.gms.common.internal.F.j("Results have already been set", !isReady());
                    com.google.android.gms.common.internal.F.j("Result has already been consumed", !this.zal);
                    b(r3);
                    return;
                }
                zal(r3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setResultCallback(com.google.android.gms.common.api.t tVar, long j3, TimeUnit timeUnit) {
        synchronized (this.zae) {
            try {
                if (tVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z3 = true;
                com.google.android.gms.common.internal.F.j("Result has already been consumed.", !this.zal);
                if (this.zap != null) {
                    z3 = false;
                }
                com.google.android.gms.common.internal.F.j("Cannot set callbacks if then() has been called.", z3);
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(tVar, a());
                } else {
                    this.zah = tVar;
                    HandlerC0420g handlerC0420g = this.zab;
                    handlerC0420g.sendMessageDelayed(handlerC0420g.obtainMessage(2, this), timeUnit.toMillis(j3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final R await(long j3, TimeUnit timeUnit) {
        if (j3 > 0 && Looper.getMainLooper() == Looper.myLooper()) {
            throw new IllegalStateException("await must not be called on the UI thread when time is greater than zero.");
        }
        com.google.android.gms.common.internal.F.j("Result has already been consumed.", !this.zal);
        com.google.android.gms.common.internal.F.j("Cannot await if then() has been called.", this.zap == null);
        try {
            if (!this.zaf.await(j3, timeUnit)) {
                forceFailureUnlessReady(Status.f3930j);
            }
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.f3928f);
        }
        com.google.android.gms.common.internal.F.j("Result is not ready.", isReady());
        return (R) a();
    }
}
