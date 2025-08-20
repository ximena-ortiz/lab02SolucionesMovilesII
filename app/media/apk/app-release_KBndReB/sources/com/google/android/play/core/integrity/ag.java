package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ag extends C0.z {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Bundle f4242a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Activity f4243b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f4244c;
    final /* synthetic */ int d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ aj f4245e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(aj ajVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i3) {
        super(taskCompletionSource);
        this.f4245e = ajVar;
        this.f4242a = bundle;
        this.f4243b = activity;
        this.f4244c = taskCompletionSource2;
        this.d = i3;
    }

    @Override // C0.z
    public final void b() {
        C0.y yVar;
        at atVar;
        try {
            aj ajVar = this.f4245e;
            Bundle bundle = this.f4242a;
            atVar = ajVar.d;
            as a3 = atVar.a(this.f4243b, this.f4244c, ajVar.f4250a);
            C0.r rVar = (C0.r) ((C0.t) ajVar.f4250a.f223n);
            rVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(rVar.f205b);
            int i3 = C0.k.f228a;
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(a3);
            rVar.a(3, obtain);
        } catch (RemoteException e3) {
            aj ajVar2 = this.f4245e;
            int i4 = this.d;
            yVar = ajVar2.f4251b;
            yVar.a(e3, "requestAndShowDialog(%s)", Integer.valueOf(i4));
            this.f4244c.trySetException(new IntegrityServiceException(-100, e3));
        }
    }
}
