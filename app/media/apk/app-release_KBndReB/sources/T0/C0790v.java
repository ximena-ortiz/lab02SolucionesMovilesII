package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0790v extends AbstractC0557a {
    public static final Parcelable.Creator<C0790v> CREATOR = new C0760U(23);

    /* renamed from: a  reason: collision with root package name */
    public final String f5783a;

    public C0790v(String str) {
        com.google.android.gms.common.internal.F.h(str);
        this.f5783a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0790v)) {
            return false;
        }
        return this.f5783a.equals(((C0790v) obj).f5783a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5783a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.f5783a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
