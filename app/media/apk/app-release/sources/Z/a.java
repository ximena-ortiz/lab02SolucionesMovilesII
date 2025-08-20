package Z;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class a extends AbstractC0557a {
    public static final Parcelable.Creator<a> CREATOR = new Y.b(4);

    /* renamed from: a  reason: collision with root package name */
    public final String f2583a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2584b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2585c;
    public final ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public final GoogleSignInAccount f2586e;

    /* renamed from: f  reason: collision with root package name */
    public final PendingIntent f2587f;

    public a(String str, String str2, String str3, ArrayList arrayList, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f2583a = str;
        this.f2584b = str2;
        this.f2585c = str3;
        F.h(arrayList);
        this.d = arrayList;
        this.f2587f = pendingIntent;
        this.f2586e = googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!F.k(this.f2583a, aVar.f2583a) || !F.k(this.f2584b, aVar.f2584b) || !F.k(this.f2585c, aVar.f2585c) || !F.k(this.d, aVar.d) || !F.k(this.f2587f, aVar.f2587f) || !F.k(this.f2586e, aVar.f2586e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2583a, this.f2584b, this.f2585c, this.d, this.f2587f, this.f2586e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f2583a, false);
        AbstractC0822g.C(parcel, 2, this.f2584b, false);
        AbstractC0822g.C(parcel, 3, this.f2585c, false);
        AbstractC0822g.E(parcel, 4, this.d);
        AbstractC0822g.B(parcel, 5, this.f2586e, i3, false);
        AbstractC0822g.B(parcel, 6, this.f2587f, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
