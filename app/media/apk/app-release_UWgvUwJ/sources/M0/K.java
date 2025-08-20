package M0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzaic;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class K extends AbstractC0054d {
    public static final Parcelable.Creator<K> CREATOR = new C0867G(17);

    /* renamed from: a  reason: collision with root package name */
    public final String f964a;

    /* renamed from: b  reason: collision with root package name */
    public final String f965b;

    /* renamed from: c  reason: collision with root package name */
    public final String f966c;
    public final zzaic d;

    /* renamed from: e  reason: collision with root package name */
    public final String f967e;

    /* renamed from: f  reason: collision with root package name */
    public final String f968f;

    /* renamed from: i  reason: collision with root package name */
    public final String f969i;

    public K(String str, String str2, String str3, zzaic zzaicVar, String str4, String str5, String str6) {
        this.f964a = zzae.zzb(str);
        this.f965b = str2;
        this.f966c = str3;
        this.d = zzaicVar;
        this.f967e = str4;
        this.f968f = str5;
        this.f969i = str6;
    }

    public static K k(zzaic zzaicVar) {
        com.google.android.gms.common.internal.F.i(zzaicVar, "Must specify a non-null webSignInCredential");
        return new K(null, null, null, zzaicVar, null, null, null);
    }

    @Override // M0.AbstractC0054d
    public final String h() {
        return this.f964a;
    }

    @Override // M0.AbstractC0054d
    public final String i() {
        return this.f964a;
    }

    @Override // M0.AbstractC0054d
    public final AbstractC0054d j() {
        return new K(this.f964a, this.f965b, this.f966c, this.d, this.f967e, this.f968f, this.f969i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f964a, false);
        AbstractC0822g.C(parcel, 2, this.f965b, false);
        AbstractC0822g.C(parcel, 3, this.f966c, false);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.C(parcel, 5, this.f967e, false);
        AbstractC0822g.C(parcel, 6, this.f968f, false);
        AbstractC0822g.C(parcel, 7, this.f969i, false);
        AbstractC0822g.L(H2, parcel);
    }
}
