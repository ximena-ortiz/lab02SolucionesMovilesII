package C;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.CountDownLatch;
/* loaded from: classes.dex */
public final class f extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        CountDownLatch countDownLatch;
        e eVar = (e) message.obj;
        int i3 = message.what;
        if (i3 != 1) {
            if (i3 == 2) {
                eVar.f198a.getClass();
                return;
            }
            return;
        }
        a aVar = eVar.f198a;
        Object obj = eVar.f199b[0];
        if (aVar.d.get()) {
            countDownLatch = aVar.f192f;
            try {
                d0.e eVar2 = aVar.f193i;
                if (eVar2.f4617h == aVar) {
                    SystemClock.uptimeMillis();
                    eVar2.f4617h = null;
                    eVar2.c();
                }
                countDownLatch.countDown();
            } finally {
            }
        } else {
            countDownLatch = aVar.f192f;
            try {
                aVar.f193i.b(aVar, obj);
            } finally {
            }
        }
        aVar.f190c = 3;
    }
}
