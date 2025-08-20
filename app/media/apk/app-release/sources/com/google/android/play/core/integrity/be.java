package com.google.android.play.core.integrity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class be extends C0.z {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Context f4286a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ bn f4287b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(bn bnVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f4287b = bnVar;
        this.f4286a = context;
    }

    @Override // C0.z
    public final void b() {
        TaskCompletionSource taskCompletionSource;
        int i3;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        Context context = this.f4286a;
        taskCompletionSource = this.f4287b.d;
        C0.y yVar = C0.f.f224a;
        try {
            packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            applicationInfo = packageInfo.applicationInfo;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (applicationInfo != null && applicationInfo.enabled && C0.f.a(packageInfo.signatures)) {
            i3 = packageInfo.versionCode;
            taskCompletionSource.trySetResult(Integer.valueOf(i3));
        }
        i3 = 0;
        taskCompletionSource.trySetResult(Integer.valueOf(i3));
    }
}
