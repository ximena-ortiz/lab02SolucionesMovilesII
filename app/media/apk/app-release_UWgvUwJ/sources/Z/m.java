package Z;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class m extends AbstractC0557a {
    public static final Parcelable.Creator<m> CREATOR = new Y.b(16);

    /* renamed from: a  reason: collision with root package name */
    public final PendingIntent f2617a;

    public m(PendingIntent pendingIntent) {
        F.h(pendingIntent);
        this.f2617a = pendingIntent;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        return F.k(this.f2617a, ((m) obj).f2617a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2617a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f2617a, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
