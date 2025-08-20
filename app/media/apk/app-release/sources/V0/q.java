package v0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class q extends AbstractC0557a {
    public static final Parcelable.Creator<q> CREATOR = new u0.i(4);

    /* renamed from: a  reason: collision with root package name */
    public final int f5888a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5889b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5890c;
    public final long d;

    public q(int i3, int i4, long j3, long j4) {
        this.f5888a = i3;
        this.f5889b = i4;
        this.f5890c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f5888a == qVar.f5888a && this.f5889b == qVar.f5889b && this.f5890c == qVar.f5890c && this.d == qVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5889b), Integer.valueOf(this.f5888a), Long.valueOf(this.d), Long.valueOf(this.f5890c)});
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f5888a + " Cell status: " + this.f5889b + " elapsed time NS: " + this.d + " system time ms: " + this.f5890c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5888a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5889b);
        AbstractC0822g.N(parcel, 3, 8);
        parcel.writeLong(this.f5890c);
        AbstractC0822g.N(parcel, 4, 8);
        parcel.writeLong(this.d);
        AbstractC0822g.L(H2, parcel);
    }
}
