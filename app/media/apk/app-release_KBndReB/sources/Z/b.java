package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class b extends AbstractC0557a {
    public static final Parcelable.Creator<b> CREATOR = new Y.b(9);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2588a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2589b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2590c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final String f2591e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f2592f;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f2593i;

    public b(boolean z3, String str, String str2, boolean z4, String str3, ArrayList arrayList, boolean z5) {
        boolean z6 = true;
        if (z4 && z5) {
            z6 = false;
        }
        F.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z6);
        this.f2588a = z3;
        if (z3) {
            F.i(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.f2589b = str;
        this.f2590c = str2;
        this.d = z4;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f2592f = arrayList2;
        this.f2591e = str3;
        this.f2593i = z5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f2588a != bVar.f2588a || !F.k(this.f2589b, bVar.f2589b) || !F.k(this.f2590c, bVar.f2590c) || this.d != bVar.d || !F.k(this.f2591e, bVar.f2591e) || !F.k(this.f2592f, bVar.f2592f) || this.f2593i != bVar.f2593i) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.f2588a);
        Boolean valueOf2 = Boolean.valueOf(this.d);
        Boolean valueOf3 = Boolean.valueOf(this.f2593i);
        return Arrays.hashCode(new Object[]{valueOf, this.f2589b, this.f2590c, valueOf2, this.f2591e, this.f2592f, valueOf3});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2588a ? 1 : 0);
        AbstractC0822g.C(parcel, 2, this.f2589b, false);
        AbstractC0822g.C(parcel, 3, this.f2590c, false);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.C(parcel, 5, this.f2591e, false);
        AbstractC0822g.E(parcel, 6, this.f2592f);
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(this.f2593i ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
