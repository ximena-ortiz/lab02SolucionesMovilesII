package i0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.HashMap;
import w0.AbstractC0822g;
/* renamed from: i0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0578a extends AbstractC0557a {
    public static final Parcelable.Creator<C0578a> CREATOR = new d0.c(7);

    /* renamed from: a  reason: collision with root package name */
    public final int f4938a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f4939b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final SparseArray f4940c = new SparseArray();

    public C0578a(int i3, ArrayList arrayList) {
        this.f4938a = i3;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            c cVar = (c) arrayList.get(i4);
            String str = cVar.f4944b;
            int i5 = cVar.f4945c;
            this.f4939b.put(str, Integer.valueOf(i5));
            this.f4940c.put(i5, str);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4938a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f4939b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new c(str, ((Integer) hashMap.get(str)).intValue()));
        }
        AbstractC0822g.G(parcel, 2, arrayList, false);
        AbstractC0822g.L(H2, parcel);
    }
}
