package K2;

import B2.x0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import u2.l;
/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.j implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f804a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f805b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f806c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i3, Object obj, Object obj2) {
        super(1);
        this.f804a = i3;
        this.f805b = obj;
        this.f806c = obj2;
    }

    @Override // u2.l
    public final Object invoke(Object obj) {
        switch (this.f804a) {
            case 0:
                Throwable th = (Throwable) obj;
                ((c) this.f806c).getClass();
                ((d) this.f805b).d();
                return j2.i.f5311a;
            case 1:
                Throwable th2 = (Throwable) obj;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f809g;
                ((c) this.f806c).getClass();
                d dVar = (d) this.f805b;
                atomicReferenceFieldUpdater.set(dVar, null);
                dVar.d();
                return j2.i.f5311a;
            default:
                Throwable th3 = (Throwable) obj;
                ((C2.d) this.f805b).f338c.removeCallbacks((x0) this.f806c);
                return j2.i.f5311a;
        }
    }
}
