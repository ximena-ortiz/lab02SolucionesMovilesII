package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.S  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0758S extends AbstractC0557a {
    public static final Parcelable.Creator<C0758S> CREATOR = new d0.c(19);

    /* renamed from: a  reason: collision with root package name */
    public final String f5727a;

    public C0758S(String str) {
        com.google.android.gms.common.internal.F.h(str);
        this.f5727a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0758S)) {
            return false;
        }
        return this.f5727a.equals(((C0758S) obj).f5727a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5727a});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 1, this.f5727a, false);
        AbstractC0822g.L(H2, parcel);
    }
}
