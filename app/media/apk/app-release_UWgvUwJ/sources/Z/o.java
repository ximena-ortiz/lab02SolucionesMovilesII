package Z;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import t0.C0792x;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class o extends AbstractC0557a {
    public static final Parcelable.Creator<o> CREATOR = new Y.b(17);

    /* renamed from: a  reason: collision with root package name */
    public final String f2618a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2619b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2620c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final Uri f2621e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2622f;

    /* renamed from: i  reason: collision with root package name */
    public final String f2623i;

    /* renamed from: j  reason: collision with root package name */
    public final String f2624j;

    /* renamed from: k  reason: collision with root package name */
    public final C0792x f2625k;

    public o(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, C0792x c0792x) {
        F.e(str);
        this.f2618a = str;
        this.f2619b = str2;
        this.f2620c = str3;
        this.d = str4;
        this.f2621e = uri;
        this.f2622f = str5;
        this.f2623i = str6;
        this.f2624j = str7;
        this.f2625k = c0792x;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!F.k(this.f2618a, oVar.f2618a) || !F.k(this.f2619b, oVar.f2619b) || !F.k(this.f2620c, oVar.f2620c) || !F.k(this.d, oVar.d) || !F.k(this.f2621e, oVar.f2621e) || !F.k(this.f2622f, oVar.f2622f) || !F.k(this.f2623i, oVar.f2623i) || !F.k(this.f2624j, oVar.f2624j) || !F.k(this.f2625k, oVar.f2625k)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2618a, this.f2619b, this.f2620c, this.d, this.f2621e, this.f2622f, this.f2623i, this.f2624j, this.f2625k});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f2618a, false);
        AbstractC0822g.C(parcel, 2, this.f2619b, false);
        AbstractC0822g.C(parcel, 3, this.f2620c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.B(parcel, 5, this.f2621e, i3, false);
        AbstractC0822g.C(parcel, 6, this.f2622f, false);
        AbstractC0822g.C(parcel, 7, this.f2623i, false);
        AbstractC0822g.C(parcel, 8, this.f2624j, false);
        AbstractC0822g.B(parcel, 9, this.f2625k, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
