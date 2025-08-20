package U;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class c extends AbstractC0557a {
    public static final Parcelable.Creator<c> CREATOR = new C0867G(22);

    /* renamed from: a  reason: collision with root package name */
    public final int f1717a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f1718b;

    public c(int i3, ArrayList arrayList) {
        this.f1717a = i3;
        F.h(arrayList);
        this.f1718b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f1717a);
        AbstractC0822g.G(parcel, 2, this.f1718b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
