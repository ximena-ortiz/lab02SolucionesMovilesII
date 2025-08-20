package Z;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class g extends AbstractC0557a {
    public static final Parcelable.Creator<g> CREATOR = new Y.b(6);

    /* renamed from: a  reason: collision with root package name */
    public final PendingIntent f2606a;

    public g(PendingIntent pendingIntent) {
        F.h(pendingIntent);
        this.f2606a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 1, this.f2606a, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
