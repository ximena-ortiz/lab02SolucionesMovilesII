package I2;

import B2.E;
import C1.AbstractC0046i;
import C1.D;
import G2.s;
import W0.z;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import y.V;
/* loaded from: classes.dex */
public final class b implements Executor, Closeable {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f716j = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");

    /* renamed from: k  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f717k = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");

    /* renamed from: l  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f718l = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");

    /* renamed from: m  reason: collision with root package name */
    public static final E0.d f719m = new E0.d("NOT_IN_STACK", 1);
    private volatile int _isTerminated;

    /* renamed from: a  reason: collision with root package name */
    public final int f720a;

    /* renamed from: b  reason: collision with root package name */
    public final int f721b;

    /* renamed from: c  reason: collision with root package name */
    public final long f722c;
    private volatile long controlState;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final e f723e;

    /* renamed from: f  reason: collision with root package name */
    public final e f724f;

    /* renamed from: i  reason: collision with root package name */
    public final s f725i;
    private volatile long parkedWorkersStack;

    /* JADX WARN: Type inference failed for: r4v10, types: [I2.e, G2.l] */
    /* JADX WARN: Type inference failed for: r4v9, types: [I2.e, G2.l] */
    public b(int i3, int i4, long j3, String str) {
        this.f720a = i3;
        this.f721b = i4;
        this.f722c = j3;
        this.d = str;
        if (i3 >= 1) {
            if (i4 >= i3) {
                if (i4 <= 2097150) {
                    if (j3 > 0) {
                        this.f723e = new G2.l();
                        this.f724f = new G2.l();
                        this.f725i = new s((i3 + 1) * 2);
                        this.controlState = i3 << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j3 + " must be positive").toString());
                }
                throw new IllegalArgumentException(z.e("Max pool size ", i4, " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(AbstractC0046i.d("Max pool size ", i4, i3, " should be greater than or equals to core pool size ").toString());
        }
        throw new IllegalArgumentException(z.e("Core pool size ", i3, " should be at least 1").toString());
    }

    public final int a() {
        boolean z3;
        synchronized (this.f725i) {
            try {
                if (f718l.get(this) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f717k;
                long j3 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j3 & 2097151);
                int i4 = i3 - ((int) ((j3 & 4398044413952L) >> 21));
                if (i4 < 0) {
                    i4 = 0;
                }
                if (i4 >= this.f720a) {
                    return 0;
                }
                if (i3 >= this.f721b) {
                    return 0;
                }
                int i5 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i5 > 0 && this.f725i.b(i5) == null) {
                    a aVar = new a(this, i5);
                    this.f725i.c(i5, aVar);
                    if (i5 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        int i6 = i4 + 1;
                        aVar.start();
                        return i6;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
        if (r1 == null) goto L46;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = I2.b.f718l
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lc
            goto Laf
        Lc:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof I2.a
            r3 = 0
            if (r1 == 0) goto L18
            I2.a r0 = (I2.a) r0
            goto L19
        L18:
            r0 = r3
        L19:
            if (r0 == 0) goto L24
            I2.b r1 = r0.f715j
            boolean r1 = kotlin.jvm.internal.i.a(r1, r8)
            if (r1 == 0) goto L24
            goto L25
        L24:
            r0 = r3
        L25:
            G2.s r1 = r8.f725i
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = I2.b.f717k     // Catch: java.lang.Throwable -> Lc1
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc1
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L77
            r1 = r2
        L37:
            G2.s r5 = r8.f725i
            java.lang.Object r5 = r5.b(r1)
            kotlin.jvm.internal.i.b(r5)
            I2.a r5 = (I2.a) r5
            if (r5 == r0) goto L72
        L44:
            boolean r6 = r5.isAlive()
            if (r6 == 0) goto L53
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L44
        L53:
            I2.l r5 = r5.f709a
            I2.e r6 = r8.f724f
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = I2.l.f740b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            I2.h r7 = (I2.h) r7
            if (r7 == 0) goto L67
            r6.a(r7)
        L67:
            I2.h r7 = r5.b()
            if (r7 != 0) goto L6e
            goto L72
        L6e:
            r6.a(r7)
            goto L67
        L72:
            if (r1 == r4) goto L77
            int r1 = r1 + 1
            goto L37
        L77:
            I2.e r1 = r8.f724f
            r1.b()
            I2.e r1 = r8.f723e
            r1.b()
        L81:
            if (r0 == 0) goto L89
            I2.h r1 = r0.a(r2)
            if (r1 != 0) goto Lb0
        L89:
            I2.e r1 = r8.f723e
            java.lang.Object r1 = r1.d()
            I2.h r1 = (I2.h) r1
            if (r1 != 0) goto Lb0
            I2.e r1 = r8.f724f
            java.lang.Object r1 = r1.d()
            I2.h r1 = (I2.h) r1
            if (r1 != 0) goto Lb0
            if (r0 == 0) goto La3
            r1 = 5
            r0.h(r1)
        La3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = I2.b.f716j
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = I2.b.f717k
            r0.set(r8, r1)
        Laf:
            return
        Lb0:
            r1.run()     // Catch: java.lang.Throwable -> Lb4
            goto L81
        Lb4:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L81
        Lc1:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.b.close():void");
    }

    public final void d(Runnable runnable, D d, boolean z3) {
        h iVar;
        boolean z4;
        long j3;
        a aVar;
        boolean a3;
        int i3;
        j.f736f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof h) {
            iVar = (h) runnable;
            iVar.f729a = nanoTime;
            iVar.f730b = d;
        } else {
            iVar = new i(runnable, nanoTime, d);
        }
        boolean z5 = false;
        if (iVar.f730b.f244a == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f717k;
        if (z4) {
            j3 = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j3 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof a) {
            aVar = (a) currentThread;
        } else {
            aVar = null;
        }
        if (aVar == null || !kotlin.jvm.internal.i.a(aVar.f715j, this)) {
            aVar = null;
        }
        if (aVar != null && (i3 = aVar.f711c) != 5 && (iVar.f730b.f244a != 0 || i3 != 2)) {
            aVar.f714i = true;
            l lVar = aVar.f709a;
            if (z3) {
                iVar = lVar.a(iVar);
            } else {
                lVar.getClass();
                h hVar = (h) l.f740b.getAndSet(lVar, iVar);
                if (hVar == null) {
                    iVar = null;
                } else {
                    iVar = lVar.a(hVar);
                }
            }
        }
        if (iVar != null) {
            if (iVar.f730b.f244a == 1) {
                a3 = this.f724f.a(iVar);
            } else {
                a3 = this.f723e.a(iVar);
            }
            if (!a3) {
                throw new RejectedExecutionException(z.h(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z3 && aVar != null) {
            z5 = true;
        }
        if (z4) {
            if (!z5 && !g() && !f(j3)) {
                g();
            }
        } else if (!z5 && !g() && !f(atomicLongFieldUpdater.get(this))) {
            g();
        }
    }

    public final void e(a aVar, int i3, int i4) {
        while (true) {
            long j3 = f716j.get(this);
            int i5 = (int) (2097151 & j3);
            long j4 = (2097152 + j3) & (-2097152);
            if (i5 == i3) {
                if (i4 == 0) {
                    Object c3 = aVar.c();
                    while (true) {
                        if (c3 == f719m) {
                            i5 = -1;
                            break;
                        } else if (c3 == null) {
                            i5 = 0;
                            break;
                        } else {
                            a aVar2 = (a) c3;
                            int b3 = aVar2.b();
                            if (b3 != 0) {
                                i5 = b3;
                                break;
                            }
                            c3 = aVar2.c();
                        }
                    }
                } else {
                    i5 = i4;
                }
            }
            if (i5 >= 0) {
                if (f716j.compareAndSet(this, j3, i5 | j4)) {
                    return;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(runnable, j.f737g, false);
    }

    public final boolean f(long j3) {
        int i3 = ((int) (2097151 & j3)) - ((int) ((j3 & 4398044413952L) >> 21));
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = this.f720a;
        if (i3 < i4) {
            int a3 = a();
            if (a3 == 1 && i4 > 1) {
                a();
            }
            if (a3 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        E0.d dVar;
        int i3;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f716j;
            long j3 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f725i.b((int) (2097151 & j3));
            if (aVar == null) {
                aVar = null;
            } else {
                long j4 = (2097152 + j3) & (-2097152);
                Object c3 = aVar.c();
                while (true) {
                    dVar = f719m;
                    if (c3 == dVar) {
                        i3 = -1;
                        break;
                    } else if (c3 == null) {
                        i3 = 0;
                        break;
                    } else {
                        a aVar2 = (a) c3;
                        i3 = aVar2.b();
                        if (i3 != 0) {
                            break;
                        }
                        c3 = aVar2.c();
                    }
                }
                if (i3 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j3, j4 | i3)) {
                    aVar.g(dVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f708k.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    public final String toString() {
        int i3;
        ArrayList arrayList = new ArrayList();
        s sVar = this.f725i;
        int a3 = sVar.a();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 1; i9 < a3; i9++) {
            a aVar = (a) sVar.b(i9);
            if (aVar != null) {
                l lVar = aVar.f709a;
                lVar.getClass();
                if (l.f740b.get(lVar) != null) {
                    i3 = (l.f741c.get(lVar) - l.d.get(lVar)) + 1;
                } else {
                    i3 = l.f741c.get(lVar) - l.d.get(lVar);
                }
                int g3 = V.g(aVar.f711c);
                if (g3 != 0) {
                    if (g3 != 1) {
                        if (g3 != 2) {
                            if (g3 != 3) {
                                if (g3 == 4) {
                                    i8++;
                                }
                            } else {
                                i7++;
                                if (i3 > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i3);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i6++;
                        }
                    } else {
                        i5++;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i3);
                        sb2.append('b');
                        arrayList.add(sb2.toString());
                    }
                } else {
                    i4++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i3);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                }
            }
        }
        long j3 = f717k.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(E.i(this));
        sb4.append("[Pool Size {core = ");
        int i10 = this.f720a;
        sb4.append(i10);
        sb4.append(", max = ");
        sb4.append(this.f721b);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i4);
        sb4.append(", blocking = ");
        sb4.append(i5);
        sb4.append(", parked = ");
        sb4.append(i6);
        sb4.append(", dormant = ");
        sb4.append(i7);
        sb4.append(", terminated = ");
        sb4.append(i8);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f723e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f724f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j3));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j3) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i10 - ((int) ((j3 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
