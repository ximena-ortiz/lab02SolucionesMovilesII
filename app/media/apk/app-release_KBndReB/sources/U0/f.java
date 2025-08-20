package u0;

import W0.z;
import android.os.Parcel;
import android.os.Parcelable;
import t0.C0760U;
/* loaded from: classes.dex */
public enum f implements Parcelable {
    UNKNOWN("UNKNOWN"),
    /* JADX INFO: Fake field, exist only in values array */
    V1("U2F_V1"),
    /* JADX INFO: Fake field, exist only in values array */
    V2("U2F_V2");
    
    public static final Parcelable.Creator<f> CREATOR = new C0760U(27);

    /* renamed from: a  reason: collision with root package name */
    public final String f5821a;

    f(String str) {
        this.f5821a = str;
    }

    public static f a(String str) {
        f[] values;
        if (str == null) {
            return UNKNOWN;
        }
        for (f fVar : values()) {
            if (str.equals(fVar.f5821a)) {
                return fVar;
            }
        }
        throw new Exception(z.l("Protocol version ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5821a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f5821a);
    }
}
