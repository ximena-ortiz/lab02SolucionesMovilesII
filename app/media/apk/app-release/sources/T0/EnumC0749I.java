package t0;

import android.os.Parcel;
import android.os.Parcelable;
/* renamed from: t0.I  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0749I implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<EnumC0749I> CREATOR = new d0.c(29);

    /* renamed from: a  reason: collision with root package name */
    public final String f5715a;

    EnumC0749I(String str) {
        this.f5715a = str;
    }

    public static EnumC0749I a(String str) {
        EnumC0749I[] values;
        for (EnumC0749I enumC0749I : values()) {
            if (str.equals(enumC0749I.f5715a)) {
                return enumC0749I;
            }
        }
        throw new Exception(W0.z.l("Resident key requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5715a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f5715a);
    }
}
