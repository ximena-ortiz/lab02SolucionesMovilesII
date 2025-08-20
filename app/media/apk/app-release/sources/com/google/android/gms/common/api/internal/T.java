package com.google.android.gms.common.api.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.AbstractC0444f;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.internal.base.zac;
import e0.C0537a;
import java.util.Set;
/* loaded from: classes.dex */
public final class T extends B0.c implements com.google.android.gms.common.api.m, com.google.android.gms.common.api.n {

    /* renamed from: i  reason: collision with root package name */
    public static final A0.b f3984i = A0.c.f4a;

    /* renamed from: a  reason: collision with root package name */
    public final Context f3985a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f3986b;

    /* renamed from: c  reason: collision with root package name */
    public final A0.b f3987c;
    public final Set d;

    /* renamed from: e  reason: collision with root package name */
    public final C0447i f3988e;

    /* renamed from: f  reason: collision with root package name */
    public B0.a f3989f;

    /* renamed from: h  reason: collision with root package name */
    public Y1.d0 f3990h;

    public T(Context context, Handler handler, C0447i c0447i) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f3985a = context;
        this.f3986b = handler;
        this.f3988e = c0447i;
        this.d = c0447i.f4112a;
        this.f3987c = f3984i;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0421h
    public final void a(int i3) {
        this.f3989f.disconnect();
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0421h
    public final void b() {
        GoogleSignInAccount googleSignInAccount;
        B0.a aVar = this.f3989f;
        aVar.getClass();
        try {
            aVar.f62b.getClass();
            Account account = new Account(AbstractC0444f.DEFAULT_ACCOUNT, "com.google");
            if (AbstractC0444f.DEFAULT_ACCOUNT.equals(account.name)) {
                googleSignInAccount = d0.b.a(aVar.getContext()).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = aVar.d;
            com.google.android.gms.common.internal.F.h(num);
            com.google.android.gms.common.internal.A a3 = new com.google.android.gms.common.internal.A(2, account, num.intValue(), googleSignInAccount);
            B0.d dVar = (B0.d) aVar.getService();
            B0.f fVar = new B0.f(1, a3);
            Parcel zaa = dVar.zaa();
            zac.zad(zaa, fVar);
            zac.zae(zaa, this);
            dVar.zac(12, zaa);
        } catch (RemoteException e3) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f3986b.post(new d0(3, this, new B0.g(1, new C0537a(8, null), null)));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e3);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.r
    public final void c(C0537a c0537a) {
        this.f3990h.f(c0537a);
    }
}
