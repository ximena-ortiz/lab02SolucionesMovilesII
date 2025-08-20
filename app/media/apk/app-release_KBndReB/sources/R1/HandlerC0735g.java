package r1;

import android.os.Handler;
import android.os.Message;
/* renamed from: r1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC0735g extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5632a = false;

    /* renamed from: b  reason: collision with root package name */
    public RunnableC0734f f5633b = null;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0736h f5634c;

    public HandlerC0735g(C0736h c0736h) {
        this.f5634c = c0736h;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        RunnableC0734f runnableC0734f;
        if (message.what == 1) {
            this.f5632a = false;
            if (this.f5633b != null) {
                sendEmptyMessage(0);
                return;
            }
            return;
        }
        removeMessages(0);
        if (this.f5632a || this.f5633b == null) {
            return;
        }
        j1.c S = this.f5634c.f5637a.S();
        synchronized (this) {
            runnableC0734f = this.f5633b;
            this.f5633b = null;
            this.f5632a = true;
        }
        runnableC0734f.f5628b = new G1.b(this, 19);
        runnableC0734f.f5629c = S;
        float f3 = this.f5634c.f5637a.R().f4223b;
        runnableC0734f.f5630e = f3;
        runnableC0734f.d = new v1.b(Math.pow(2.0d, Math.min(f3, runnableC0734f.f5631f.f5649n)) * 256.0d);
        this.f5634c.f5641f.execute(runnableC0734f);
    }
}
