package A1;

import C1.AbstractActivityC0042e;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.r;
import com.google.android.gms.internal.location.zzbp;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
/* loaded from: classes.dex */
public final /* synthetic */ class e implements OnSuccessListener, OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f8a;

    public /* synthetic */ e(k kVar) {
        this.f8a = kVar;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        k kVar = this.f8a;
        kVar.getClass();
        if (exc instanceof r) {
            r rVar = (r) exc;
            if (rVar.getStatusCode() == 6) {
                try {
                    AbstractActivityC0042e abstractActivityC0042e = kVar.f14a;
                    PendingIntent pendingIntent = rVar.getStatus().f3934c;
                    if (pendingIntent != null) {
                        abstractActivityC0042e.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                    }
                } catch (IntentSender.SendIntentException unused) {
                    Log.i("FlutterLocation", "PendingIntent unable to execute request.");
                }
            }
        } else if (((com.google.android.gms.common.api.j) exc).getStatusCode() == 8502) {
            if (Build.VERSION.SDK_INT >= 24) {
                kVar.f29q.addNmeaListener(kVar.f19g, (Handler) null);
            }
            kVar.f15b.requestLocationUpdates(kVar.d, kVar.f18f, Looper.myLooper());
        } else {
            kVar.h("UNEXPECTED_ERROR", exc.getMessage());
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        v0.m mVar = (v0.m) obj;
        int i3 = Build.VERSION.SDK_INT;
        k kVar = this.f8a;
        if (i3 >= 24) {
            kVar.f29q.addNmeaListener(kVar.f19g, (Handler) null);
        }
        zzbp zzbpVar = kVar.f15b;
        if (zzbpVar != null) {
            zzbpVar.requestLocationUpdates(kVar.d, kVar.f18f, Looper.myLooper());
        }
    }
}
