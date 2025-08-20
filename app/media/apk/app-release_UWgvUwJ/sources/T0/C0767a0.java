package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import w0.AbstractC0822g;
/* renamed from: t0.a0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0767a0 extends AbstractC0557a {
    public static final Parcelable.Creator<C0767a0> CREATOR = new C0760U(20);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5739a;

    public C0767a0(ArrayList arrayList) {
        com.google.android.gms.common.internal.F.h(arrayList);
        this.f5739a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0767a0)) {
            return false;
        }
        C0767a0 c0767a0 = (C0767a0) obj;
        ArrayList arrayList = c0767a0.f5739a;
        ArrayList arrayList2 = this.f5739a;
        if (!arrayList2.containsAll(arrayList) || !c0767a0.f5739a.containsAll(arrayList2)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.f5739a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.G(parcel, 1, this.f5739a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
