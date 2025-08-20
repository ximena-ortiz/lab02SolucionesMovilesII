package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.x  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0792x extends AbstractC0557a {
    public static final Parcelable.Creator<C0792x> CREATOR = new d0.c(22);

    /* renamed from: a  reason: collision with root package name */
    public final String f5785a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5786b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5787c;
    public final C0778j d;

    /* renamed from: e  reason: collision with root package name */
    public final C0777i f5788e;

    /* renamed from: f  reason: collision with root package name */
    public final C0779k f5789f;

    /* renamed from: i  reason: collision with root package name */
    public final C0775g f5790i;

    /* renamed from: j  reason: collision with root package name */
    public final String f5791j;

    public C0792x(String str, String str2, byte[] bArr, C0778j c0778j, C0777i c0777i, C0779k c0779k, C0775g c0775g, String str3) {
        boolean z3 = true;
        if ((c0778j == null || c0777i != null || c0779k != null) && ((c0778j != null || c0777i == null || c0779k != null) && (c0778j != null || c0777i != null || c0779k == null))) {
            z3 = false;
        }
        com.google.android.gms.common.internal.F.c(z3);
        this.f5785a = str;
        this.f5786b = str2;
        this.f5787c = bArr;
        this.d = c0778j;
        this.f5788e = c0777i;
        this.f5789f = c0779k;
        this.f5790i = c0775g;
        this.f5791j = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0792x)) {
            return false;
        }
        C0792x c0792x = (C0792x) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5785a, c0792x.f5785a) || !com.google.android.gms.common.internal.F.k(this.f5786b, c0792x.f5786b) || !Arrays.equals(this.f5787c, c0792x.f5787c) || !com.google.android.gms.common.internal.F.k(this.d, c0792x.d) || !com.google.android.gms.common.internal.F.k(this.f5788e, c0792x.f5788e) || !com.google.android.gms.common.internal.F.k(this.f5789f, c0792x.f5789f) || !com.google.android.gms.common.internal.F.k(this.f5790i, c0792x.f5790i) || !com.google.android.gms.common.internal.F.k(this.f5791j, c0792x.f5791j)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5785a, this.f5786b, this.f5787c, this.f5788e, this.d, this.f5789f, this.f5790i, this.f5791j});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f5785a, false);
        AbstractC0822g.C(parcel, 2, this.f5786b, false);
        AbstractC0822g.t(parcel, 3, this.f5787c, false);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.B(parcel, 5, this.f5788e, i3, false);
        AbstractC0822g.B(parcel, 6, this.f5789f, i3, false);
        AbstractC0822g.B(parcel, 7, this.f5790i, i3, false);
        AbstractC0822g.C(parcel, 8, this.f5791j, false);
        AbstractC0822g.L(H2, parcel);
    }
}
