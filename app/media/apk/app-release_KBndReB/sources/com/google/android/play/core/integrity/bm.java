package com.google.android.play.core.integrity;

import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
abstract class bm extends C0.z {

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ bn f4305f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm(bn bnVar, TaskCompletionSource taskCompletionSource) {
        super(taskCompletionSource);
        this.f4305f = bnVar;
    }

    @Override // C0.z
    public final void a(Exception exc) {
        if (!(exc instanceof C0.e)) {
            super.a(exc);
        } else if (bn.k(this.f4305f)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}
