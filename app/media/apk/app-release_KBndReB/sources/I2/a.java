package I2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.n;
/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: k  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f708k = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* renamed from: a  reason: collision with root package name */
    public final l f709a;

    /* renamed from: b  reason: collision with root package name */
    public final n f710b;

    /* renamed from: c  reason: collision with root package name */
    public int f711c;
    public long d;

    /* renamed from: e  reason: collision with root package name */
    public long f712e;

    /* renamed from: f  reason: collision with root package name */
    public int f713f;

    /* renamed from: i  reason: collision with root package name */
    public boolean f714i;
    private volatile int indexInArray;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ b f715j;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.internal.n, java.lang.Object] */
    public a(b bVar, int i3) {
        this.f715j = bVar;
        setDaemon(true);
        this.f709a = new l();
        this.f710b = new Object();
        this.f711c = 4;
        this.nextParkedWorker = b.f719m;
        v2.d.f5912a.getClass();
        this.f713f = v2.d.f5913b.a().nextInt();
        f(i3);
    }

    public final h a(boolean z3) {
        h e3;
        h e4;
        b bVar;
        long j3;
        int i3 = this.f711c;
        boolean z4 = true;
        h hVar = null;
        l lVar = this.f709a;
        b bVar2 = this.f715j;
        if (i3 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f717k;
            do {
                bVar = this.f715j;
                j3 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j3) >> 42)) == 0) {
                    lVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f740b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 != null && hVar2.f730b.f244a == 1) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, null)) {
                                if (atomicReferenceFieldUpdater.get(lVar) != hVar2) {
                                    break;
                                }
                            }
                            hVar = hVar2;
                            break loop1;
                        }
                    }
                    int i4 = l.d.get(lVar);
                    int i5 = l.f741c.get(lVar);
                    while (true) {
                        if (i4 != i5 && l.f742e.get(lVar) != 0) {
                            i5--;
                            h c3 = lVar.c(i5, true);
                            if (c3 != null) {
                                hVar = c3;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (hVar == null) {
                        h hVar3 = (h) bVar2.f724f.d();
                        if (hVar3 == null) {
                            return i(1);
                        }
                        return hVar3;
                    }
                    return hVar;
                }
            } while (!b.f717k.compareAndSet(bVar, j3, j3 - 4398046511104L));
            this.f711c = 1;
        }
        if (z3) {
            if (d(bVar2.f720a * 2) != 0) {
                z4 = false;
            }
            if (!z4 || (e4 = e()) == null) {
                lVar.getClass();
                h hVar4 = (h) l.f740b.getAndSet(lVar, null);
                if (hVar4 == null) {
                    hVar4 = lVar.b();
                }
                if (hVar4 == null) {
                    if (!z4 && (e3 = e()) != null) {
                        return e3;
                    }
                } else {
                    return hVar4;
                }
            } else {
                return e4;
            }
        } else {
            h e5 = e();
            if (e5 != null) {
                return e5;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i3) {
        int i4 = this.f713f;
        int i5 = i4 ^ (i4 << 13);
        int i6 = i5 ^ (i5 >> 17);
        int i7 = i6 ^ (i6 << 5);
        this.f713f = i7;
        int i8 = i3 - 1;
        if ((i8 & i3) == 0) {
            return i7 & i8;
        }
        return (i7 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) % i3;
    }

    public final h e() {
        int d = d(2);
        b bVar = this.f715j;
        if (d == 0) {
            h hVar = (h) bVar.f723e.d();
            if (hVar != null) {
                return hVar;
            }
            return (h) bVar.f724f.d();
        }
        h hVar2 = (h) bVar.f724f.d();
        if (hVar2 != null) {
            return hVar2;
        }
        return (h) bVar.f723e.d();
    }

    public final void f(int i3) {
        String valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f715j.d);
        sb.append("-worker-");
        if (i3 == 0) {
            valueOf = "TERMINATED";
        } else {
            valueOf = String.valueOf(i3);
        }
        sb.append(valueOf);
        setName(sb.toString());
        this.indexInArray = i3;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i3) {
        int i4 = this.f711c;
        boolean z3 = true;
        if (i4 != 1) {
            z3 = false;
        }
        if (z3) {
            b.f717k.addAndGet(this.f715j, 4398046511104L);
        }
        if (i4 != i3) {
            this.f711c = i3;
        }
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
        r19 = r6;
        r6 = -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final I2.h i(int r24) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.a.i(int):I2.h");
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0004, code lost:
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I2.a.run():void");
    }
}
