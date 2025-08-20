package com.google.android.recaptcha.internal;

import B2.C0027s;
import B2.E;
import B2.H;
import B2.r;
import B2.r0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
/* loaded from: classes.dex */
public final class zzbx {
    public static final H zza(Task task) {
        final C0027s a3 = E.a();
        task.addOnCompleteListener(zzbv.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzbu
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                r rVar = r.this;
                Exception exception = task2.getException();
                if (exception == null) {
                    if (task2.isCanceled()) {
                        ((r0) rVar).cancel(null);
                        return;
                    }
                    ((C0027s) rVar).B(task2.getResult());
                    return;
                }
                ((C0027s) rVar).N(exception);
            }
        });
        return new zzbw(a3);
    }
}
