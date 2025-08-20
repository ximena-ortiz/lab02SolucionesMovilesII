package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class bh extends bm {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Bundle f4295a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Activity f4296b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f4297c;
    final /* synthetic */ int d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ bn f4298e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bn bnVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i3) {
        super(bnVar, taskCompletionSource);
        this.f4298e = bnVar;
        this.f4295a = bundle;
        this.f4296b = activity;
        this.f4297c = taskCompletionSource2;
        this.d = i3;
    }

    @Override // C0.z
    public final void b() {
        C0.y yVar;
        at atVar;
        if (bn.k(this.f4298e)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f4298e;
            C0.d dVar = bnVar.f4306a;
            Bundle bundle = this.f4295a;
            atVar = bnVar.f4309e;
            as a3 = atVar.a(this.f4296b, this.f4297c, dVar);
            C0.m mVar = (C0.m) ((C0.o) dVar.f223n);
            mVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(mVar.f205b);
            int i3 = C0.k.f228a;
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(a3);
            mVar.a(6, obtain);
        } catch (RemoteException e3) {
            bn bnVar2 = this.f4298e;
            int i4 = this.d;
            yVar = bnVar2.f4307b;
            yVar.a(e3, "requestAndShowDialog(%s)", Integer.valueOf(i4));
            this.f4297c.trySetException(new StandardIntegrityException(-100, e3));
        }
    }
}
