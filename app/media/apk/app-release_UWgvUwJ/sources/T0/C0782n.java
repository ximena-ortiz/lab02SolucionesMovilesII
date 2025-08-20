package t0;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0782n extends AbstractC0784p {
    public static final Parcelable.Creator<C0782n> CREATOR = new C0760U(16);

    /* renamed from: a  reason: collision with root package name */
    public final C0793y f5772a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f5773b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5774c;

    public C0782n(C0793y c0793y, Uri uri, byte[] bArr) {
        boolean z3;
        boolean z4;
        com.google.android.gms.common.internal.F.h(c0793y);
        this.f5772a = c0793y;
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
        this.f5773b = uri;
        if (bArr != null && bArr.length != 32) {
            z5 = false;
        }
        com.google.android.gms.common.internal.F.a("clientDataHash must be 32 bytes long", z5);
        this.f5774c = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0782n)) {
            return false;
        }
        C0782n c0782n = (C0782n) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5772a, c0782n.f5772a) || !com.google.android.gms.common.internal.F.k(this.f5773b, c0782n.f5773b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5772a, this.f5773b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f5772a, i3, false);
        AbstractC0822g.B(parcel, 3, this.f5773b, i3, false);
        AbstractC0822g.t(parcel, 4, this.f5774c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
