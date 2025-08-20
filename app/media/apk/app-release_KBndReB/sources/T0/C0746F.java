package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.F  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0746F extends AbstractC0557a {
    public static final Parcelable.Creator<C0746F> CREATOR = new d0.c(28);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f5707a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5708b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5709c;
    public final String d;

    public C0746F(byte[] bArr, String str, String str2, String str3) {
        com.google.android.gms.common.internal.F.h(bArr);
        this.f5707a = bArr;
        com.google.android.gms.common.internal.F.h(str);
        this.f5708b = str;
        this.f5709c = str2;
        com.google.android.gms.common.internal.F.h(str3);
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0746F)) {
            return false;
        }
        C0746F c0746f = (C0746F) obj;
        if (!Arrays.equals(this.f5707a, c0746f.f5707a) || !com.google.android.gms.common.internal.F.k(this.f5708b, c0746f.f5708b) || !com.google.android.gms.common.internal.F.k(this.f5709c, c0746f.f5709c) || !com.google.android.gms.common.internal.F.k(this.d, c0746f.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5707a, this.f5708b, this.f5709c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.t(parcel, 2, this.f5707a, false);
        AbstractC0822g.C(parcel, 3, this.f5708b, false);
        AbstractC0822g.C(parcel, 4, this.f5709c, false);
        AbstractC0822g.C(parcel, 5, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
