package t0;

import android.os.Parcel;
import android.os.Parcelable;
/* renamed from: t0.W  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0762W implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_REQUIRED("required"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_PREFERRED("preferred"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<EnumC0762W> CREATOR = new C0760U(3);

    /* renamed from: a  reason: collision with root package name */
    public final String f5731a;

    EnumC0762W(String str) {
        this.f5731a = str;
    }

    public static EnumC0762W a(String str) {
        EnumC0762W[] values;
        for (EnumC0762W enumC0762W : values()) {
            if (str.equals(enumC0762W.f5731a)) {
                return enumC0762W;
            }
        }
        throw new Exception(W0.z.l("User verification requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5731a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f5731a);
    }
}
