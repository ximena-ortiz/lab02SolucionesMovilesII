package J0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class g extends BroadcastReceiver {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReference f758b = new AtomicReference();

    /* renamed from: a  reason: collision with root package name */
    public final Context f759a;

    public g(Context context) {
        this.f759a = context;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (h.f760k) {
            try {
                Iterator it = ((i.j) h.f761l.values()).iterator();
                while (it.hasNext()) {
                    ((h) it.next()).g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f759a.unregisterReceiver(this);
    }
}
