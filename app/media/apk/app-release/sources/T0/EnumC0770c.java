package t0;

import android.os.Parcel;
import android.os.Parcelable;
/* renamed from: t0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0770c implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM("platform"),
    /* JADX INFO: Fake field, exist only in values array */
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<EnumC0770c> CREATOR = new d0.c(14);

    /* renamed from: a  reason: collision with root package name */
    public final String f5742a;

    EnumC0770c(String str) {
        this.f5742a = str;
    }

    public static EnumC0770c a(String str) {
        EnumC0770c[] values;
        for (EnumC0770c enumC0770c : values()) {
            if (str.equals(enumC0770c.f5742a)) {
                return enumC0770c;
            }
        }
        throw new Exception(W0.z.l("Attachment ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5742a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f5742a);
    }
}
