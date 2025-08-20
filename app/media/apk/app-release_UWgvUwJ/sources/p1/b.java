package p1;

import android.os.AsyncTask;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import q1.C0726d;
import r1.HandlerC0735g;
import r1.RunnableC0734f;
/* loaded from: classes.dex */
public final class b extends AsyncTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f5572a;

    public b(c cVar) {
        this.f5572a = cVar;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Float[] fArr = (Float[]) objArr;
        C0726d c0726d = this.f5572a.d;
        ((ReentrantReadWriteLock) c0726d.f1a).writeLock().lock();
        try {
            return c0726d.f5602b.f(fArr[0].floatValue());
        } finally {
            c0726d.c();
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Set set = (Set) obj;
        HandlerC0735g handlerC0735g = this.f5572a.f5576g.f5650o;
        synchronized (handlerC0735g) {
            handlerC0735g.f5633b = new RunnableC0734f(handlerC0735g.f5634c, set);
        }
        handlerC0735g.sendEmptyMessage(0);
    }
}
