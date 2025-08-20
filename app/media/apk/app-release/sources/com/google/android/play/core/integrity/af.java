package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class af extends C0.z {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ byte[] f4238a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Long f4239b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f4240c;
    final /* synthetic */ IntegrityTokenRequest d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ aj f4241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(aj ajVar, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l3, Parcelable parcelable, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f4241e = ajVar;
        this.f4238a = bArr;
        this.f4239b = l3;
        this.f4240c = taskCompletionSource2;
        this.d = integrityTokenRequest;
    }

    @Override // C0.z
    public final void a(Exception exc) {
        if (exc instanceof C0.e) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // C0.z
    public final void b() {
        C0.y yVar;
        try {
            aj ajVar = this.f4241e;
            Bundle a3 = aj.a(ajVar, this.f4238a, this.f4239b, null);
            ai aiVar = new ai(this.f4241e, this.f4240c);
            C0.r rVar = (C0.r) ((C0.t) ajVar.f4250a.f223n);
            rVar.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(rVar.f205b);
            int i3 = C0.k.f228a;
            obtain.writeInt(1);
            a3.writeToParcel(obtain, 0);
            obtain.writeStrongBinder(aiVar);
            rVar.a(2, obtain);
        } catch (RemoteException e3) {
            aj ajVar2 = this.f4241e;
            IntegrityTokenRequest integrityTokenRequest = this.d;
            yVar = ajVar2.f4251b;
            yVar.a(e3, "requestIntegrityToken(%s)", integrityTokenRequest);
            this.f4240c.trySetException(new IntegrityServiceException(-100, e3));
        }
    }
}
