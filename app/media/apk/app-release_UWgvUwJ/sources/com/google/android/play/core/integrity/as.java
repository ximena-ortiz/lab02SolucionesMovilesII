package com.google.android.play.core.integrity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
/* loaded from: classes.dex */
final class as extends C0.w {

    /* renamed from: a  reason: collision with root package name */
    final TaskCompletionSource f4266a;

    /* renamed from: b  reason: collision with root package name */
    final C0.d f4267b;

    /* renamed from: c  reason: collision with root package name */
    private final C0.y f4268c;
    private final String d;

    /* renamed from: e  reason: collision with root package name */
    private final k f4269e;

    /* renamed from: f  reason: collision with root package name */
    private final Activity f4270f;

    public as(Context context, k kVar, Activity activity, TaskCompletionSource taskCompletionSource, C0.d dVar) {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
        this.f4268c = new C0.y("RequestDialogCallbackImpl");
        this.d = context.getPackageName();
        this.f4269e = kVar;
        this.f4266a = taskCompletionSource;
        this.f4270f = activity;
        this.f4267b = dVar;
    }

    @Override // C0.x
    public final void b(Bundle bundle) {
        this.f4267b.d(this.f4266a);
        this.f4268c.b("onRequestDialog(%s)", this.d);
        com.google.android.gms.common.api.j a3 = this.f4269e.a(bundle);
        if (a3 != null) {
            this.f4266a.trySetException(a3);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("dialog.intent");
        if (pendingIntent == null) {
            C0.y yVar = this.f4268c;
            Object[] objArr = {this.d};
            yVar.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", C0.y.c(yVar.f233a, "onRequestDialog(%s): got null dialog intent", objArr));
            }
            this.f4266a.trySetResult(0);
            return;
        }
        Intent intent = new Intent(this.f4270f, PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", pendingIntent);
        intent.setFlags(536870912);
        intent.putExtra("result_receiver", new ar(this, this.f4267b.a()));
        C0.y yVar2 = this.f4268c;
        Object[] objArr2 = new Object[0];
        yVar2.getClass();
        if (Log.isLoggable("PlayCore", 3)) {
            Log.d("PlayCore", C0.y.c(yVar2.f233a, "Starting dialog intent...", objArr2));
        }
        this.f4270f.startActivityForResult(intent, 0);
    }
}
