package b2;

import a2.AbstractRunnableC0244F;
import i2.AbstractC0582b;
import i2.C0581a;
/* renamed from: b2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0345a extends AbstractRunnableC0244F {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3453c;
    public final /* synthetic */ C0347c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0345a(C0347c c0347c, int i3) {
        super(c0347c, 1);
        this.f3453c = i3;
        switch (i3) {
            case 1:
                this.d = c0347c;
                super(c0347c, 1);
                AbstractC0582b.b();
                return;
            default:
                this.d = c0347c;
                AbstractC0582b.b();
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, L2.d] */
    private final void c() {
        C0347c c0347c;
        int i3;
        ?? obj = new Object();
        AbstractC0582b.c();
        try {
            C0581a c0581a = AbstractC0582b.f4952a;
            c0581a.getClass();
            synchronized (this.d.f3456a) {
                L2.d dVar = this.d.f3457b;
                obj.c(dVar, dVar.a());
                c0347c = this.d;
                c0347c.f3460f = false;
                i3 = c0347c.f3467o;
            }
            c0347c.f3463k.c(obj, obj.f910b);
            synchronized (this.d.f3456a) {
                this.d.f3467o -= i3;
            }
            c0581a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, L2.d] */
    @Override // a2.AbstractRunnableC0244F
    public final void a() {
        C0347c c0347c;
        switch (this.f3453c) {
            case 0:
                c();
                return;
            default:
                ?? obj = new Object();
                AbstractC0582b.c();
                try {
                    C0581a c0581a = AbstractC0582b.f4952a;
                    c0581a.getClass();
                    synchronized (this.d.f3456a) {
                        L2.d dVar = this.d.f3457b;
                        obj.c(dVar, dVar.f910b);
                        c0347c = this.d;
                        c0347c.f3461i = false;
                    }
                    c0347c.f3463k.c(obj, obj.f910b);
                    this.d.f3463k.flush();
                    c0581a.getClass();
                    return;
                } catch (Throwable th) {
                    try {
                        AbstractC0582b.f4952a.getClass();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
        }
    }
}
