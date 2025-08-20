package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class bg extends bm {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f4291a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ long f4292b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ long f4293c;
    final /* synthetic */ TaskCompletionSource d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ bn f4294e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(bn bnVar, TaskCompletionSource taskCompletionSource, int i3, String str, long j3, long j4, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f4294e = bnVar;
        this.f4291a = str;
        this.f4292b = j3;
        this.f4293c = j4;
        this.d = taskCompletionSource2;
    }

    @Override // C0.z
    public final void b() {
        C0.y yVar;
        if (!bn.k(this.f4294e)) {
            try {
                bn bnVar = this.f4294e;
                Bundle a3 = bn.a(bnVar, this.f4291a, this.f4292b, this.f4293c, 0);
                bk bkVar = new bk(this.f4294e, this.d, this.f4292b);
                C0.m mVar = (C0.m) ((C0.o) bnVar.f4306a.f223n);
                mVar.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(mVar.f205b);
                int i3 = C0.k.f228a;
                obtain.writeInt(1);
                a3.writeToParcel(obtain, 0);
                obtain.writeStrongBinder(bkVar);
                mVar.a(3, obtain);
                return;
            } catch (RemoteException e3) {
                bn bnVar2 = this.f4294e;
                String str = this.f4291a;
                yVar = bnVar2.f4307b;
                yVar.a(e3, "requestExpressIntegrityToken(%s, %s)", str, Long.valueOf(this.f4292b));
                this.d.trySetException(new StandardIntegrityException(-100, e3));
                return;
            }
        }
        a(new StandardIntegrityException(-2, null));
    }
}
