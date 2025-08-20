package J0;

import B2.Z;
import N0.w;
import O0.r;
import java.util.concurrent.Executor;
import y.V;
/* loaded from: classes.dex */
public final class b implements O0.e {

    /* renamed from: b  reason: collision with root package name */
    public static final b f749b = new b(1);

    /* renamed from: c  reason: collision with root package name */
    public static final b f750c = new b(2);
    public static final b d = new b(3);

    /* renamed from: g  reason: collision with root package name */
    public static final b f751g = new b(4);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f752a;

    public /* synthetic */ b(int i3) {
        this.f752a = i3;
    }

    public static final void a(int i3, long j3) {
        if (i3 >= 0 && i3 < 1000000000) {
            if (-62135596800L <= j3 && j3 < 253402300800L) {
                return;
            }
            throw new IllegalArgumentException(("Timestamp seconds out of range: " + j3).toString());
        }
        throw new IllegalArgumentException(V.d(i3, "Timestamp nanoseconds out of range: ").toString());
    }

    @Override // O0.e
    public Object c(w wVar) {
        switch (this.f752a) {
            case 1:
                Object f3 = wVar.f(new r(K0.a.class, Executor.class));
                kotlin.jvm.internal.i.d(f3, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f3);
            case 2:
                Object f4 = wVar.f(new r(K0.c.class, Executor.class));
                kotlin.jvm.internal.i.d(f4, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f4);
            case 3:
                Object f5 = wVar.f(new r(K0.b.class, Executor.class));
                kotlin.jvm.internal.i.d(f5, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f5);
            default:
                Object f6 = wVar.f(new r(K0.d.class, Executor.class));
                kotlin.jvm.internal.i.d(f6, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return new Z((Executor) f6);
        }
    }
}
