package j0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import w0.AbstractC0822g;
/* renamed from: j0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0592h extends AbstractC0557a {
    public static final Parcelable.Creator<C0592h> CREATOR = new d0.c(10);

    /* renamed from: a  reason: collision with root package name */
    public final int f5291a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f5292b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5293c;

    public C0592h(int i3, String str, ArrayList arrayList) {
        this.f5291a = i3;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            C0590f c0590f = (C0590f) arrayList.get(i4);
            String str2 = c0590f.f5286b;
            HashMap hashMap2 = new HashMap();
            ArrayList arrayList2 = c0590f.f5287c;
            F.h(arrayList2);
            int size2 = arrayList2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                C0591g c0591g = (C0591g) arrayList2.get(i5);
                hashMap2.put(c0591g.f5289b, c0591g.f5290c);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f5292b = hashMap;
        F.h(str);
        this.f5293c = str;
        for (String str3 : hashMap.keySet()) {
            Map map = (Map) hashMap.get(str3);
            for (String str4 : map.keySet()) {
                ((C0585a) map.get(str4)).f5277l = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        HashMap hashMap = this.f5292b;
        for (String str : hashMap.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) hashMap.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5291a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f5292b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new C0590f((Map) hashMap.get(str), str));
        }
        AbstractC0822g.G(parcel, 2, arrayList, false);
        AbstractC0822g.C(parcel, 3, this.f5293c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
