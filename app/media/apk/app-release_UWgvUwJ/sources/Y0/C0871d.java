package y0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: y0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0871d extends AbstractC0557a {
    public static final Parcelable.Creator<C0871d> CREATOR = new u0.i(29);

    /* renamed from: a  reason: collision with root package name */
    public final int f6207a;

    /* renamed from: b  reason: collision with root package name */
    public final C0869b f6208b;

    /* renamed from: c  reason: collision with root package name */
    public final Float f6209c;

    public C0871d(int i3, C0869b c0869b, Float f3) {
        boolean z3;
        boolean z4 = true;
        if (f3 != null && f3.floatValue() > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i3 == 3) {
            z4 = (c0869b == null || !z3) ? false : z4;
            i3 = 3;
        }
        com.google.android.gms.common.internal.F.a("Invalid Cap: type=" + i3 + " bitmapDescriptor=" + c0869b + " bitmapRefWidth=" + f3, z4);
        this.f6207a = i3;
        this.f6208b = c0869b;
        this.f6209c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0871d)) {
            return false;
        }
        C0871d c0871d = (C0871d) obj;
        if (this.f6207a == c0871d.f6207a && com.google.android.gms.common.internal.F.k(this.f6208b, c0871d.f6208b) && com.google.android.gms.common.internal.F.k(this.f6209c, c0871d.f6209c)) {
            return true;
        }
        return false;
    }

    public final C0871d h() {
        boolean z3;
        boolean z4 = false;
        int i3 = this.f6207a;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        Log.w("d", "Unknown Cap type: " + i3);
                        return this;
                    }
                    C0869b c0869b = this.f6208b;
                    if (c0869b != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    com.google.android.gms.common.internal.F.j("bitmapDescriptor must not be null", z3);
                    Float f3 = this.f6209c;
                    if (f3 != null) {
                        z4 = true;
                    }
                    com.google.android.gms.common.internal.F.j("bitmapRefWidth must not be null", z4);
                    return new C0874g(c0869b, f3.floatValue());
                }
                return new C0870c(1);
            }
            return new C0870c(2);
        }
        return new C0870c(0);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6207a), this.f6208b, this.f6209c});
    }

    public String toString() {
        return "[Cap: type=" + this.f6207a + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        IBinder asBinder;
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f6207a);
        C0869b c0869b = this.f6208b;
        if (c0869b == null) {
            asBinder = null;
        } else {
            asBinder = c0869b.f6206a.asBinder();
        }
        AbstractC0822g.w(parcel, 3, asBinder);
        AbstractC0822g.v(parcel, 4, this.f6209c);
        AbstractC0822g.L(H2, parcel);
    }
}
