package c;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public final class m implements Executor, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: b  reason: collision with root package name */
    public Runnable f3628b;
    public final /* synthetic */ AbstractActivityC0859w d;

    /* renamed from: a  reason: collision with root package name */
    public final long f3627a = SystemClock.uptimeMillis() + 10000;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3629c = false;

    public m(AbstractActivityC0859w abstractActivityC0859w) {
        this.d = abstractActivityC0859w;
    }

    public final void a(View view) {
        if (!this.f3629c) {
            this.f3629c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f3628b = runnable;
        View decorView = this.d.getWindow().getDecorView();
        if (this.f3629c) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
                return;
            } else {
                decorView.postInvalidate();
                return;
            }
        }
        decorView.postOnAnimation(new G1.b(this, 12));
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.f3628b;
        if (runnable != null) {
            runnable.run();
            this.f3628b = null;
            F.f fVar = this.d.f3636i;
            synchronized (fVar.f557b) {
                z3 = fVar.f556a;
            }
            if (z3) {
                this.f3629c = false;
                this.d.getWindow().getDecorView().post(this);
            }
        } else if (SystemClock.uptimeMillis() > this.f3627a) {
            this.f3629c = false;
            this.d.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
