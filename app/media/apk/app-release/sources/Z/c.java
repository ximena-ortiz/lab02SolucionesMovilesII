package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class c extends AbstractC0557a {
    public static final Parcelable.Creator<c> CREATOR = new Y.b(10);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2594a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2595b;

    public c(String str, boolean z3) {
        if (z3) {
            F.h(str);
        }
        this.f2594a = z3;
        this.f2595b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f2594a == cVar.f2594a && F.k(this.f2595b, cVar.f2595b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f2594a), this.f2595b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2594a ? 1 : 0);
        AbstractC0822g.C(parcel, 2, this.f2595b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
