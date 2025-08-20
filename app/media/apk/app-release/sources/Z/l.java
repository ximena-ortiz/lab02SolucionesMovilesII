package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class l extends AbstractC0557a {
    public static final Parcelable.Creator<l> CREATOR = new Y.b(15);

    /* renamed from: a  reason: collision with root package name */
    public final p f2614a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2615b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2616c;

    public l(p pVar, String str, int i3) {
        F.h(pVar);
        this.f2614a = pVar;
        this.f2615b = str;
        this.f2616c = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!F.k(this.f2614a, lVar.f2614a) || !F.k(this.f2615b, lVar.f2615b) || this.f2616c != lVar.f2616c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2614a, this.f2615b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f2614a, i3, false);
        AbstractC0822g.C(parcel, 2, this.f2615b, false);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f2616c);
        AbstractC0822g.L(H2, parcel);
    }
}
