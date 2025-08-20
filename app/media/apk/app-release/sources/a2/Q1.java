package a2;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public final class Q1 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2875a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2876b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2877c;
    public final AtomicInteger d;

    public Q1(float f3, float f4) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.d = atomicInteger;
        this.f2877c = (int) (f4 * 1000.0f);
        int i3 = (int) (f3 * 1000.0f);
        this.f2875a = i3;
        this.f2876b = i3 / 2;
        atomicInteger.set(i3);
    }

    public final boolean a() {
        AtomicInteger atomicInteger;
        int i3;
        int i4;
        do {
            atomicInteger = this.d;
            i3 = atomicInteger.get();
            if (i3 == 0) {
                return false;
            }
            i4 = i3 - 1000;
        } while (!atomicInteger.compareAndSet(i3, Math.max(i4, 0)));
        if (i4 <= this.f2876b) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q1)) {
            return false;
        }
        Q1 q12 = (Q1) obj;
        if (this.f2875a == q12.f2875a && this.f2877c == q12.f2877c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2875a), Integer.valueOf(this.f2877c)});
    }
}
