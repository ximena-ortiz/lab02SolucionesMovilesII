package F2;

import E2.g;
import E2.i;
import com.google.protobuf.C0480l;
import com.google.protobuf.C0484n;
import com.google.protobuf.Q;
import java.io.IOException;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public int f596a;

    /* renamed from: b  reason: collision with root package name */
    public int f597b = 100;

    /* renamed from: c  reason: collision with root package name */
    public Object f598c;

    public static int c(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    public static long d(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    public static C0484n h(byte[] bArr, int i3, int i4, boolean z3) {
        C0484n c0484n = new C0484n(bArr, i3, i4, z3);
        try {
            c0484n.k(i4);
            return c0484n;
        } catch (Q e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public abstract int A();

    public abstract int B();

    public abstract long C();

    public abstract boolean D(int i3);

    public void E() {
        int A3;
        do {
            A3 = A();
            if (A3 == 0) {
                return;
            }
            int i3 = this.f596a;
            if (i3 < this.f597b) {
                this.f596a = i3 + 1;
                this.f596a--;
            } else {
                throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
        } while (D(A3));
    }

    public abstract void b(int i3);

    public void e(i iVar) {
        synchronized (this) {
            try {
                int i3 = this.f596a - 1;
                this.f596a = i3;
                if (i3 == 0) {
                    this.f597b = 0;
                }
                kotlin.jvm.internal.i.c(iVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                g gVar = (g) this;
                i.f549a.set(iVar, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract int f();

    public abstract boolean g();

    public abstract void i(int i3);

    public abstract int k(int i3);

    public abstract boolean l();

    public abstract C0480l m();

    public abstract double n();

    public abstract int o();

    public abstract int p();

    public abstract long q();

    public abstract float r();

    public abstract int s();

    public abstract long t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract String y();

    public abstract String z();
}
