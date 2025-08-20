package com.google.android.recaptcha.internal;

import B2.H;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
public final class zzas {
    public static final Task zza(H h3) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(new CancellationTokenSource().getToken());
        h3.invokeOnCompletion(new zzar(taskCompletionSource, h3));
        return taskCompletionSource.getTask();
    }
}
