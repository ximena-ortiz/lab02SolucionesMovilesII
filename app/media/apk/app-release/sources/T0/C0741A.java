package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.A  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0741A extends AbstractC0557a {
    public static final Parcelable.Creator<C0741A> CREATOR = new d0.c(24);

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0745E f5693a;

    /* renamed from: b  reason: collision with root package name */
    public final C0786r f5694b;

    public C0741A(String str, int i3) {
        com.google.android.gms.common.internal.F.h(str);
        try {
            this.f5693a = EnumC0745E.a(str);
            try {
                this.f5694b = C0786r.a(i3);
            } catch (C0785q e3) {
                throw new IllegalArgumentException(e3);
            }
        } catch (C0744D e4) {
            throw new IllegalArgumentException(e4);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0741A)) {
            return false;
        }
        C0741A c0741a = (C0741A) obj;
        if (!this.f5693a.equals(c0741a.f5693a) || !this.f5694b.equals(c0741a.f5694b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5693a, this.f5694b});
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Enum, t0.a] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        this.f5693a.getClass();
        AbstractC0822g.C(parcel, 2, "public-key", false);
        AbstractC0822g.z(parcel, 3, Integer.valueOf(this.f5694b.f5778a.a()));
        AbstractC0822g.L(H2, parcel);
    }
}
