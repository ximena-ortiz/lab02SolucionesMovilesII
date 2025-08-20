package a2;

import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.Future;
/* loaded from: classes.dex */
public final class D1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Collection f2742a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ P1 f2743b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Future f2744c;
    public final /* synthetic */ Future d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ J0 f2745e;

    public D1(J0 j02, Collection collection, P1 p12, Future future, Future future2) {
        this.f2745e = j02;
        this.f2742a = collection;
        this.f2743b = p12;
        this.f2744c = future;
        this.d = future2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Y1.m0 m0Var;
        for (P1 p12 : this.f2742a) {
            if (p12 != this.f2743b) {
                p12.f2856a.g(J0.f2773G);
            }
        }
        Future future = this.f2744c;
        if (future != null) {
            future.cancel(false);
        }
        Future future2 = this.d;
        if (future2 != null) {
            future2.cancel(false);
        }
        J0 j02 = this.f2745e;
        L1.m mVar = ((U0) j02.f2778D.f2747b).f2926I;
        synchronized (mVar.f881b) {
            try {
                ((HashSet) mVar.f882c).remove(j02);
                if (((HashSet) mVar.f882c).isEmpty()) {
                    m0Var = (Y1.m0) mVar.d;
                    mVar.f882c = new HashSet();
                } else {
                    m0Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (m0Var != null) {
            ((U0) mVar.f883g).f2925H.e(m0Var);
        }
    }
}
