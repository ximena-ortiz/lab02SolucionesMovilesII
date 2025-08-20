package d1;

import android.view.ViewGroup;
import java.util.Date;
import y.C0842e;
import y.C0843f;
/* renamed from: d1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0515g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4650a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4651b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4652c;

    public /* synthetic */ RunnableC0515g(int i3, Object obj, Object obj2) {
        this.f4650a = i3;
        this.f4652c = obj;
        this.f4651b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4650a) {
            case 0:
                ExecutorC0516h executorC0516h = (ExecutorC0516h) this.f4652c;
                executorC0516h.getClass();
                ((Runnable) this.f4651b).run();
                executorC0516h.f4653a.release();
                return;
            case 1:
                n nVar = (n) this.f4652c;
                nVar.getClass();
                nVar.f4673g = new Date().getTime();
                ((Runnable) this.f4651b).run();
                return;
            case 2:
                q qVar = (q) this.f4652c;
                qVar.getClass();
                ((Runnable) this.f4651b).run();
                qVar.f4676b.release();
                return;
            default:
                ViewGroup container = (ViewGroup) this.f4652c;
                kotlin.jvm.internal.i.e(container, "$container");
                C0842e this$0 = (C0842e) this.f4651b;
                kotlin.jvm.internal.i.e(this$0, "this$0");
                container.endViewTransition(null);
                C0843f c0843f = this$0.f6091b;
                throw null;
        }
    }
}
