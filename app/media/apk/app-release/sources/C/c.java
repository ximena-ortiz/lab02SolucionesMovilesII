package C;

import android.os.Binder;
import android.os.Process;
import java.util.concurrent.Callable;
/* loaded from: classes.dex */
public final class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f196a;

    public c(a aVar) {
        this.f196a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        a aVar = this.f196a;
        aVar.f191e.set(true);
        try {
            Process.setThreadPriority(10);
            aVar.f193i.d();
            Binder.flushPendingCommands();
            return null;
        } finally {
        }
    }
}
