package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0781m extends AbstractC0557a {
    public static final Parcelable.Creator<C0781m> CREATOR = new C0760U(15);

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0770c f5769a;

    /* renamed from: b  reason: collision with root package name */
    public final Boolean f5770b;

    /* renamed from: c  reason: collision with root package name */
    public final EnumC0762W f5771c;
    public final EnumC0749I d;

    public C0781m(String str, Boolean bool, String str2, String str3) {
        EnumC0770c a3;
        EnumC0762W a4;
        EnumC0749I enumC0749I = null;
        if (str == null) {
            a3 = null;
        } else {
            try {
                a3 = EnumC0770c.a(str);
            } catch (C0748H | C0761V | C0768b e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        this.f5769a = a3;
        this.f5770b = bool;
        if (str2 == null) {
            a4 = null;
        } else {
            a4 = EnumC0762W.a(str2);
        }
        this.f5771c = a4;
        if (str3 != null) {
            enumC0749I = EnumC0749I.a(str3);
        }
        this.d = enumC0749I;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0781m)) {
            return false;
        }
        C0781m c0781m = (C0781m) obj;
        if (!com.google.android.gms.common.internal.F.k(this.f5769a, c0781m.f5769a) || !com.google.android.gms.common.internal.F.k(this.f5770b, c0781m.f5770b) || !com.google.android.gms.common.internal.F.k(this.f5771c, c0781m.f5771c) || !com.google.android.gms.common.internal.F.k(h(), c0781m.h())) {
            return false;
        }
        return true;
    }

    public final EnumC0749I h() {
        EnumC0749I enumC0749I = this.d;
        if (enumC0749I == null) {
            Boolean bool = this.f5770b;
            if (bool == null || !bool.booleanValue()) {
                return null;
            }
            return EnumC0749I.RESIDENT_KEY_REQUIRED;
        }
        return enumC0749I;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5769a, this.f5770b, this.f5771c, h()});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str;
        String str2;
        int H2 = AbstractC0822g.H(20293, parcel);
        String str3 = null;
        EnumC0770c enumC0770c = this.f5769a;
        if (enumC0770c == null) {
            str = null;
        } else {
            str = enumC0770c.f5742a;
        }
        AbstractC0822g.C(parcel, 2, str, false);
        Boolean bool = this.f5770b;
        if (bool != null) {
            AbstractC0822g.N(parcel, 3, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        EnumC0762W enumC0762W = this.f5771c;
        if (enumC0762W == null) {
            str2 = null;
        } else {
            str2 = enumC0762W.f5731a;
        }
        AbstractC0822g.C(parcel, 4, str2, false);
        if (h() != null) {
            str3 = h().f5715a;
        }
        AbstractC0822g.C(parcel, 5, str3, false);
        AbstractC0822g.L(H2, parcel);
    }
}
