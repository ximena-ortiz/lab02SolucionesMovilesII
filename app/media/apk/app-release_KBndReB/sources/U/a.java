package U;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
import y0.C0867G;
/* loaded from: classes.dex */
public final class a extends AbstractC0557a {
    public static final Parcelable.Creator<a> CREATOR = new C0867G(20);

    /* renamed from: a  reason: collision with root package name */
    public final int f1709a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1710b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1711c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1712e;

    /* renamed from: f  reason: collision with root package name */
    public final String f1713f;

    public a(int i3, long j3, String str, int i4, int i5, String str2) {
        this.f1709a = i3;
        this.f1710b = j3;
        F.h(str);
        this.f1711c = str;
        this.d = i4;
        this.f1712e = i5;
        this.f1713f = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        a aVar = (a) obj;
        if (this.f1709a != aVar.f1709a || this.f1710b != aVar.f1710b || !F.k(this.f1711c, aVar.f1711c) || this.d != aVar.d || this.f1712e != aVar.f1712e || !F.k(this.f1713f, aVar.f1713f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1709a), Long.valueOf(this.f1710b), this.f1711c, Integer.valueOf(this.d), Integer.valueOf(this.f1712e), this.f1713f});
    }

    public final String toString() {
        String str;
        int i3 = this.d;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        str = "UNKNOWN";
                    } else {
                        str = "RENAMED_TO";
                    }
                } else {
                    str = "RENAMED_FROM";
                }
            } else {
                str = "REMOVED";
            }
        } else {
            str = "ADDED";
        }
        return "AccountChangeEvent {accountName = " + this.f1711c + ", changeType = " + str + ", changeData = " + this.f1713f + ", eventIndex = " + this.f1712e + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f1709a);
        AbstractC0822g.N(parcel, 2, 8);
        parcel.writeLong(this.f1710b);
        AbstractC0822g.C(parcel, 3, this.f1711c, false);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f1712e);
        AbstractC0822g.C(parcel, 6, this.f1713f, false);
        AbstractC0822g.L(H2, parcel);
    }
}
