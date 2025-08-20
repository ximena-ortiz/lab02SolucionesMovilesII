package N0;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.d0;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.p002firebaseauthapi.zzadr;
import com.google.android.gms.tasks.TaskCompletionSource;
import f0.InterfaceC0558b;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class q extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1181a = 0;

    /* renamed from: b  reason: collision with root package name */
    public Object f1182b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1183c;

    public q(B.b bVar, Activity activity, TaskCompletionSource taskCompletionSource) {
        this.f1182b = new WeakReference(activity);
        this.f1183c = taskCompletionSource;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        InterfaceC0558b interfaceC0558b = null;
        switch (this.f1181a) {
            case 0:
                Activity activity = (Activity) ((WeakReference) this.f1182b).get();
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1183c;
                if (activity == null) {
                    Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
                    taskCompletionSource.setException(zzadr.zza(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
                    B.b.e(context);
                    return;
                } else if (intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
                    String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
                    if ("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra)) {
                        taskCompletionSource.setResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
                        B.b.e(context);
                        return;
                    }
                    taskCompletionSource.setException(zzadr.zza(AbstractC0822g.I("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
                    return;
                } else {
                    HashMap hashMap = C.f1107a;
                    if (intent.hasExtra("com.google.firebase.auth.internal.STATUS")) {
                        com.google.android.gms.common.internal.F.c(intent.hasExtra("com.google.firebase.auth.internal.STATUS"));
                        Parcelable.Creator<Status> creator = Status.CREATOR;
                        byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.STATUS");
                        if (byteArrayExtra != null) {
                            interfaceC0558b = AbstractC0832d.o(byteArrayExtra, creator);
                        }
                        taskCompletionSource.setException(zzadr.zza((Status) interfaceC0558b));
                        B.b.e(context);
                        return;
                    } else if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                        taskCompletionSource.setException(zzadr.zza(AbstractC0822g.I("WEB_CONTEXT_CANCELED")));
                        B.b.e(context);
                        return;
                    } else {
                        return;
                    }
                }
            default:
                Uri data = intent.getData();
                if (data != null) {
                    str = data.getSchemeSpecificPart();
                } else {
                    str = null;
                }
                if ("com.google.android.gms".equals(str)) {
                    com.google.android.gms.common.api.internal.B b3 = (com.google.android.gms.common.api.internal.B) this.f1183c;
                    com.google.android.gms.common.api.internal.C c3 = (com.google.android.gms.common.api.internal.C) ((d0) b3.f3942b).f4012c;
                    c3.f3944b.set(null);
                    zau zauVar = c3.f3947f.f4036n;
                    zauVar.sendMessage(zauVar.obtainMessage(3));
                    AlertDialog alertDialog = (AlertDialog) b3.f3941a;
                    if (alertDialog.isShowing()) {
                        alertDialog.dismiss();
                    }
                    synchronized (this) {
                        try {
                            Context context2 = (Context) this.f1182b;
                            if (context2 != null) {
                                context2.unregisterReceiver(this);
                            }
                            this.f1182b = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public q(com.google.android.gms.common.api.internal.B b3) {
        this.f1183c = b3;
    }
}
