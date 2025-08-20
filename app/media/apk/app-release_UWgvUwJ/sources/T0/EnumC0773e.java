package t0;

import android.os.Parcel;
import android.os.Parcelable;
/* renamed from: t0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0773e implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    NONE("none"),
    /* JADX INFO: Fake field, exist only in values array */
    INDIRECT("indirect"),
    /* JADX INFO: Fake field, exist only in values array */
    DIRECT("direct");
    
    public static final Parcelable.Creator<EnumC0773e> CREATOR = new C0760U(5);

    /* renamed from: a  reason: collision with root package name */
    public final String f5745a;

    EnumC0773e(String str) {
        this.f5745a = str;
    }

    public static EnumC0773e a(String str) {
        EnumC0773e[] values;
        for (EnumC0773e enumC0773e : values()) {
            if (str.equals(enumC0773e.f5745a)) {
                return enumC0773e;
            }
        }
        throw new Exception(W0.z.l("Attestation conveyance preference ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5745a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f5745a);
    }
}
