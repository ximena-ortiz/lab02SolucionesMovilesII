package c;

import android.content.Intent;
import android.content.IntentSender;
import e.C0534c;
import e.InterfaceC0533b;
/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3609a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3610b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ h f3611c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g(h hVar, int i3, Object obj, int i4) {
        this.f3609a = i4;
        this.f3611c = hVar;
        this.f3610b = i3;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3609a) {
            case 0:
                Object obj = ((d0.j) this.d).f4627b;
                h hVar = this.f3611c;
                String str = (String) hVar.f3612a.get(Integer.valueOf(this.f3610b));
                if (str != null) {
                    C0534c c0534c = (C0534c) hVar.f3615e.get(str);
                    if (c0534c != null) {
                        InterfaceC0533b interfaceC0533b = c0534c.f4734a;
                        if (hVar.d.remove(str)) {
                            interfaceC0533b.g(obj);
                            return;
                        }
                        return;
                    }
                    hVar.f3617g.remove(str);
                    hVar.f3616f.put(str, obj);
                    return;
                }
                return;
            default:
                this.f3611c.a(this.f3610b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.d));
                return;
        }
    }
}
