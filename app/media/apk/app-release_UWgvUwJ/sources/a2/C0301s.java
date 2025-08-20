package a2;

import Y1.AbstractC0218x;
import Y1.C0211p;
import i2.AbstractC0582b;
import i2.C0583c;
import java.util.ArrayList;
import java.util.List;
/* renamed from: a2.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0301s extends AbstractRunnableC0244F {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3265c = 0;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0301s(Q0 q02, C0211p c0211p) {
        super(c0211p, 0);
        this.d = q02;
    }

    @Override // a2.AbstractRunnableC0244F
    public final void b() {
        List<Runnable> list;
        switch (this.f3265c) {
            case 0:
                A1.b bVar = (A1.b) this.d;
                AbstractC0582b.c();
                try {
                    C0583c c0583c = ((C0307u) bVar.f7c).f3282b;
                    AbstractC0582b.a();
                    AbstractC0582b.f4952a.getClass();
                    if (((Y1.m0) bVar.f6b) == null) {
                        ((AbstractC0218x) bVar.f5a).j();
                    }
                    AbstractC0582b.f4952a.getClass();
                    return;
                } catch (Throwable th) {
                    try {
                        AbstractC0582b.f4952a.getClass();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            case 1:
                ((Q0) this.d).h();
                return;
            default:
                L l3 = (L) this.d;
                l3.getClass();
                List arrayList = new ArrayList();
                while (true) {
                    synchronized (l3) {
                        try {
                            if (l3.f2815c.isEmpty()) {
                                l3.f2815c = null;
                                l3.f2814b = true;
                                return;
                            }
                            list = l3.f2815c;
                            l3.f2815c = arrayList;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    for (Runnable runnable : list) {
                        runnable.run();
                    }
                    list.clear();
                    arrayList = list;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0301s(Q0 q02, L l3) {
        super(q02.f2864c, 0);
        this.d = l3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0301s(A1.b bVar) {
        super(((C0307u) bVar.f7c).f3285f, 0);
        this.d = bVar;
    }
}
