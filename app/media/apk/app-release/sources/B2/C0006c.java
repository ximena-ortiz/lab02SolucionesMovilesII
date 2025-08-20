package B2;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* renamed from: B2.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0006c extends i0 {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f118j = AtomicReferenceFieldUpdater.newUpdater(C0006c.class, Object.class, "_disposer");
    private volatile Object _disposer;

    /* renamed from: e  reason: collision with root package name */
    public final C0021l f119e;

    /* renamed from: f  reason: collision with root package name */
    public O f120f;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0010e f121i;

    public C0006c(C0010e c0010e, C0021l c0021l) {
        this.f121i = c0010e;
        this.f119e = c0021l;
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        j((Throwable) obj);
        return j2.i.f5311a;
    }

    @Override // B2.i0
    public final void j(Throwable th) {
        C0021l c0021l = this.f119e;
        if (th != null) {
            c0021l.getClass();
            E0.d D3 = c0021l.D(new C0029u(th, false), null);
            if (D3 != null) {
                c0021l.e(D3);
                C0008d c0008d = (C0008d) f118j.get(this);
                if (c0008d != null) {
                    c0008d.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0010e.f126b;
        C0010e c0010e = this.f121i;
        if (atomicIntegerFieldUpdater.decrementAndGet(c0010e) == 0) {
            H[] hArr = c0010e.f127a;
            ArrayList arrayList = new ArrayList(hArr.length);
            for (H h3 : hArr) {
                arrayList.add(h3.getCompleted());
            }
            c0021l.resumeWith(arrayList);
        }
    }
}
