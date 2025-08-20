package u0;

import W0.z;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import t0.C0760U;
import w0.AbstractC0822g;
/* renamed from: u0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0798c extends AbstractC0557a {
    public static final Parcelable.Creator<C0798c> CREATOR = new C0760U(25);

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0796a f5813a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5814b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5815c;

    static {
        new C0798c("unavailable");
        new C0798c("unused");
    }

    public C0798c(String str) {
        this.f5814b = str;
        this.f5813a = EnumC0796a.STRING;
        this.f5815c = null;
    }

    public static EnumC0796a h(int i3) {
        EnumC0796a[] values;
        for (EnumC0796a enumC0796a : EnumC0796a.values()) {
            if (i3 == enumC0796a.f5812a) {
                return enumC0796a;
            }
        }
        throw new Exception(z.e("ChannelIdValueType ", i3, " not supported"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0798c)) {
            return false;
        }
        C0798c c0798c = (C0798c) obj;
        EnumC0796a enumC0796a = c0798c.f5813a;
        EnumC0796a enumC0796a2 = this.f5813a;
        if (!enumC0796a2.equals(enumC0796a)) {
            return false;
        }
        int ordinal = enumC0796a2.ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                return false;
            }
            return this.f5815c.equals(c0798c.f5815c);
        }
        return this.f5814b.equals(c0798c.f5814b);
    }

    public final int hashCode() {
        int i3;
        int hashCode;
        EnumC0796a enumC0796a = this.f5813a;
        int hashCode2 = enumC0796a.hashCode() + 31;
        int ordinal = enumC0796a.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                return hashCode2;
            }
            i3 = hashCode2 * 31;
            hashCode = this.f5815c.hashCode();
        } else {
            i3 = hashCode2 * 31;
            hashCode = this.f5814b.hashCode();
        }
        return hashCode + i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = this.f5813a.f5812a;
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(i4);
        AbstractC0822g.C(parcel, 3, this.f5814b, false);
        AbstractC0822g.C(parcel, 4, this.f5815c, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0798c(String str, int i3, String str2) {
        try {
            this.f5813a = h(i3);
            this.f5814b = str;
            this.f5815c = str2;
        } catch (C0797b e3) {
            throw new IllegalArgumentException(e3);
        }
    }
}
