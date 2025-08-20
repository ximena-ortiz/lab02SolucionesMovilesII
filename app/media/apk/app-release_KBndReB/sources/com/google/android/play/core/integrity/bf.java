package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class bf extends bm {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ long f4288a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f4289b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ bn f4290c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(bn bnVar, TaskCompletionSource taskCompletionSource, int i3, long j3, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f4290c = bnVar;
        this.f4288a = j3;
        this.f4289b = taskCompletionSource2;
    }

    @Override // C0.z
    public final void b() {
        C0.y yVar;
        if (!bn.k(this.f4290c)) {
            try {
                bn bnVar = this.f4290c;
                Bundle b3 = bn.b(bnVar, this.f4288a, 0);
                bl blVar = new bl(this.f4290c, this.f4289b);
                C0.m mVar = (C0.m) ((C0.o) bnVar.f4306a.f223n);
                mVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(mVar.f205b);
                int i3 = C0.k.f228a;
                obtain.writeInt(1);
                b3.writeToParcel(obtain, 0);
                obtain.writeStrongBinder(blVar);
                mVar.a(2, obtain);
                return;
            } catch (RemoteException e3) {
                bn bnVar2 = this.f4290c;
                long j3 = this.f4288a;
                yVar = bnVar2.f4307b;
                yVar.a(e3, "warmUpIntegrityToken(%s)", Long.valueOf(j3));
                this.f4289b.trySetException(new StandardIntegrityException(-100, e3));
                return;
            }
        }
        a(new StandardIntegrityException(-2, null));
    }
}
