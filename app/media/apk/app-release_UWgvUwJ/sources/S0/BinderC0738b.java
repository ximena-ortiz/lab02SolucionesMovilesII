package s0;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.fido.zzq;
import com.google.android.gms.tasks.TaskCompletionSource;
import n1.C;
/* renamed from: s0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0738b extends zzq {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f5655a;

    public BinderC0738b(TaskCompletionSource taskCompletionSource) {
        this.f5655a = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.fido.zzr
    public final void zzb(Status status, PendingIntent pendingIntent) {
        C.z(status, pendingIntent, this.f5655a);
    }
}
