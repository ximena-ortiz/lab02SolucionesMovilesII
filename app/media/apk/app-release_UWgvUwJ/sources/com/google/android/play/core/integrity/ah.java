package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
/* loaded from: classes.dex */
final class ah extends y {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ ai f4246a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(ai aiVar, String str, long j3) {
        super(str, j3);
        this.f4246a = aiVar;
    }

    @Override // com.google.android.play.core.integrity.y
    public final Task b(Activity activity, Bundle bundle) {
        return this.f4246a.f4247a.b(activity, bundle);
    }
}
