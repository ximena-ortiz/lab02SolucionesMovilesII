package com.google.android.play.core.integrity;

import C0.AbstractC0035a;
import C0.C;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
final class bn {

    /* renamed from: a  reason: collision with root package name */
    final C0.d f4306a;

    /* renamed from: b  reason: collision with root package name */
    private final C0.y f4307b;

    /* renamed from: c  reason: collision with root package name */
    private final String f4308c;
    private final TaskCompletionSource d;

    /* renamed from: e  reason: collision with root package name */
    private final at f4309e;

    /* renamed from: f  reason: collision with root package name */
    private final k f4310f;

    public bn(Context context, C0.y yVar, at atVar, k kVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d = taskCompletionSource;
        this.f4308c = context.getPackageName();
        this.f4307b = yVar;
        this.f4309e = atVar;
        this.f4310f = kVar;
        C0.d dVar = new C0.d(context, yVar, "ExpressIntegrityService", bo.f4311a, new C() { // from class: com.google.android.play.core.integrity.bd
            @Override // C0.C
            public final Object a(IBinder iBinder) {
                int i3 = C0.n.f231h;
                if (iBinder == null) {
                    return null;
                }
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
                if (queryLocalInterface instanceof C0.o) {
                    return (C0.o) queryLocalInterface;
                }
                return new AbstractC0035a(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
            }
        });
        this.f4306a = dVar;
        dVar.a().post(new be(this, taskCompletionSource, context));
    }

    public static Bundle a(bn bnVar, String str, long j3, long j4, int i3) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bnVar.f4308c);
        bundle.putLong("cloud.prj", j3);
        bundle.putString("nonce", str);
        bundle.putLong("warm.up.sid", j4);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0.l(5, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC0644a.a(arrayList)));
        return bundle;
    }

    public static Bundle b(bn bnVar, long j3, int i3) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", bnVar.f4308c);
        bundle.putLong("cloud.prj", j3);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0.l(4, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC0644a.a(arrayList)));
        return bundle;
    }

    public static /* bridge */ /* synthetic */ boolean k(bn bnVar) {
        if (bnVar.d.getTask().isSuccessful() && ((Integer) bnVar.d.getTask().getResult()).intValue() == 0) {
            return true;
        }
        return false;
    }

    public final Task c(Activity activity, Bundle bundle) {
        int i3 = bundle.getInt("dialog.intent.type");
        this.f4307b.b("requestAndShowDialog(%s)", Integer.valueOf(i3));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f4306a.c(new bh(this, taskCompletionSource, bundle, activity, taskCompletionSource, i3), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task d(String str, long j3, long j4, int i3) {
        this.f4307b.b("requestExpressIntegrityToken(%s)", Long.valueOf(j4));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f4306a.c(new bg(this, taskCompletionSource, 0, str, j3, j4, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task e(long j3, int i3) {
        this.f4307b.b("warmUpIntegrityToken(%s)", Long.valueOf(j3));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f4306a.c(new bf(this, taskCompletionSource, 0, j3, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
