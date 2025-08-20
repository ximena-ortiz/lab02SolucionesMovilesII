package a2;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;
/* renamed from: a2.B  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0240B extends AbstractC0257d {

    /* renamed from: e  reason: collision with root package name */
    public static final h2 f2717e = new h2(2);

    /* renamed from: f  reason: collision with root package name */
    public static final h2 f2718f = new h2(3);

    /* renamed from: i  reason: collision with root package name */
    public static final h2 f2719i = new h2(4);

    /* renamed from: j  reason: collision with root package name */
    public static final h2 f2720j = new h2(5);

    /* renamed from: k  reason: collision with root package name */
    public static final h2 f2721k = new h2(6);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayDeque f2722a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayDeque f2723b;

    /* renamed from: c  reason: collision with root package name */
    public int f2724c;
    public boolean d;

    public C0240B() {
        new ArrayDeque(2);
        this.f2722a = new ArrayDeque();
    }

    @Override // a2.AbstractC0257d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        while (true) {
            ArrayDeque arrayDeque = this.f2722a;
            if (arrayDeque.isEmpty()) {
                break;
            }
            ((AbstractC0257d) arrayDeque.remove()).close();
        }
        if (this.f2723b != null) {
            while (!this.f2723b.isEmpty()) {
                ((AbstractC0257d) this.f2723b.remove()).close();
            }
        }
    }

    @Override // a2.AbstractC0257d
    public final void d() {
        ArrayDeque arrayDeque = this.f2723b;
        ArrayDeque arrayDeque2 = this.f2722a;
        if (arrayDeque == null) {
            this.f2723b = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f2723b.isEmpty()) {
            ((AbstractC0257d) this.f2723b.remove()).close();
        }
        this.d = true;
        AbstractC0257d abstractC0257d = (AbstractC0257d) arrayDeque2.peek();
        if (abstractC0257d != null) {
            abstractC0257d.d();
        }
    }

    @Override // a2.AbstractC0257d
    public final boolean e() {
        Iterator it = this.f2722a.iterator();
        while (it.hasNext()) {
            if (!((AbstractC0257d) it.next()).e()) {
                return false;
            }
        }
        return true;
    }

    @Override // a2.AbstractC0257d
    public final AbstractC0257d f(int i3) {
        AbstractC0257d abstractC0257d;
        int i4;
        AbstractC0257d abstractC0257d2;
        if (i3 <= 0) {
            return AbstractC0324z1.f3342a;
        }
        a(i3);
        this.f2724c -= i3;
        C0240B c0240b = null;
        C0240B c0240b2 = null;
        while (true) {
            ArrayDeque arrayDeque = this.f2722a;
            AbstractC0257d abstractC0257d3 = (AbstractC0257d) arrayDeque.peek();
            int k3 = abstractC0257d3.k();
            if (k3 > i3) {
                abstractC0257d2 = abstractC0257d3.f(i3);
                i4 = 0;
            } else {
                if (this.d) {
                    abstractC0257d = abstractC0257d3.f(k3);
                    o();
                } else {
                    abstractC0257d = (AbstractC0257d) arrayDeque.poll();
                }
                AbstractC0257d abstractC0257d4 = abstractC0257d;
                i4 = i3 - k3;
                abstractC0257d2 = abstractC0257d4;
            }
            if (c0240b == null) {
                c0240b = abstractC0257d2;
            } else {
                if (c0240b2 == null) {
                    int i5 = 2;
                    if (i4 != 0) {
                        i5 = Math.min(arrayDeque.size() + 2, 16);
                    }
                    c0240b2 = new C0240B(i5);
                    c0240b2.n(c0240b);
                    c0240b = c0240b2;
                }
                c0240b2.n(abstractC0257d2);
            }
            if (i4 <= 0) {
                return c0240b;
            }
            i3 = i4;
        }
    }

    @Override // a2.AbstractC0257d
    public final void g(OutputStream outputStream, int i3) {
        p(f2721k, i3, outputStream, 0);
    }

    @Override // a2.AbstractC0257d
    public final void h(ByteBuffer byteBuffer) {
        q(f2720j, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // a2.AbstractC0257d
    public final void i(byte[] bArr, int i3, int i4) {
        q(f2719i, i4, bArr, i3);
    }

    @Override // a2.AbstractC0257d
    public final int j() {
        return q(f2717e, 1, null, 0);
    }

    @Override // a2.AbstractC0257d
    public final int k() {
        return this.f2724c;
    }

    @Override // a2.AbstractC0257d
    public final void l() {
        if (this.d) {
            ArrayDeque arrayDeque = this.f2722a;
            AbstractC0257d abstractC0257d = (AbstractC0257d) arrayDeque.peek();
            if (abstractC0257d != null) {
                int k3 = abstractC0257d.k();
                abstractC0257d.l();
                this.f2724c = (abstractC0257d.k() - k3) + this.f2724c;
            }
            while (true) {
                AbstractC0257d abstractC0257d2 = (AbstractC0257d) this.f2723b.pollLast();
                if (abstractC0257d2 != null) {
                    abstractC0257d2.l();
                    arrayDeque.addFirst(abstractC0257d2);
                    this.f2724c = abstractC0257d2.k() + this.f2724c;
                } else {
                    return;
                }
            }
        } else {
            throw new InvalidMarkException();
        }
    }

    @Override // a2.AbstractC0257d
    public final void m(int i3) {
        q(f2718f, i3, null, 0);
    }

    public final void n(AbstractC0257d abstractC0257d) {
        boolean z3;
        boolean z4 = this.d;
        ArrayDeque arrayDeque = this.f2722a;
        if (z4 && arrayDeque.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!(abstractC0257d instanceof C0240B)) {
            arrayDeque.add(abstractC0257d);
            this.f2724c = abstractC0257d.k() + this.f2724c;
        } else {
            C0240B c0240b = (C0240B) abstractC0257d;
            while (!c0240b.f2722a.isEmpty()) {
                arrayDeque.add((AbstractC0257d) c0240b.f2722a.remove());
            }
            this.f2724c += c0240b.f2724c;
            c0240b.f2724c = 0;
            c0240b.close();
        }
        if (z3) {
            ((AbstractC0257d) arrayDeque.peek()).d();
        }
    }

    public final void o() {
        boolean z3 = this.d;
        ArrayDeque arrayDeque = this.f2722a;
        if (z3) {
            this.f2723b.add((AbstractC0257d) arrayDeque.remove());
            AbstractC0257d abstractC0257d = (AbstractC0257d) arrayDeque.peek();
            if (abstractC0257d != null) {
                abstractC0257d.d();
                return;
            }
            return;
        }
        ((AbstractC0257d) arrayDeque.remove()).close();
    }

    public final int p(InterfaceC0239A interfaceC0239A, int i3, Object obj, int i4) {
        a(i3);
        ArrayDeque arrayDeque = this.f2722a;
        if (!arrayDeque.isEmpty() && ((AbstractC0257d) arrayDeque.peek()).k() == 0) {
            o();
        }
        while (i3 > 0 && !arrayDeque.isEmpty()) {
            AbstractC0257d abstractC0257d = (AbstractC0257d) arrayDeque.peek();
            int min = Math.min(i3, abstractC0257d.k());
            i4 = interfaceC0239A.b(abstractC0257d, min, obj, i4);
            i3 -= min;
            this.f2724c -= min;
            if (((AbstractC0257d) arrayDeque.peek()).k() == 0) {
                o();
            }
        }
        if (i3 <= 0) {
            return i4;
        }
        throw new AssertionError("Failed executing read operation");
    }

    public final int q(h2 h2Var, int i3, Object obj, int i4) {
        try {
            return p(h2Var, i3, obj, i4);
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public C0240B(int i3) {
        new ArrayDeque(2);
        this.f2722a = new ArrayDeque(i3);
    }
}
