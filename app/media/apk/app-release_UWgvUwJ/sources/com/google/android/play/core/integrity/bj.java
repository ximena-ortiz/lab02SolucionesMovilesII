package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
/* loaded from: classes.dex */
final class bj extends y {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ bk f4301a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(bk bkVar, String str, long j3) {
        super(str, j3);
        this.f4301a = bkVar;
    }

    @Override // com.google.android.play.core.integrity.y
    public final Task b(Activity activity, Bundle bundle) {
        long j3;
        j3 = this.f4301a.f4303e;
        bundle.putLong("cloud.prj", j3);
        return this.f4301a.f4302c.c(activity, bundle);
    }
}
