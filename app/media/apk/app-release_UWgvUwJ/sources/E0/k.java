package e0;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zzd;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class k extends zau {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4763a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0540d f4764b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public k(e0.C0540d r1, android.content.Context r2) {
        /*
            r0 = this;
            r0.f4764b = r1
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r1 != 0) goto Ld
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            goto L11
        Ld:
            android.os.Looper r1 = android.os.Looper.myLooper()
        L11:
            r0.<init>(r1)
            android.content.Context r1 = r2.getApplicationContext()
            r0.f4763a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.k.<init>(e0.d, android.content.Context):void");
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        PendingIntent activity;
        int i3 = message.what;
        if (i3 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i3);
            return;
        }
        int i4 = C0541e.f4750a;
        C0540d c0540d = this.f4764b;
        Context context = this.f4763a;
        int c3 = c0540d.c(context, i4);
        AtomicBoolean atomicBoolean = AbstractC0544h.f4753a;
        if (c3 != 1 && c3 != 2 && c3 != 3 && c3 != 9) {
            return;
        }
        Intent a3 = c0540d.a(context, c3, "n");
        if (a3 == null) {
            activity = null;
        } else {
            activity = PendingIntent.getActivity(context, 0, a3, zzd.zza | 134217728);
        }
        c0540d.g(context, c3, activity);
    }
}
