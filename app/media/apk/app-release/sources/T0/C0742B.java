package t0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.B  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0742B extends AbstractC0780l {
    public static final Parcelable.Creator<C0742B> CREATOR = new d0.c(25);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f5695a;

    /* renamed from: b  reason: collision with root package name */
    public final Double f5696b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5697c;
    public final ArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public final Integer f5698e;

    /* renamed from: f  reason: collision with root package name */
    public final C0752L f5699f;

    /* renamed from: i  reason: collision with root package name */
    public final EnumC0762W f5700i;

    /* renamed from: j  reason: collision with root package name */
    public final C0774f f5701j;

    /* renamed from: k  reason: collision with root package name */
    public final Long f5702k;

    public C0742B(byte[] bArr, Double d, String str, ArrayList arrayList, Integer num, C0752L c0752l, String str2, C0774f c0774f, Long l3) {
        com.google.android.gms.common.internal.F.h(bArr);
        this.f5695a = bArr;
        this.f5696b = d;
        com.google.android.gms.common.internal.F.h(str);
        this.f5697c = str;
        this.d = arrayList;
        this.f5698e = num;
        this.f5699f = c0752l;
        this.f5702k = l3;
        if (str2 != null) {
            try {
                this.f5700i = EnumC0762W.a(str2);
            } catch (C0761V e3) {
                throw new IllegalArgumentException(e3);
            }
        } else {
            this.f5700i = null;
        }
        this.f5701j = c0774f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0742B)) {
            return false;
        }
        C0742B c0742b = (C0742B) obj;
        if (Arrays.equals(this.f5695a, c0742b.f5695a) && com.google.android.gms.common.internal.F.k(this.f5696b, c0742b.f5696b) && com.google.android.gms.common.internal.F.k(this.f5697c, c0742b.f5697c)) {
            ArrayList arrayList = this.d;
            ArrayList arrayList2 = c0742b.d;
            if (((arrayList == null && arrayList2 == null) || (arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList))) && com.google.android.gms.common.internal.F.k(this.f5698e, c0742b.f5698e) && com.google.android.gms.common.internal.F.k(this.f5699f, c0742b.f5699f) && com.google.android.gms.common.internal.F.k(this.f5700i, c0742b.f5700i) && com.google.android.gms.common.internal.F.k(this.f5701j, c0742b.f5701j) && com.google.android.gms.common.internal.F.k(this.f5702k, c0742b.f5702k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5695a)), this.f5696b, this.f5697c, this.d, this.f5698e, this.f5699f, this.f5700i, this.f5701j, this.f5702k});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str;
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.t(parcel, 2, this.f5695a, false);
        AbstractC0822g.u(parcel, 3, this.f5696b);
        AbstractC0822g.C(parcel, 4, this.f5697c, false);
        AbstractC0822g.G(parcel, 5, this.d, false);
        AbstractC0822g.z(parcel, 6, this.f5698e);
        AbstractC0822g.B(parcel, 7, this.f5699f, i3, false);
        EnumC0762W enumC0762W = this.f5700i;
        if (enumC0762W == null) {
            str = null;
        } else {
            str = enumC0762W.f5731a;
        }
        AbstractC0822g.C(parcel, 8, str, false);
        AbstractC0822g.B(parcel, 9, this.f5701j, i3, false);
        AbstractC0822g.A(parcel, 10, this.f5702k);
        AbstractC0822g.L(H2, parcel);
    }
}
