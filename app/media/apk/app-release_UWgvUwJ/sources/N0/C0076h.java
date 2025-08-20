package N0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import w0.AbstractC0822g;
/* renamed from: N0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0076h extends AbstractC0557a {
    public static final Parcelable.Creator<C0076h> CREATOR = new C0070b(3);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f1157a;

    /* renamed from: b  reason: collision with root package name */
    public final C0077i f1158b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1159c;
    public final M0.K d;

    /* renamed from: e  reason: collision with root package name */
    public final C0073e f1160e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f1161f;

    public C0076h(ArrayList arrayList, C0077i c0077i, String str, M0.K k3, C0073e c0073e, ArrayList arrayList2) {
        com.google.android.gms.common.internal.F.h(arrayList);
        this.f1157a = arrayList;
        com.google.android.gms.common.internal.F.h(c0077i);
        this.f1158b = c0077i;
        com.google.android.gms.common.internal.F.e(str);
        this.f1159c = str;
        this.d = k3;
        this.f1160e = c0073e;
        com.google.android.gms.common.internal.F.h(arrayList2);
        this.f1161f = arrayList2;
    }

    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        for (M0.z zVar : this.f1157a) {
            arrayList.add(zVar);
        }
        for (M0.C c3 : this.f1161f) {
            arrayList.add(c3);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f1157a, false);
        AbstractC0822g.B(parcel, 2, this.f1158b, i3, false);
        AbstractC0822g.C(parcel, 3, this.f1159c, false);
        AbstractC0822g.B(parcel, 4, this.d, i3, false);
        AbstractC0822g.B(parcel, 5, this.f1160e, i3, false);
        AbstractC0822g.G(parcel, 6, this.f1161f, false);
        AbstractC0822g.L(H2, parcel);
    }
}
