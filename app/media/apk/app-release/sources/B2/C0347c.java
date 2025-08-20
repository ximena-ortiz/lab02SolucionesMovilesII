package b2;

import a2.K;
import a2.Y1;
import i2.AbstractC0582b;
import java.io.IOException;
import java.net.Socket;
import x0.AbstractC0832d;
/* renamed from: b2.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0347c implements L2.m {

    /* renamed from: c  reason: collision with root package name */
    public final Y1 f3458c;
    public final C0357m d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3459e;

    /* renamed from: k  reason: collision with root package name */
    public L2.b f3463k;

    /* renamed from: l  reason: collision with root package name */
    public Socket f3464l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3465m;

    /* renamed from: n  reason: collision with root package name */
    public int f3466n;

    /* renamed from: o  reason: collision with root package name */
    public int f3467o;

    /* renamed from: a  reason: collision with root package name */
    public final Object f3456a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final L2.d f3457b = new Object();

    /* renamed from: f  reason: collision with root package name */
    public boolean f3460f = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3461i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3462j = false;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, L2.d] */
    public C0347c(Y1 y12, C0357m c0357m) {
        AbstractC0832d.h(y12, "executor");
        this.f3458c = y12;
        this.d = c0357m;
        this.f3459e = 10000;
    }

    public final void a(L2.b bVar, Socket socket) {
        boolean z3;
        if (this.f3463k == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("AsyncSink's becomeConnected should only be called once.", z3);
        this.f3463k = bVar;
        this.f3464l = socket;
    }

    @Override // L2.m
    public final void c(L2.d dVar, long j3) {
        if (!this.f3462j) {
            AbstractC0582b.c();
            try {
                synchronized (this.f3456a) {
                    this.f3457b.c(dVar, j3);
                    int i3 = this.f3467o + this.f3466n;
                    this.f3467o = i3;
                    boolean z3 = false;
                    this.f3466n = 0;
                    if (!this.f3465m && i3 > this.f3459e) {
                        this.f3465m = true;
                        z3 = true;
                    } else {
                        if (!this.f3460f && !this.f3461i && this.f3457b.a() > 0) {
                            this.f3460f = true;
                        }
                        AbstractC0582b.f4952a.getClass();
                        return;
                    }
                    if (z3) {
                        try {
                            this.f3464l.close();
                        } catch (IOException e3) {
                            this.d.q(e3);
                        }
                        AbstractC0582b.f4952a.getClass();
                        return;
                    }
                    this.f3458c.execute(new C0345a(this, 0));
                    AbstractC0582b.f4952a.getClass();
                    return;
                }
            } catch (Throwable th) {
                try {
                    AbstractC0582b.f4952a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new IOException("closed");
    }

    @Override // L2.m, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f3462j) {
            return;
        }
        this.f3462j = true;
        this.f3458c.execute(new K(this, 12));
    }

    @Override // L2.m, java.io.Flushable
    public final void flush() {
        if (!this.f3462j) {
            AbstractC0582b.c();
            try {
                synchronized (this.f3456a) {
                    if (this.f3461i) {
                        AbstractC0582b.f4952a.getClass();
                        return;
                    }
                    this.f3461i = true;
                    this.f3458c.execute(new C0345a(this, 1));
                    AbstractC0582b.f4952a.getClass();
                    return;
                }
            } catch (Throwable th) {
                try {
                    AbstractC0582b.f4952a.getClass();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        throw new IOException("closed");
    }
}
