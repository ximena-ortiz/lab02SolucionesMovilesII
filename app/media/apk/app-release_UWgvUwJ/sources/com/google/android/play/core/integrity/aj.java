package com.google.android.play.core.integrity;

import C0.AbstractC0035a;
import C0.C;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
final class aj {

    /* renamed from: a  reason: collision with root package name */
    final C0.d f4250a;

    /* renamed from: b  reason: collision with root package name */
    private final C0.y f4251b;

    /* renamed from: c  reason: collision with root package name */
    private final String f4252c;
    private final at d;

    /* renamed from: e  reason: collision with root package name */
    private final k f4253e;

    public aj(Context context, C0.y yVar, at atVar, k kVar) {
        this.f4252c = context.getPackageName();
        this.f4251b = yVar;
        this.d = atVar;
        this.f4253e = kVar;
        C0.y yVar2 = C0.f.f224a;
        try {
            if (context.getPackageManager().getApplicationInfo("com.android.vending", 0).enabled) {
                if (C0.f.a(context.getPackageManager().getPackageInfo("com.android.vending", 64).signatures)) {
                    this.f4250a = new C0.d(context, yVar, "IntegrityService", ak.f4254a, new C() { // from class: com.google.android.play.core.integrity.ae
                        @Override // C0.C
                        public final Object a(IBinder iBinder) {
                            int i3 = C0.s.f232h;
                            if (iBinder == null) {
                                return null;
                            }
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
                            if (queryLocalInterface instanceof C0.t) {
                                return (C0.t) queryLocalInterface;
                            }
                            return new AbstractC0035a(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
                        }
                    });
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Object[] objArr = new Object[0];
        yVar.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", C0.y.c(yVar.f233a, "Phonesky is not installed.", objArr));
        }
        this.f4250a = null;
    }

    public static Bundle a(aj ajVar, byte[] bArr, Long l3, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", ajVar.f4252c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l3 != null) {
            bundle.putLong("cloud.prj", l3.longValue());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0.l(3, System.currentTimeMillis()));
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC0644a.a(arrayList)));
        return bundle;
    }

    public final Task b(Activity activity, Bundle bundle) {
        if (this.f4250a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        int i3 = bundle.getInt("dialog.intent.type");
        this.f4251b.b("requestAndShowDialog(%s, %s)", this.f4252c, Integer.valueOf(i3));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f4250a.c(new ag(this, taskCompletionSource, bundle, activity, taskCompletionSource, i3), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    public final Task c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f4250a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        try {
            byte[] decode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long cloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            if (integrityTokenRequest instanceof ao) {
                ao aoVar = (ao) integrityTokenRequest;
            }
            this.f4251b.b("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f4250a.c(new af(this, taskCompletionSource, decode, cloudProjectNumber, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e3) {
            return Tasks.forException(new IntegrityServiceException(-13, e3));
        }
    }
}
