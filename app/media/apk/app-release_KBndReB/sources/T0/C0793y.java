package t0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.y  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0793y extends AbstractC0780l {
    public static final Parcelable.Creator<C0793y> CREATOR = new d0.c(21);

    /* renamed from: a  reason: collision with root package name */
    public final C0743C f5792a;

    /* renamed from: b  reason: collision with root package name */
    public final C0746F f5793b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5794c;
    public final ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public final Double f5795e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f5796f;

    /* renamed from: i  reason: collision with root package name */
    public final C0781m f5797i;

    /* renamed from: j  reason: collision with root package name */
    public final Integer f5798j;

    /* renamed from: k  reason: collision with root package name */
    public final C0752L f5799k;

    /* renamed from: l  reason: collision with root package name */
    public final EnumC0773e f5800l;

    /* renamed from: m  reason: collision with root package name */
    public final C0774f f5801m;

    public C0793y(C0743C c0743c, C0746F c0746f, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, C0781m c0781m, Integer num, C0752L c0752l, String str, C0774f c0774f) {
        com.google.android.gms.common.internal.F.h(c0743c);
        this.f5792a = c0743c;
        com.google.android.gms.common.internal.F.h(c0746f);
        this.f5793b = c0746f;
        com.google.android.gms.common.internal.F.h(bArr);
        this.f5794c = bArr;
        com.google.android.gms.common.internal.F.h(arrayList);
        this.d = arrayList;
        this.f5795e = d;
        this.f5796f = arrayList2;
        this.f5797i = c0781m;
        this.f5798j = num;
        this.f5799k = c0752l;
        if (str != null) {
            try {
                this.f5800l = EnumC0773e.a(str);
            } catch (C0772d e3) {
                throw new IllegalArgumentException(e3);
            }
        } else {
            this.f5800l = null;
        }
        this.f5801m = c0774f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0793y)) {
            return false;
        }
        C0793y c0793y = (C0793y) obj;
        if (com.google.android.gms.common.internal.F.k(this.f5792a, c0793y.f5792a) && com.google.android.gms.common.internal.F.k(this.f5793b, c0793y.f5793b) && Arrays.equals(this.f5794c, c0793y.f5794c) && com.google.android.gms.common.internal.F.k(this.f5795e, c0793y.f5795e)) {
            ArrayList arrayList = this.d;
            ArrayList arrayList2 = c0793y.d;
            if (arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList)) {
                ArrayList arrayList3 = this.f5796f;
                ArrayList arrayList4 = c0793y.f5796f;
                if (((arrayList3 == null && arrayList4 == null) || (arrayList3 != null && arrayList4 != null && arrayList3.containsAll(arrayList4) && arrayList4.containsAll(arrayList3))) && com.google.android.gms.common.internal.F.k(this.f5797i, c0793y.f5797i) && com.google.android.gms.common.internal.F.k(this.f5798j, c0793y.f5798j) && com.google.android.gms.common.internal.F.k(this.f5799k, c0793y.f5799k) && com.google.android.gms.common.internal.F.k(this.f5800l, c0793y.f5800l) && com.google.android.gms.common.internal.F.k(this.f5801m, c0793y.f5801m)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5792a, this.f5793b, Integer.valueOf(Arrays.hashCode(this.f5794c)), this.d, this.f5795e, this.f5796f, this.f5797i, this.f5798j, this.f5799k, this.f5800l, this.f5801m});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str;
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.B(parcel, 2, this.f5792a, i3, false);
        AbstractC0822g.B(parcel, 3, this.f5793b, i3, false);
        AbstractC0822g.t(parcel, 4, this.f5794c, false);
        AbstractC0822g.G(parcel, 5, this.d, false);
        AbstractC0822g.u(parcel, 6, this.f5795e);
        AbstractC0822g.G(parcel, 7, this.f5796f, false);
        AbstractC0822g.B(parcel, 8, this.f5797i, i3, false);
        AbstractC0822g.z(parcel, 9, this.f5798j);
        AbstractC0822g.B(parcel, 10, this.f5799k, i3, false);
        EnumC0773e enumC0773e = this.f5800l;
        if (enumC0773e == null) {
            str = null;
        } else {
            str = enumC0773e.f5745a;
        }
        AbstractC0822g.C(parcel, 11, str, false);
        AbstractC0822g.B(parcel, 12, this.f5801m, i3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
