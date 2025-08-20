package y0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* renamed from: y0.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0880m extends AbstractC0557a {
    public static final Parcelable.Creator<C0880m> CREATOR = new C0866F(5);

    /* renamed from: a  reason: collision with root package name */
    public final String f6236a;

    public C0880m(String str) {
        com.google.android.gms.common.internal.F.i(str, "json must not be null");
        this.f6236a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.f6236a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
