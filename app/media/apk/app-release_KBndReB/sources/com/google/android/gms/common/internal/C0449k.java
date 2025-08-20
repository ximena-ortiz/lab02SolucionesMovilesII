package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;
import e0.C0539c;
import f0.AbstractC0557a;
/* renamed from: com.google.android.gms.common.internal.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0449k extends AbstractC0557a {
    public static final Parcelable.Creator<C0449k> CREATOR = new Y.b(29);

    /* renamed from: q  reason: collision with root package name */
    public static final Scope[] f4123q = new Scope[0];

    /* renamed from: r  reason: collision with root package name */
    public static final C0539c[] f4124r = new C0539c[0];

    /* renamed from: a  reason: collision with root package name */
    public final int f4125a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4126b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4127c;
    public String d;

    /* renamed from: e  reason: collision with root package name */
    public IBinder f4128e;

    /* renamed from: f  reason: collision with root package name */
    public Scope[] f4129f;

    /* renamed from: i  reason: collision with root package name */
    public Bundle f4130i;

    /* renamed from: j  reason: collision with root package name */
    public Account f4131j;

    /* renamed from: k  reason: collision with root package name */
    public C0539c[] f4132k;

    /* renamed from: l  reason: collision with root package name */
    public C0539c[] f4133l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f4134m;

    /* renamed from: n  reason: collision with root package name */
    public final int f4135n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4136o;

    /* renamed from: p  reason: collision with root package name */
    public final String f4137p;

    public C0449k(int i3, int i4, int i5, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C0539c[] c0539cArr, C0539c[] c0539cArr2, boolean z3, int i6, boolean z4, String str2) {
        Account account2;
        IInterface zzaVar;
        Scope[] scopeArr2 = scopeArr == null ? f4123q : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        C0539c[] c0539cArr3 = f4124r;
        C0539c[] c0539cArr4 = c0539cArr == null ? c0539cArr3 : c0539cArr;
        c0539cArr3 = c0539cArr2 != null ? c0539cArr2 : c0539cArr3;
        this.f4125a = i3;
        this.f4126b = i4;
        this.f4127c = i5;
        if ("com.google.android.gms".equals(str)) {
            this.d = "com.google.android.gms";
        } else {
            this.d = str;
        }
        if (i3 < 2) {
            account2 = null;
            if (iBinder != null) {
                int i7 = AbstractBinderC0439a.f4106a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof InterfaceC0452n) {
                    zzaVar = (InterfaceC0452n) queryLocalInterface;
                } else {
                    zzaVar = new zza(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                }
                if (zzaVar != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            S s2 = (S) zzaVar;
                            Parcel zzB = s2.zzB(2, s2.zza());
                            Account account3 = (Account) zzc.zza(zzB, Account.CREATOR);
                            zzB.recycle();
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                            account2 = account3;
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
        } else {
            this.f4128e = iBinder;
            account2 = account;
        }
        this.f4131j = account2;
        this.f4129f = scopeArr2;
        this.f4130i = bundle2;
        this.f4132k = c0539cArr4;
        this.f4133l = c0539cArr3;
        this.f4134m = z3;
        this.f4135n = i6;
        this.f4136o = z4;
        this.f4137p = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        Y.b.a(this, parcel, i3);
    }
}
