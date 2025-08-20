package A1;

import C0.C0036b;
import C0.C0037c;
import C1.AbstractActivityC0042e;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.lyokone.location.FlutterLocationService;
import java.util.HashSet;
/* loaded from: classes.dex */
public final class m implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f32a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f33b;

    public /* synthetic */ m(Object obj, int i3) {
        this.f32a = i3;
        this.f33b = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj = this.f33b;
        switch (this.f32a) {
            case 0:
                Log.d("LocationPlugin", "Service connected: " + componentName);
                FlutterLocationService flutterLocationService = ((l) iBinder).f31a;
                n nVar = (n) obj;
                nVar.f36c = flutterLocationService;
                flutterLocationService.d((AbstractActivityC0042e) nVar.d.f371a);
                ((HashSet) nVar.d.d).add(nVar.f36c.f4599e);
                ((HashSet) nVar.d.f373c).add(nVar.f36c.f4599e);
                D1.d dVar = nVar.d;
                FlutterLocationService flutterLocationService2 = nVar.f36c;
                flutterLocationService2.getClass();
                ((HashSet) dVar.f373c).add(flutterLocationService2);
                b bVar = nVar.f34a;
                FlutterLocationService flutterLocationService3 = nVar.f36c;
                k kVar = flutterLocationService3.f4599e;
                bVar.f5a = kVar;
                bVar.f6b = flutterLocationService3;
                nVar.f35b.f45b = kVar;
                return;
            default:
                C0.d dVar2 = (C0.d) obj;
                dVar2.f212b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                dVar2.a().post(new C0036b(this, iBinder));
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f32a) {
            case 0:
                Log.d("LocationPlugin", "Service disconnected:" + componentName);
                return;
            default:
                C0.d dVar = (C0.d) this.f33b;
                dVar.f212b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                dVar.a().post(new C0037c(this, 0));
                return;
        }
    }
}
