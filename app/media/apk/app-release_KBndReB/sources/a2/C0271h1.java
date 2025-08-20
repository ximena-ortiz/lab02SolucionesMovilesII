package a2;

import C1.AbstractC0046i;
import Y1.AbstractC0203h;
import Y1.C0204i;
import Y1.InterfaceC0205j;
import b2.C0364t;
import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.AbstractC0497u;
import com.google.protobuf.C0495t;
import com.google.protobuf.C0503x;
import e1.C0550d;
import f2.AbstractC0562c;
import f2.C0560a;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* renamed from: a2.h1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0271h1 implements InterfaceC0261e0 {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0254c f3160a;

    /* renamed from: c  reason: collision with root package name */
    public C0364t f3162c;

    /* renamed from: i  reason: collision with root package name */
    public final C0550d f3165i;

    /* renamed from: j  reason: collision with root package name */
    public final f2 f3166j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f3167k;

    /* renamed from: l  reason: collision with root package name */
    public int f3168l;

    /* renamed from: n  reason: collision with root package name */
    public long f3170n;

    /* renamed from: b  reason: collision with root package name */
    public int f3161b = -1;
    public InterfaceC0205j d = C0204i.f2486b;

    /* renamed from: g  reason: collision with root package name */
    public final C0268g1 f3163g = new C0268g1(this);

    /* renamed from: h  reason: collision with root package name */
    public final ByteBuffer f3164h = ByteBuffer.allocate(5);

    /* renamed from: m  reason: collision with root package name */
    public int f3169m = -1;

    public C0271h1(AbstractC0254c abstractC0254c, C0550d c0550d, f2 f2Var) {
        this.f3160a = abstractC0254c;
        this.f3165i = c0550d;
        this.f3166j = f2Var;
    }

    public static int i(C0560a c0560a, OutputStream outputStream) {
        AbstractC0458a abstractC0458a = c0560a.f4786a;
        if (abstractC0458a != null) {
            int c3 = ((com.google.protobuf.G) abstractC0458a).c(null);
            AbstractC0458a abstractC0458a2 = c0560a.f4786a;
            abstractC0458a2.getClass();
            int c4 = ((com.google.protobuf.G) abstractC0458a2).c(null);
            Logger logger = AbstractC0497u.d;
            if (c4 > 4096) {
                c4 = 4096;
            }
            C0495t c0495t = new C0495t(outputStream, c4);
            abstractC0458a2.e(c0495t);
            if (c0495t.f4571h > 0) {
                c0495t.U0();
            }
            c0560a.f4786a = null;
            return c3;
        }
        ByteArrayInputStream byteArrayInputStream = c0560a.f4788c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        C0503x c0503x = AbstractC0562c.f4792a;
        AbstractC0832d.h(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j3 = 0;
        while (true) {
            int read = byteArrayInputStream.read(bArr);
            if (read == -1) {
                int i3 = (int) j3;
                c0560a.f4788c = null;
                return i3;
            }
            outputStream.write(bArr, 0, read);
            j3 += read;
        }
    }

    @Override // a2.InterfaceC0261e0
    public final void a(int i3) {
        boolean z3;
        if (this.f3161b == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("max size already set", z3);
        this.f3161b = i3;
    }

    @Override // a2.InterfaceC0261e0
    public final InterfaceC0261e0 b(InterfaceC0205j interfaceC0205j) {
        this.d = interfaceC0205j;
        return this;
    }

    @Override // a2.InterfaceC0261e0
    public final void c(C0560a c0560a) {
        int j3;
        if (!this.f3167k) {
            boolean z3 = true;
            this.f3168l++;
            int i3 = this.f3169m + 1;
            this.f3169m = i3;
            this.f3170n = 0L;
            f2 f2Var = this.f3166j;
            for (AbstractC0203h abstractC0203h : f2Var.f3132a) {
                abstractC0203h.i(i3);
            }
            if (this.d == C0204i.f2486b) {
                z3 = false;
            }
            try {
                int available = c0560a.available();
                if (available != 0 && z3) {
                    j3 = g(c0560a);
                } else {
                    j3 = j(c0560a, available);
                }
                if (available != -1 && j3 != available) {
                    throw new Y1.o0(Y1.m0.f2531m.g(AbstractC0046i.d("Message length inaccurate ", j3, available, " != ")));
                }
                long j4 = j3;
                AbstractC0203h[] abstractC0203hArr = f2Var.f3132a;
                for (AbstractC0203h abstractC0203h2 : abstractC0203hArr) {
                    abstractC0203h2.k(j4);
                }
                long j5 = this.f3170n;
                for (AbstractC0203h abstractC0203h3 : abstractC0203hArr) {
                    abstractC0203h3.l(j5);
                }
                int i4 = this.f3169m;
                long j6 = this.f3170n;
                for (AbstractC0203h abstractC0203h4 : f2Var.f3132a) {
                    abstractC0203h4.j(i4, j6, j4);
                }
                return;
            } catch (Y1.o0 e3) {
                throw e3;
            } catch (IOException e4) {
                throw new Y1.o0(Y1.m0.f2531m.g("Failed to frame message").f(e4));
            } catch (RuntimeException e5) {
                throw new Y1.o0(Y1.m0.f2531m.g("Failed to frame message").f(e5));
            }
        }
        throw new IllegalStateException("Framer already closed");
    }

    @Override // a2.InterfaceC0261e0
    public final void close() {
        if (!this.f3167k) {
            this.f3167k = true;
            C0364t c0364t = this.f3162c;
            if (c0364t != null && c0364t.f3593c == 0) {
                this.f3162c = null;
            }
            e(true, true);
        }
    }

    @Override // a2.InterfaceC0261e0
    public final boolean d() {
        return this.f3167k;
    }

    public final void e(boolean z3, boolean z4) {
        C0364t c0364t = this.f3162c;
        this.f3162c = null;
        this.f3160a.v(c0364t, z3, z4, this.f3168l);
        this.f3168l = 0;
    }

    public final void f(C0265f1 c0265f1, boolean z3) {
        ArrayList arrayList = c0265f1.f3129a;
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            i3 += ((C0364t) it.next()).f3593c;
        }
        int i4 = this.f3161b;
        if (i4 >= 0 && i3 > i4) {
            Y1.m0 m0Var = Y1.m0.f2529k;
            Locale locale = Locale.US;
            throw new Y1.o0(m0Var.g("message too large " + i3 + " > " + i4));
        }
        ByteBuffer byteBuffer = this.f3164h;
        byteBuffer.clear();
        byteBuffer.put(z3 ? (byte) 1 : (byte) 0).putInt(i3);
        this.f3165i.getClass();
        C0364t b3 = C0550d.b(5);
        b3.a(byteBuffer.array(), 0, byteBuffer.position());
        if (i3 == 0) {
            this.f3162c = b3;
            return;
        }
        AbstractC0254c abstractC0254c = this.f3160a;
        abstractC0254c.v(b3, false, false, this.f3168l - 1);
        this.f3168l = 1;
        for (int i5 = 0; i5 < arrayList.size() - 1; i5++) {
            abstractC0254c.v((C0364t) arrayList.get(i5), false, false, 0);
        }
        this.f3162c = (C0364t) arrayList.get(arrayList.size() - 1);
        this.f3170n = i3;
    }

    @Override // a2.InterfaceC0261e0
    public final void flush() {
        C0364t c0364t = this.f3162c;
        if (c0364t != null && c0364t.f3593c > 0) {
            e(false, true);
        }
    }

    public final int g(C0560a c0560a) {
        C0265f1 c0265f1 = new C0265f1(this);
        OutputStream b3 = this.d.b(c0265f1);
        try {
            int i3 = i(c0560a, b3);
            b3.close();
            int i4 = this.f3161b;
            if (i4 >= 0 && i3 > i4) {
                Y1.m0 m0Var = Y1.m0.f2529k;
                Locale locale = Locale.US;
                throw new Y1.o0(m0Var.g("message too large " + i3 + " > " + i4));
            }
            f(c0265f1, true);
            return i3;
        } catch (Throwable th) {
            b3.close();
            throw th;
        }
    }

    public final void h(byte[] bArr, int i3, int i4) {
        while (i4 > 0) {
            C0364t c0364t = this.f3162c;
            if (c0364t != null && c0364t.f3592b == 0) {
                e(false, false);
            }
            if (this.f3162c == null) {
                this.f3165i.getClass();
                this.f3162c = C0550d.b(i4);
            }
            int min = Math.min(i4, this.f3162c.f3592b);
            this.f3162c.a(bArr, i3, min);
            i3 += min;
            i4 -= min;
        }
    }

    public final int j(C0560a c0560a, int i3) {
        if (i3 != -1) {
            this.f3170n = i3;
            int i4 = this.f3161b;
            if (i4 >= 0 && i3 > i4) {
                Y1.m0 m0Var = Y1.m0.f2529k;
                Locale locale = Locale.US;
                throw new Y1.o0(m0Var.g("message too large " + i3 + " > " + i4));
            }
            ByteBuffer byteBuffer = this.f3164h;
            byteBuffer.clear();
            byteBuffer.put((byte) 0).putInt(i3);
            if (this.f3162c == null) {
                int position = byteBuffer.position() + i3;
                this.f3165i.getClass();
                this.f3162c = C0550d.b(position);
            }
            h(byteBuffer.array(), 0, byteBuffer.position());
            return i(c0560a, this.f3163g);
        }
        C0265f1 c0265f1 = new C0265f1(this);
        int i5 = i(c0560a, c0265f1);
        f(c0265f1, false);
        return i5;
    }
}
