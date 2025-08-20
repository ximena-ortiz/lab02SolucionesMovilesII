package i1;

import B2.Z;
import K0.b;
import K0.c;
import K0.d;
import N0.w;
import O0.e;
import O0.r;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.i;
/* renamed from: i1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0580a implements e {

    /* renamed from: b  reason: collision with root package name */
    public static final C0580a f4946b = new C0580a(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C0580a f4947c = new C0580a(1);
    public static final C0580a d = new C0580a(2);

    /* renamed from: g  reason: collision with root package name */
    public static final C0580a f4948g = new C0580a(3);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4949a;

    public /* synthetic */ C0580a(int i3) {
        this.f4949a = i3;
    }

    @Override // O0.e
    public final Object c(w wVar) {
        switch (this.f4949a) {
            case 0:
                Object f3 = wVar.f(new r(K0.a.class, Executor.class));
                i.d(f3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f3);
            case 1:
                Object f4 = wVar.f(new r(c.class, Executor.class));
                i.d(f4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f4);
            case 2:
                Object f5 = wVar.f(new r(b.class, Executor.class));
                i.d(f5, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f5);
            default:
                Object f6 = wVar.f(new r(d.class, Executor.class));
                i.d(f6, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f6);
        }
    }
}
