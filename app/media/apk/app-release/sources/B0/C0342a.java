package b0;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: b0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0342a extends AbstractC0557a {
    public static final Parcelable.Creator<C0342a> CREATOR = new Y.b(19);

    /* renamed from: a  reason: collision with root package name */
    public final String f3440a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3441b;

    /* renamed from: c  reason: collision with root package name */
    public final long f3442c;
    public final byte[] d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3443e;

    /* renamed from: f  reason: collision with root package name */
    public final Bundle f3444f;

    public C0342a(int i3, String str, int i4, long j3, byte[] bArr, Bundle bundle) {
        this.f3443e = i3;
        this.f3440a = str;
        this.f3441b = i4;
        this.f3442c = j3;
        this.d = bArr;
        this.f3444f = bundle;
    }

    public final String toString() {
        return "ProxyRequest[ url: " + this.f3440a + ", method: " + this.f3441b + " ]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f3440a, false);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f3441b);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(this.f3442c);
        AbstractC0822g.t(parcel, 4, this.d, false);
        AbstractC0822g.s(parcel, 5, this.f3444f, false);
        AbstractC0822g.N(parcel, 1000, 4);
        parcel.writeInt(this.f3443e);
        AbstractC0822g.L(H2, parcel);
    }
}
