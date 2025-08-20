package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class j extends AbstractC0557a {
    public static final Parcelable.Creator<j> CREATOR = new Y.b(8);

    /* renamed from: a  reason: collision with root package name */
    public final String f2608a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2609b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2610c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2611e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2612f;

    public j(String str, String str2, String str3, String str4, boolean z3, int i3) {
        F.h(str);
        this.f2608a = str;
        this.f2609b = str2;
        this.f2610c = str3;
        this.d = str4;
        this.f2611e = z3;
        this.f2612f = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (!F.k(this.f2608a, jVar.f2608a) || !F.k(this.d, jVar.d) || !F.k(this.f2609b, jVar.f2609b) || !F.k(Boolean.valueOf(this.f2611e), Boolean.valueOf(jVar.f2611e)) || this.f2612f != jVar.f2612f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2608a, this.f2609b, this.d, Boolean.valueOf(this.f2611e), Integer.valueOf(this.f2612f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f2608a, false);
        AbstractC0822g.C(parcel, 2, this.f2609b, false);
        AbstractC0822g.C(parcel, 3, this.f2610c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f2611e ? 1 : 0);
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(this.f2612f);
        AbstractC0822g.L(H2, parcel);
    }
}
