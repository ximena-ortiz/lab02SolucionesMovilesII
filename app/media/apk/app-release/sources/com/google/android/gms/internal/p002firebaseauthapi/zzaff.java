package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.tasks.OnFailureListener;
import h0.C0573a;
import y.V;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaff  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaff implements OnFailureListener {
    public zzaff(zzafd zzafdVar) {
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        C0573a c0573a;
        c0573a = zzafd.zza;
        c0573a.c(V.e("SmsRetrieverClient failed to start: ", exc.getMessage()), new Object[0]);
    }
}
