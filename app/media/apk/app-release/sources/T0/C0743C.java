package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.C  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0743C extends AbstractC0557a {
    public static final Parcelable.Creator<C0743C> CREATOR = new d0.c(26);

    /* renamed from: a  reason: collision with root package name */
    public final String f5703a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5704b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5705c;

    public C0743C(String str, String str2, String str3) {
        com.google.android.gms.common.internal.F.h(str);
        this.f5703a = str;
        com.google.android.gms.common.internal.F.h(str2);
        this.f5704b = str2;
        this.f5705c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0743C)) {
            return false;
        }
        C0743C c0743c = (C0743C) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5703a, c0743c.f5703a) || !com.google.android.gms.common.internal.F.k(this.f5704b, c0743c.f5704b) || !com.google.android.gms.common.internal.F.k(this.f5705c, c0743c.f5705c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5703a, this.f5704b, this.f5705c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.C(parcel, 2, this.f5703a, false);
        AbstractC0822g.C(parcel, 3, this.f5704b, false);
        AbstractC0822g.C(parcel, 4, this.f5705c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
