package com.google.android.recaptcha.internal;

import B2.H;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.TaskCompletionSource;
import j2.i;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.j;
import u2.l;
/* loaded from: classes.dex */
final class zzar extends j implements l {
    final /* synthetic */ TaskCompletionSource zza;
    final /* synthetic */ H zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzar(TaskCompletionSource taskCompletionSource, H h3) {
        super(1);
        this.zza = taskCompletionSource;
        this.zzb = h3;
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Exception exc;
        Throwable th = (Throwable) obj;
        if (th instanceof CancellationException) {
            this.zza.setException((Exception) th);
        } else {
            Throwable completionExceptionOrNull = this.zzb.getCompletionExceptionOrNull();
            if (completionExceptionOrNull == null) {
                this.zza.setResult(this.zzb.getCompleted());
            } else {
                TaskCompletionSource taskCompletionSource = this.zza;
                if (completionExceptionOrNull instanceof Exception) {
                    exc = (Exception) completionExceptionOrNull;
                } else {
                    exc = null;
                }
                if (exc == null) {
                    exc = new RuntimeExecutionException(completionExceptionOrNull);
                }
                taskCompletionSource.setException(exc);
            }
        }
        return i.f5311a;
    }
}
