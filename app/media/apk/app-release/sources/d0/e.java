package d0;

import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.y;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.o;
import g.C0563a;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n1.C;
import y.V;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public B.a f4611a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4612b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4613c;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f4614e;

    /* renamed from: f  reason: collision with root package name */
    public final ThreadPoolExecutor f4615f;

    /* renamed from: g  reason: collision with root package name */
    public volatile C.a f4616g;

    /* renamed from: h  reason: collision with root package name */
    public volatile C.a f4617h;

    /* renamed from: i  reason: collision with root package name */
    public final Semaphore f4618i;

    /* renamed from: j  reason: collision with root package name */
    public final Set f4619j;

    public e(SignInHubActivity signInHubActivity, Set set) {
        ThreadPoolExecutor threadPoolExecutor = C.a.f185j;
        this.f4612b = false;
        this.f4613c = false;
        this.d = true;
        this.f4614e = false;
        signInHubActivity.getApplicationContext();
        this.f4615f = threadPoolExecutor;
        this.f4618i = new Semaphore(0);
        this.f4619j = set;
    }

    public final void a() {
        if (this.f4616g != null) {
            if (!this.f4612b) {
                this.f4614e = true;
            }
            if (this.f4617h != null) {
                this.f4616g.getClass();
                this.f4616g = null;
                return;
            }
            this.f4616g.getClass();
            C.a aVar = this.f4616g;
            aVar.d.set(true);
            if (aVar.f189b.cancel(false)) {
                this.f4617h = this.f4616g;
            }
            this.f4616g = null;
        }
    }

    public final void b(C.a aVar, Object obj) {
        boolean z3;
        if (this.f4616g != aVar) {
            if (this.f4617h == aVar) {
                SystemClock.uptimeMillis();
                this.f4617h = null;
                c();
            }
        } else if (!this.f4613c) {
            SystemClock.uptimeMillis();
            this.f4616g = null;
            B.a aVar2 = this.f4611a;
            if (aVar2 != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    aVar2.h(obj);
                    return;
                }
                synchronized (aVar2.f3422a) {
                    if (aVar2.f3426f == y.f3421k) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    aVar2.f3426f = obj;
                }
                if (z3) {
                    C0563a.M().N(aVar2.f3430j);
                }
            }
        }
    }

    public final void c() {
        if (this.f4617h == null && this.f4616g != null) {
            this.f4616g.getClass();
            C.a aVar = this.f4616g;
            ThreadPoolExecutor threadPoolExecutor = this.f4615f;
            if (aVar.f190c != 1) {
                int g3 = V.g(aVar.f190c);
                if (g3 != 1) {
                    if (g3 != 2) {
                        throw new IllegalStateException("We should never reach this state");
                    }
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            aVar.f190c = 2;
            aVar.f188a.getClass();
            threadPoolExecutor.execute(aVar.f189b);
        }
    }

    public final void d() {
        Iterator it = this.f4619j.iterator();
        if (!it.hasNext()) {
            try {
                this.f4618i.tryAcquire(0, 5L, TimeUnit.SECONDS);
                return;
            } catch (InterruptedException e3) {
                Log.i("GACSignInLoader", "Unexpected InterruptedException", e3);
                Thread.currentThread().interrupt();
                return;
            }
        }
        ((o) it.next()).getClass();
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        C.f(this, sb);
        sb.append(" id=");
        sb.append(0);
        sb.append("}");
        return sb.toString();
    }
}
