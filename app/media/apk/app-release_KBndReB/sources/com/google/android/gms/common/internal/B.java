package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.common.zza;
import e0.C0537a;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class B extends AbstractC0557a {
    public static final Parcelable.Creator<B> CREATOR = new Y.b(25);

    /* renamed from: a  reason: collision with root package name */
    public final int f4064a;

    /* renamed from: b  reason: collision with root package name */
    public final IBinder f4065b;

    /* renamed from: c  reason: collision with root package name */
    public final C0537a f4066c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f4067e;

    public B(int i3, IBinder iBinder, C0537a c0537a, boolean z3, boolean z4) {
        this.f4064a = i3;
        this.f4065b = iBinder;
        this.f4066c = c0537a;
        this.d = z3;
        this.f4067e = z4;
    }

    public final boolean equals(Object obj) {
        Object zzaVar;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b3 = (B) obj;
        if (this.f4066c.equals(b3.f4066c)) {
            Object obj2 = null;
            IBinder iBinder = this.f4065b;
            if (iBinder == null) {
                zzaVar = null;
            } else {
                int i3 = AbstractBinderC0439a.f4106a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof InterfaceC0452n) {
                    zzaVar = (InterfaceC0452n) queryLocalInterface;
                } else {
                    zzaVar = new zza(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                }
            }
            IBinder iBinder2 = b3.f4065b;
            if (iBinder2 != null) {
                int i4 = AbstractBinderC0439a.f4106a;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface2 instanceof InterfaceC0452n) {
                    obj2 = (InterfaceC0452n) queryLocalInterface2;
                } else {
                    obj2 = new zza(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor");
                }
            }
            if (F.k(zzaVar, obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4064a);
        AbstractC0822g.w(parcel, 2, this.f4065b);
        AbstractC0822g.B(parcel, 3, this.f4066c, i3, false);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f4067e ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
