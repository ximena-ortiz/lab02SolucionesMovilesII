package B2;

import java.util.concurrent.ScheduledFuture;
/* renamed from: B2.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0018i extends AbstractC0019j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f138a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f139b;

    public /* synthetic */ C0018i(Object obj, int i3) {
        this.f138a = i3;
        this.f139b = obj;
    }

    @Override // B2.AbstractC0019j
    public final void a(Throwable th) {
        switch (this.f138a) {
            case 0:
                if (th != null) {
                    ((ScheduledFuture) this.f139b).cancel(false);
                    return;
                }
                return;
            case 1:
                ((O) this.f139b).a();
                return;
            default:
                ((u2.l) this.f139b).invoke(th);
                return;
        }
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f138a) {
            case 0:
                a((Throwable) obj);
                return j2.i.f5311a;
            case 1:
                a((Throwable) obj);
                return j2.i.f5311a;
            default:
                a((Throwable) obj);
                return j2.i.f5311a;
        }
    }

    public final String toString() {
        switch (this.f138a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f139b) + ']';
            case 1:
                return "DisposeOnCancel[" + ((O) this.f139b) + ']';
            default:
                return "InvokeOnCancel[" + ((u2.l) this.f139b).getClass().getSimpleName() + '@' + E.i(this) + ']';
        }
    }
}
