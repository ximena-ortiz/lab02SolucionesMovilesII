package v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class r extends AbstractC0557a {
    public static final Parcelable.Creator<r> CREATOR = new u0.i(6);

    /* renamed from: a  reason: collision with root package name */
    public final int f5891a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5892b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5893c;
    public final int d;

    public r(int i3, int i4, int i5, int i6) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (i3 >= 0 && i3 <= 23) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.j("Start hour must be in range [0, 23].", z3);
        if (i4 >= 0 && i4 <= 59) {
            z4 = true;
        } else {
            z4 = false;
        }
        F.j("Start minute must be in range [0, 59].", z4);
        if (i5 >= 0 && i5 <= 23) {
            z5 = true;
        } else {
            z5 = false;
        }
        F.j("End hour must be in range [0, 23].", z5);
        if (i6 >= 0 && i6 <= 59) {
            z6 = true;
        } else {
            z6 = false;
        }
        F.j("End minute must be in range [0, 59].", z6);
        F.j("Parameters can't be all 0.", ((i3 + i4) + i5) + i6 > 0);
        this.f5891a = i3;
        this.f5892b = i4;
        this.f5893c = i5;
        this.d = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f5891a == rVar.f5891a && this.f5892b == rVar.f5892b && this.f5893c == rVar.f5893c && this.d == rVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5891a), Integer.valueOf(this.f5892b), Integer.valueOf(this.f5893c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        return "UserPreferredSleepWindow [startHour=" + this.f5891a + ", startMinute=" + this.f5892b + ", endHour=" + this.f5893c + ", endMinute=" + this.d + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        F.h(parcel);
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5891a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f5892b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(this.f5893c);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d);
        AbstractC0822g.L(H2, parcel);
    }
}
