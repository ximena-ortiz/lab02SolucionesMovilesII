package K2;

import D2.o;
import G2.u;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import u2.l;
/* loaded from: classes.dex */
public class h {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f813b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head");

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f814c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx");
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail");

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f815e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx");

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f816f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits");
    private volatile int _availablePermits;

    /* renamed from: a  reason: collision with root package name */
    public final o f817a;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public h(int i3) {
        if (i3 >= 0 && i3 <= 1) {
            j jVar = new j(0L, null, 2);
            this.head = jVar;
            this.tail = jVar;
            this._availablePermits = 1 - i3;
            this.f817a = new o(this, 1);
            return;
        }
        throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
    }

    public final void a(c cVar) {
        Object b3;
        f fVar;
        long j3;
        while (true) {
            int andDecrement = f816f.getAndDecrement(this);
            if (andDecrement <= 1) {
                Object obj = j2.i.f5311a;
                l lVar = this.f817a;
                if (andDecrement > 0) {
                    cVar.a(obj, lVar);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f815e.getAndIncrement(this);
                f fVar2 = f.f811a;
                long j4 = andIncrement / i.f822f;
                while (true) {
                    b3 = G2.a.b(jVar, j4, fVar2);
                    if (!G2.a.e(b3)) {
                        u c3 = G2.a.c(b3);
                        while (true) {
                            u uVar = (u) atomicReferenceFieldUpdater.get(this);
                            fVar = fVar2;
                            j3 = j4;
                            if (uVar.f672c >= c3.f672c) {
                                break;
                            } else if (!c3.i()) {
                                break;
                            } else {
                                while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, c3)) {
                                    if (atomicReferenceFieldUpdater.get(this) != uVar) {
                                        if (c3.e()) {
                                            c3.d();
                                        }
                                        fVar2 = fVar;
                                        j4 = j3;
                                    }
                                }
                                if (uVar.e()) {
                                    uVar.d();
                                }
                            }
                        }
                    } else {
                        break;
                    }
                    fVar2 = fVar;
                    j4 = j3;
                }
                j jVar2 = (j) G2.a.c(b3);
                int i3 = (int) (andIncrement % i.f822f);
                AtomicReferenceArray atomicReferenceArray = jVar2.f823e;
                while (!atomicReferenceArray.compareAndSet(i3, null, cVar)) {
                    if (atomicReferenceArray.get(i3) != null) {
                        E0.d dVar = i.f819b;
                        E0.d dVar2 = i.f820c;
                        while (!atomicReferenceArray.compareAndSet(i3, dVar, dVar2)) {
                            if (atomicReferenceArray.get(i3) != dVar) {
                                break;
                            }
                        }
                        cVar.a(obj, lVar);
                        return;
                    }
                }
                cVar.c(jVar2, i3);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c3, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.h.b():void");
    }
}
