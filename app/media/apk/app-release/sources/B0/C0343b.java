package b0;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: b0.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0343b extends AbstractC0557a {
    public static final Parcelable.Creator<C0343b> CREATOR = new Y.b(20);

    /* renamed from: a  reason: collision with root package name */
    public final int f3445a;

    /* renamed from: b  reason: collision with root package name */
    public final PendingIntent f3446b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3447c;
    public final byte[] d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3448e;

    /* renamed from: f  reason: collision with root package name */
    public final Bundle f3449f;

    public C0343b(int i3, int i4, PendingIntent pendingIntent, int i5, Bundle bundle, byte[] bArr) {
        this.f3448e = i3;
        this.f3445a = i4;
        this.f3447c = i5;
        this.f3449f = bundle;
        this.d = bArr;
        this.f3446b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f3445a);
        AbstractC0822g.B(parcel, 2, this.f3446b, i3, false);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f3447c);
        AbstractC0822g.s(parcel, 4, this.f3449f, false);
        AbstractC0822g.t(parcel, 5, this.d, false);
        AbstractC0822g.N(parcel, 1000, 4);
        parcel.writeInt(this.f3448e);
        AbstractC0822g.L(H2, parcel);
    }
}
