package E;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f471a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f472b;

    public /* synthetic */ h(Context context, int i3) {
        this.f471a = i3;
        this.f472b = context;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f471a) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new h(this.f472b, 1));
                return;
            default:
                f.s(this.f472b, new Object(), f.f459a, false);
                return;
        }
    }
}
