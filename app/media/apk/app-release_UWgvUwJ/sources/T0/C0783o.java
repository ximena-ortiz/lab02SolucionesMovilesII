package t0;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0783o extends AbstractC0784p {
    public static final Parcelable.Creator<C0783o> CREATOR = new C0760U(17);

    /* renamed from: a  reason: collision with root package name */
    public final C0742B f5775a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f5776b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5777c;

    public C0783o(C0742B c0742b, Uri uri, byte[] bArr) {
        boolean z3;
        boolean z4;
        com.google.android.gms.common.internal.F.h(c0742b);
        this.f5775a = c0742b;
        com.google.android.gms.common.internal.F.h(uri);
        boolean z5 = true;
        if (uri.getScheme() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        com.google.android.gms.common.internal.F.a("origin scheme must be non-empty", z3);
        if (uri.getAuthority() != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        com.google.android.gms.common.internal.F.a("origin authority must be non-empty", z4);
        this.f5776b = uri;
        if (bArr != null && bArr.length != 32) {
            z5 = false;
        }
        com.google.android.gms.common.internal.F.a("clientDataHash must be 32 bytes long", z5);
        this.f5777c = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0783o)) {
            return false;
        }
        C0783o c0783o = (C0783o) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5775a, c0783o.f5775a) || !com.google.android.gms.common.internal.F.k(this.f5776b, c0783o.f5776b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5775a, this.f5776b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f5775a, i3, false);
        AbstractC0822g.B(parcel, 3, this.f5776b, i3, false);
        AbstractC0822g.t(parcel, 4, this.f5777c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
