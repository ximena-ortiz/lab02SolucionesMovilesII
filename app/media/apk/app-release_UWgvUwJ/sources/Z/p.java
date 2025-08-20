package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class p extends AbstractC0557a {
    public static final Parcelable.Creator<p> CREATOR = new Y.b(18);

    /* renamed from: a  reason: collision with root package name */
    public final String f2626a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2627b;

    public p(String str, String str2) {
        F.i(str, "Account identifier cannot be null");
        String trim = str.trim();
        F.f(trim, "Account identifier cannot be empty");
        this.f2626a = trim;
        F.e(str2);
        this.f2627b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (!F.k(this.f2626a, pVar.f2626a) || !F.k(this.f2627b, pVar.f2627b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2626a, this.f2627b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f2626a, false);
        AbstractC0822g.C(parcel, 2, this.f2627b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
