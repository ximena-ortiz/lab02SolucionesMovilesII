package a2;

import Y1.AbstractC0203h;
import Y1.C0204i;
import Y1.InterfaceC0205j;
import e0.C0545i;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import x0.AbstractC0832d;
/* renamed from: a2.e1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0262e1 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0251b f3107a;

    /* renamed from: b  reason: collision with root package name */
    public int f3108b;

    /* renamed from: c  reason: collision with root package name */
    public final f2 f3109c;
    public final j2 d;

    /* renamed from: e  reason: collision with root package name */
    public InterfaceC0205j f3110e;

    /* renamed from: f  reason: collision with root package name */
    public byte[] f3111f;

    /* renamed from: i  reason: collision with root package name */
    public int f3112i;

    /* renamed from: j  reason: collision with root package name */
    public int f3113j;

    /* renamed from: k  reason: collision with root package name */
    public int f3114k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3115l;

    /* renamed from: m  reason: collision with root package name */
    public C0240B f3116m;

    /* renamed from: n  reason: collision with root package name */
    public C0240B f3117n;

    /* renamed from: o  reason: collision with root package name */
    public long f3118o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3119p;

    /* renamed from: q  reason: collision with root package name */
    public int f3120q;

    /* renamed from: r  reason: collision with root package name */
    public int f3121r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3122s;

    /* renamed from: t  reason: collision with root package name */
    public volatile boolean f3123t;

    public C0262e1(AbstractC0251b abstractC0251b, int i3, f2 f2Var, j2 j2Var) {
        C0204i c0204i = C0204i.f2486b;
        this.f3113j = 1;
        this.f3114k = 5;
        this.f3117n = new C0240B();
        this.f3119p = false;
        this.f3120q = -1;
        this.f3122s = false;
        this.f3123t = false;
        this.f3107a = abstractC0251b;
        this.f3110e = c0204i;
        this.f3108b = i3;
        this.f3109c = f2Var;
        AbstractC0832d.h(j2Var, "transportTracer");
        this.d = j2Var;
    }

    public final void a() {
        String str;
        if (this.f3119p) {
            return;
        }
        boolean z3 = true;
        this.f3119p = true;
        while (!this.f3123t && this.f3118o > 0 && g()) {
            try {
                int g3 = y.V.g(this.f3113j);
                if (g3 != 0) {
                    if (g3 == 1) {
                        e();
                        this.f3118o--;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid state: ");
                        int i3 = this.f3113j;
                        if (i3 != 1) {
                            if (i3 != 2) {
                                str = "null";
                            } else {
                                str = "BODY";
                            }
                        } else {
                            str = "HEADER";
                        }
                        sb.append(str);
                        throw new AssertionError(sb.toString());
                    }
                } else {
                    f();
                }
            } catch (Throwable th) {
                this.f3119p = false;
                throw th;
            }
        }
        if (this.f3123t) {
            close();
            this.f3119p = false;
            return;
        }
        if (this.f3122s) {
            if (this.f3117n.f2724c != 0) {
                z3 = false;
            }
            if (z3) {
                close();
            }
        }
        this.f3119p = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (d()) {
            return;
        }
        C0240B c0240b = this.f3116m;
        boolean z3 = true;
        if (c0240b == null || c0240b.f2724c <= 0) {
            z3 = false;
        }
        try {
            C0240B c0240b2 = this.f3117n;
            if (c0240b2 != null) {
                c0240b2.close();
            }
            C0240B c0240b3 = this.f3116m;
            if (c0240b3 != null) {
                c0240b3.close();
            }
            this.f3117n = null;
            this.f3116m = null;
            this.f3107a.c(z3);
        } catch (Throwable th) {
            this.f3117n = null;
            this.f3116m = null;
            throw th;
        }
    }

    public final boolean d() {
        if (this.f3117n == null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [a2.x1, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v3, types: [a2.x1, java.io.InputStream] */
    public final void e() {
        C0259d1 c0259d1;
        int i3 = this.f3120q;
        long j3 = this.f3121r;
        f2 f2Var = this.f3109c;
        for (AbstractC0203h abstractC0203h : f2Var.f3132a) {
            abstractC0203h.d(i3, j3);
        }
        this.f3121r = 0;
        if (this.f3115l) {
            InterfaceC0205j interfaceC0205j = this.f3110e;
            if (interfaceC0205j != C0204i.f2486b) {
                try {
                    C0240B c0240b = this.f3116m;
                    C0321y1 c0321y1 = AbstractC0324z1.f3342a;
                    ?? inputStream = new InputStream();
                    AbstractC0832d.h(c0240b, "buffer");
                    inputStream.f3333a = c0240b;
                    c0259d1 = new C0259d1(interfaceC0205j.c(inputStream), this.f3108b, f2Var);
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            } else {
                throw new Y1.o0(Y1.m0.f2531m.g("Can't decode compressed gRPC message as compression not configured"));
            }
        } else {
            long j4 = this.f3116m.f2724c;
            for (AbstractC0203h abstractC0203h2 : f2Var.f3132a) {
                abstractC0203h2.f(j4);
            }
            C0240B c0240b2 = this.f3116m;
            C0321y1 c0321y12 = AbstractC0324z1.f3342a;
            ?? inputStream2 = new InputStream();
            AbstractC0832d.h(c0240b2, "buffer");
            inputStream2.f3333a = c0240b2;
            c0259d1 = inputStream2;
        }
        this.f3116m.getClass();
        this.f3116m = null;
        AbstractC0251b abstractC0251b = this.f3107a;
        C0545i c0545i = new C0545i(15);
        c0545i.f4759b = c0259d1;
        abstractC0251b.f3079j.p(c0545i);
        this.f3113j = 1;
        this.f3114k = 5;
    }

    public final void f() {
        boolean z3;
        int j3 = this.f3116m.j();
        if ((j3 & 254) == 0) {
            if ((j3 & 1) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f3115l = z3;
            C0240B c0240b = this.f3116m;
            c0240b.a(4);
            int j4 = c0240b.j() | (c0240b.j() << 24) | (c0240b.j() << 16) | (c0240b.j() << 8);
            this.f3114k = j4;
            if (j4 >= 0 && j4 <= this.f3108b) {
                int i3 = this.f3120q + 1;
                this.f3120q = i3;
                for (AbstractC0203h abstractC0203h : this.f3109c.f3132a) {
                    abstractC0203h.c(i3);
                }
                j2 j2Var = this.d;
                ((E0) j2Var.f3194c).e();
                ((h2) j2Var.f3193b).c();
                this.f3113j = 2;
                return;
            }
            Y1.m0 m0Var = Y1.m0.f2529k;
            Locale locale = Locale.US;
            throw new Y1.o0(m0Var.g("gRPC message exceeds maximum size " + this.f3108b + ": " + j4));
        }
        throw new Y1.o0(Y1.m0.f2531m.g("gRPC frame header malformed: reserved bits not zero"));
    }

    public final boolean g() {
        f2 f2Var = this.f3109c;
        int i3 = 0;
        try {
            if (this.f3116m == null) {
                this.f3116m = new C0240B();
            }
            int i4 = 0;
            while (true) {
                try {
                    int i5 = this.f3114k - this.f3116m.f2724c;
                    if (i5 > 0) {
                        int i6 = this.f3117n.f2724c;
                        if (i6 == 0) {
                            if (i4 > 0) {
                                this.f3107a.a(i4);
                                if (this.f3113j == 2) {
                                    f2Var.a(i4);
                                    this.f3121r += i4;
                                }
                            }
                            return false;
                        }
                        int min = Math.min(i5, i6);
                        i4 += min;
                        this.f3116m.n(this.f3117n.f(min));
                    } else if (i4 > 0) {
                        this.f3107a.a(i4);
                        if (this.f3113j == 2) {
                            f2Var.a(i4);
                            this.f3121r += i4;
                            return true;
                        }
                        return true;
                    } else {
                        return true;
                    }
                } catch (Throwable th) {
                    int i7 = i4;
                    th = th;
                    i3 = i7;
                    if (i3 > 0) {
                        this.f3107a.a(i3);
                        if (this.f3113j == 2) {
                            f2Var.a(i3);
                            this.f3121r += i3;
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
