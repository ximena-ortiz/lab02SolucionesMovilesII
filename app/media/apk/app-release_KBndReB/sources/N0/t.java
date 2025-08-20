package N0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.List;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class t extends AbstractC0557a {
    public static final Parcelable.Creator<t> CREATOR = new C0070b(5);

    /* renamed from: a  reason: collision with root package name */
    public final List f1186a;

    /* renamed from: b  reason: collision with root package name */
    public final List f1187b;

    public t(ArrayList arrayList, ArrayList arrayList2) {
        this.f1186a = arrayList == null ? new ArrayList() : arrayList;
        this.f1187b = arrayList2 == null ? new ArrayList() : arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f1186a, false);
        AbstractC0822g.G(parcel, 2, this.f1187b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
