package v0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Collections;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class l extends AbstractC0557a {
    public static final Parcelable.Creator<l> CREATOR = new u0.i(16);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5876a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5877b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5878c;

    public l(ArrayList arrayList, boolean z3, boolean z4) {
        this.f5876a = arrayList;
        this.f5877b = z3;
        this.f5878c = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, Collections.unmodifiableList(this.f5876a), false);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5877b ? 1 : 0);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f5878c ? 1 : 0);
        AbstractC0822g.L(H2, parcel);
    }
}
