package X;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.auth.zzbz;
import j0.AbstractC0586b;
import j0.C0585a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class b extends zzbz {
    public static final Parcelable.Creator<b> CREATOR = new C0867G(23);

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap f2212f;

    /* renamed from: a  reason: collision with root package name */
    public final HashSet f2213a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2214b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f2215c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public d f2216e;

    static {
        HashMap hashMap = new HashMap();
        f2212f = hashMap;
        hashMap.put("authenticatorData", new C0585a(11, true, 11, true, "authenticatorData", 2, e.class));
        hashMap.put("progress", new C0585a(11, false, 11, false, "progress", 4, d.class));
    }

    public b(HashSet hashSet, int i3, ArrayList arrayList, int i4, d dVar) {
        this.f2213a = hashSet;
        this.f2214b = i3;
        this.f2215c = arrayList;
        this.d = i4;
        this.f2216e = dVar;
    }

    @Override // j0.AbstractC0586b
    public final void addConcreteTypeArrayInternal(C0585a c0585a, String str, ArrayList arrayList) {
        int i3 = c0585a.f5274i;
        if (i3 == 2) {
            this.f2215c = arrayList;
            this.f2213a.add(Integer.valueOf(i3));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known ConcreteTypeArray type. Found %s", Integer.valueOf(i3), arrayList.getClass().getCanonicalName()));
    }

    @Override // j0.AbstractC0586b
    public final void addConcreteTypeInternal(C0585a c0585a, String str, AbstractC0586b abstractC0586b) {
        int i3 = c0585a.f5274i;
        if (i3 == 4) {
            this.f2216e = (d) abstractC0586b;
            this.f2213a.add(Integer.valueOf(i3));
            return;
        }
        throw new IllegalArgumentException(String.format("Field with id=%d is not a known custom type. Found %s", Integer.valueOf(i3), abstractC0586b.getClass().getCanonicalName()));
    }

    @Override // j0.AbstractC0586b
    public final /* synthetic */ Map getFieldMappings() {
        return f2212f;
    }

    @Override // j0.AbstractC0586b
    public final Object getFieldValue(C0585a c0585a) {
        int i3 = c0585a.f5274i;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 4) {
                    return this.f2216e;
                }
                throw new IllegalStateException("Unknown SafeParcelable id=" + c0585a.f5274i);
            }
            return this.f2215c;
        }
        return Integer.valueOf(this.f2214b);
    }

    @Override // j0.AbstractC0586b
    public final boolean isFieldSet(C0585a c0585a) {
        return this.f2213a.contains(Integer.valueOf(c0585a.f5274i));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        HashSet hashSet = this.f2213a;
        if (hashSet.contains(1)) {
            AbstractC0822g.N(parcel, 1, 4);
            parcel.writeInt(this.f2214b);
        }
        if (hashSet.contains(2)) {
            AbstractC0822g.G(parcel, 2, this.f2215c, true);
        }
        if (hashSet.contains(3)) {
            AbstractC0822g.N(parcel, 3, 4);
            parcel.writeInt(this.d);
        }
        if (hashSet.contains(4)) {
            AbstractC0822g.B(parcel, 4, this.f2216e, i3, true);
        }
        AbstractC0822g.L(H2, parcel);
    }
}
