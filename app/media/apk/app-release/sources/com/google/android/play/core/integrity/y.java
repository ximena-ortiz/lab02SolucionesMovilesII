package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
/* loaded from: classes.dex */
abstract class y {

    /* renamed from: b  reason: collision with root package name */
    private final String f4347b;

    /* renamed from: c  reason: collision with root package name */
    private final long f4348c;

    /* renamed from: e  reason: collision with root package name */
    private boolean f4349e;

    /* renamed from: a  reason: collision with root package name */
    private final C0.y f4346a = new C0.y("IntegrityDialogWrapper");
    private final Object d = new Object();

    public y(String str, long j3) {
        this.f4347b = str;
        this.f4348c = j3;
    }

    public final Task a(Activity activity, int i3) {
        synchronized (this.d) {
            try {
                if (this.f4349e) {
                    return Tasks.forResult(0);
                }
                this.f4349e = true;
                C0.y yVar = this.f4346a;
                Object[] objArr = {Integer.valueOf(i3)};
                yVar.getClass();
                if (Log.isLoggable("PlayCore", 3)) {
                    Log.d("PlayCore", C0.y.c(yVar.f233a, "checkAndShowDialog(%s)", objArr));
                }
                Bundle bundle = new Bundle();
                bundle.putInt("dialog.intent.type", i3);
                bundle.putString("package.name", this.f4347b);
                bundle.putInt("playcore.integrity.version.major", 1);
                bundle.putInt("playcore.integrity.version.minor", 3);
                bundle.putInt("playcore.integrity.version.patch", 0);
                bundle.putLong("request.token.sid", this.f4348c);
                return b(activity, bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Task b(Activity activity, Bundle bundle);
}
