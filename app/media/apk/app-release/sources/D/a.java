package D;

import B.d;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class a extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f341a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Looper looper) {
        super(looper);
        this.f341a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        d[] dVarArr;
        if (message.what != 1) {
            super.handleMessage(message);
            return;
        }
        c cVar = this.f341a;
        while (true) {
            synchronized (cVar.f348b) {
                try {
                    size = cVar.d.size();
                    if (size <= 0) {
                        return;
                    }
                    dVarArr = new d[size];
                    cVar.d.toArray(dVarArr);
                    cVar.d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i3 = 0; i3 < size; i3++) {
                d dVar = dVarArr[i3];
                int size2 = ((ArrayList) dVar.f60c).size();
                for (int i4 = 0; i4 < size2; i4++) {
                    b bVar = (b) ((ArrayList) dVar.f60c).get(i4);
                    if (!bVar.d) {
                        bVar.f343b.onReceive(cVar.f347a, (Intent) dVar.f59b);
                    }
                }
            }
        }
    }
}
