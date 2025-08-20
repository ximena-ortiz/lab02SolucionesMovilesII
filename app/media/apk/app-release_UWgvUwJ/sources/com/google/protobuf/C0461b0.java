package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;
/* renamed from: com.google.protobuf.b0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0461b0 {

    /* renamed from: b  reason: collision with root package name */
    public static final D f4485b = new D(1);

    /* renamed from: a  reason: collision with root package name */
    public final Object f4486a;

    public C0461b0(AbstractC0497u abstractC0497u) {
        O.a(abstractC0497u, "output");
        this.f4486a = abstractC0497u;
        abstractC0497u.f4576c = this;
    }

    public void a(AbstractC0482m abstractC0482m) {
        if (abstractC0482m.o()) {
            int binarySearch = Arrays.binarySearch(C0498u0.f4577k, abstractC0482m.size());
            if (binarySearch < 0) {
                binarySearch = (-(binarySearch + 1)) - 1;
            }
            int x3 = C0498u0.x(binarySearch + 1);
            ArrayDeque arrayDeque = (ArrayDeque) this.f4486a;
            if (!arrayDeque.isEmpty() && ((AbstractC0482m) arrayDeque.peek()).size() < x3) {
                int x4 = C0498u0.x(binarySearch);
                AbstractC0482m abstractC0482m2 = (AbstractC0482m) arrayDeque.pop();
                while (!arrayDeque.isEmpty() && ((AbstractC0482m) arrayDeque.peek()).size() < x4) {
                    abstractC0482m2 = new C0498u0((AbstractC0482m) arrayDeque.pop(), abstractC0482m2);
                }
                C0498u0 c0498u0 = new C0498u0(abstractC0482m2, abstractC0482m);
                while (!arrayDeque.isEmpty()) {
                    int binarySearch2 = Arrays.binarySearch(C0498u0.f4577k, c0498u0.d);
                    if (binarySearch2 < 0) {
                        binarySearch2 = (-(binarySearch2 + 1)) - 1;
                    }
                    if (((AbstractC0482m) arrayDeque.peek()).size() >= C0498u0.x(binarySearch2 + 1)) {
                        break;
                    }
                    c0498u0 = new C0498u0((AbstractC0482m) arrayDeque.pop(), c0498u0);
                }
                arrayDeque.push(c0498u0);
                return;
            }
            arrayDeque.push(abstractC0482m);
        } else if (abstractC0482m instanceof C0498u0) {
            C0498u0 c0498u02 = (C0498u0) abstractC0482m;
            a(c0498u02.f4578e);
            a(c0498u02.f4579f);
        } else {
            throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + abstractC0482m.getClass());
        }
    }

    public void b(int i3, boolean z3) {
        ((AbstractC0497u) this.f4486a).w0(i3, z3);
    }

    public void c(int i3, AbstractC0482m abstractC0482m) {
        ((AbstractC0497u) this.f4486a).y0(i3, abstractC0482m);
    }

    public void d(int i3, double d) {
        AbstractC0497u abstractC0497u = (AbstractC0497u) this.f4486a;
        abstractC0497u.getClass();
        abstractC0497u.C0(i3, Double.doubleToRawLongBits(d));
    }

    public void e(int i3, int i4) {
        ((AbstractC0497u) this.f4486a).E0(i3, i4);
    }

    public void f(int i3, int i4) {
        ((AbstractC0497u) this.f4486a).A0(i3, i4);
    }

    public void g(int i3, long j3) {
        ((AbstractC0497u) this.f4486a).C0(i3, j3);
    }

    public void h(float f3, int i3) {
        AbstractC0497u abstractC0497u = (AbstractC0497u) this.f4486a;
        abstractC0497u.getClass();
        abstractC0497u.A0(i3, Float.floatToRawIntBits(f3));
    }

    public void i(int i3, Object obj, InterfaceC0500v0 interfaceC0500v0) {
        AbstractC0497u abstractC0497u = (AbstractC0497u) this.f4486a;
        abstractC0497u.K0(i3, 3);
        interfaceC0500v0.d((AbstractC0458a) obj, abstractC0497u.f4576c);
        abstractC0497u.K0(i3, 4);
    }

    public void j(int i3, int i4) {
        ((AbstractC0497u) this.f4486a).E0(i3, i4);
    }

    public void k(int i3, long j3) {
        ((AbstractC0497u) this.f4486a).N0(i3, j3);
    }

    public void l(int i3, Object obj, InterfaceC0500v0 interfaceC0500v0) {
        ((AbstractC0497u) this.f4486a).G0(i3, (AbstractC0458a) obj, interfaceC0500v0);
    }

    public void m(int i3, int i4) {
        ((AbstractC0497u) this.f4486a).A0(i3, i4);
    }

    public void n(int i3, long j3) {
        ((AbstractC0497u) this.f4486a).C0(i3, j3);
    }

    public void o(int i3, int i4) {
        ((AbstractC0497u) this.f4486a).L0(i3, (i4 >> 31) ^ (i4 << 1));
    }

    public void p(int i3, long j3) {
        ((AbstractC0497u) this.f4486a).N0(i3, (j3 >> 63) ^ (j3 << 1));
    }

    public void q(int i3, int i4) {
        ((AbstractC0497u) this.f4486a).L0(i3, i4);
    }

    public void r(int i3, long j3) {
        ((AbstractC0497u) this.f4486a).N0(i3, j3);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.google.protobuf.a0, java.lang.Object] */
    public C0461b0(int i3) {
        InterfaceC0473h0 interfaceC0473h0;
        switch (i3) {
            case 2:
                this.f4486a = new ArrayDeque();
                return;
            default:
                try {
                    interfaceC0473h0 = (InterfaceC0473h0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    interfaceC0473h0 = f4485b;
                }
                InterfaceC0473h0[] interfaceC0473h0Arr = {D.f4416b, interfaceC0473h0};
                ?? obj = new Object();
                obj.f4483a = interfaceC0473h0Arr;
                Charset charset = O.f4433a;
                this.f4486a = obj;
                return;
        }
    }
}
