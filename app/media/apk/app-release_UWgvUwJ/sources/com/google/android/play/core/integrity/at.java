package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class at {

    /* renamed from: a  reason: collision with root package name */
    private final C0.i f4271a;

    /* renamed from: b  reason: collision with root package name */
    private final C0.i f4272b;

    public at(C0.i iVar, C0.i iVar2) {
        this.f4271a = iVar;
        this.f4272b = iVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, C0.d dVar) {
        Object a3 = this.f4271a.a();
        a3.getClass();
        k kVar = (k) this.f4272b.a();
        kVar.getClass();
        activity.getClass();
        dVar.getClass();
        return new as((Context) a3, kVar, activity, taskCompletionSource, dVar);
    }
}
