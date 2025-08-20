package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0775g extends AbstractC0557a {
    public static final Parcelable.Creator<C0775g> CREATOR = new C0760U(7);

    /* renamed from: a  reason: collision with root package name */
    public final C0754N f5755a;

    /* renamed from: b  reason: collision with root package name */
    public final C0763X f5756b;

    /* renamed from: c  reason: collision with root package name */
    public final C0776h f5757c;
    public final C0764Y d;

    public C0775g(C0754N c0754n, C0763X c0763x, C0776h c0776h, C0764Y c0764y) {
        this.f5755a = c0754n;
        this.f5756b = c0763x;
        this.f5757c = c0776h;
        this.d = c0764y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0775g)) {
            return false;
        }
        C0775g c0775g = (C0775g) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5755a, c0775g.f5755a) || !com.google.android.gms.common.internal.F.k(this.f5756b, c0775g.f5756b) || !com.google.android.gms.common.internal.F.k(this.f5757c, c0775g.f5757c) || !com.google.android.gms.common.internal.F.k(this.d, c0775g.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5755a, this.f5756b, this.f5757c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f5755a, i3, false);
        AbstractC0822g.B(parcel, 2, this.f5756b, i3, false);
        AbstractC0822g.B(parcel, 3, this.f5757c, i3, false);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
