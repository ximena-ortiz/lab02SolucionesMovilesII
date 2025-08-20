package j0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Map;
import w0.AbstractC0822g;
/* renamed from: j0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0590f extends AbstractC0557a {
    public static final Parcelable.Creator<C0590f> CREATOR = new d0.c(11);

    /* renamed from: a  reason: collision with root package name */
    public final int f5285a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5286b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5287c;

    public C0590f(int i3, String str, ArrayList arrayList) {
        this.f5285a = i3;
        this.f5286b = str;
        this.f5287c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5285a);
        AbstractC0822g.C(parcel, 2, this.f5286b, false);
        AbstractC0822g.G(parcel, 3, this.f5287c, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0590f(Map map, String str) {
        ArrayList arrayList;
        this.f5285a = 1;
        this.f5286b = str;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList2.add(new C0591g((C0585a) map.get(str2), str2));
            }
            arrayList = arrayList2;
        }
        this.f5287c = arrayList;
    }
}
