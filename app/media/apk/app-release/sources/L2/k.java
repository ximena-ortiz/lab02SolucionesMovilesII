package L2;

import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public static final j f927a = new j(new byte[0], 0, 0, false);

    /* renamed from: b  reason: collision with root package name */
    public static final int f928b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReference[] f929c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f928b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i3 = 0; i3 < highestOneBit; i3++) {
            atomicReferenceArr[i3] = new AtomicReference();
        }
        f929c = atomicReferenceArr;
    }

    public static final void a(j segment) {
        int i3;
        kotlin.jvm.internal.i.e(segment, "segment");
        if (segment.f925f == null && segment.f926g == null) {
            if (segment.d) {
                return;
            }
            AtomicReference atomicReference = f929c[(int) (Thread.currentThread().getId() & (f928b - 1))];
            j jVar = f927a;
            j jVar2 = (j) atomicReference.getAndSet(jVar);
            if (jVar2 == jVar) {
                return;
            }
            if (jVar2 != null) {
                i3 = jVar2.f923c;
            } else {
                i3 = 0;
            }
            if (i3 >= 65536) {
                atomicReference.set(jVar2);
                return;
            }
            segment.f925f = jVar2;
            segment.f922b = 0;
            segment.f923c = i3 + 8192;
            atomicReference.set(segment);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final j b() {
        AtomicReference atomicReference = f929c[(int) (Thread.currentThread().getId() & (f928b - 1))];
        j jVar = f927a;
        j jVar2 = (j) atomicReference.getAndSet(jVar);
        if (jVar2 == jVar) {
            return new j();
        }
        if (jVar2 == null) {
            atomicReference.set(null);
            return new j();
        }
        atomicReference.set(jVar2.f925f);
        jVar2.f925f = null;
        jVar2.f923c = 0;
        return jVar2;
    }
}
