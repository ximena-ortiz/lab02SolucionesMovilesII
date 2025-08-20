package N0;

import M0.AbstractC0065o;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzadr;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import f0.InterfaceC0558b;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class p extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f1178a;

    /* renamed from: b  reason: collision with root package name */
    public final TaskCompletionSource f1179b;

    /* renamed from: c  reason: collision with root package name */
    public final FirebaseAuth f1180c;
    public final AbstractC0065o d;

    public p(B.b bVar, Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, AbstractC0065o abstractC0065o) {
        this.f1178a = new WeakReference(activity);
        this.f1179b = taskCompletionSource;
        this.f1180c = firebaseAuth;
        this.d = abstractC0065o;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Activity activity = (Activity) this.f1178a.get();
        InterfaceC0558b interfaceC0558b = null;
        TaskCompletionSource taskCompletionSource = this.f1179b;
        if (activity == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            taskCompletionSource.setException(zzadr.zza(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
            B.b.e(context);
        } else if (intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
            if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(stringExtra)) {
                this.f1180c.g(B.b.c(intent)).addOnSuccessListener(new C0082n(taskCompletionSource, context, 2)).addOnFailureListener(new C0082n(taskCompletionSource, context, 0));
                return;
            }
            boolean equals = "com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(stringExtra);
            AbstractC0065o abstractC0065o = this.d;
            if (equals) {
                M0.K c3 = B.b.c(intent);
                abstractC0065o.getClass();
                FirebaseAuth.getInstance(J0.h.e(((C0073e) abstractC0065o).f1144c)).h(abstractC0065o, c3).addOnSuccessListener(new C0082n(taskCompletionSource, context, 4)).addOnFailureListener(new C0082n(taskCompletionSource, context, 1));
            } else if ("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(stringExtra)) {
                M0.K c4 = B.b.c(intent);
                abstractC0065o.getClass();
                FirebaseAuth.getInstance(J0.h.e(((C0073e) abstractC0065o).f1144c)).p(abstractC0065o, c4).addOnSuccessListener(new C0082n(taskCompletionSource, context, 5)).addOnFailureListener(new C0082n(taskCompletionSource, context, 3));
            } else {
                taskCompletionSource.setException(zzadr.zza(AbstractC0822g.I("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
            }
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
            } else if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                taskCompletionSource.setException(zzadr.zza(AbstractC0822g.I("WEB_CONTEXT_CANCELED")));
                B.b.e(context);
            }
        }
    }
}
