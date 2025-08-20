package t0;

import android.os.Parcel;
import android.os.Parcelable;
/* renamed from: t0.J  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0750J implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PRESENT("present"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORTED("supported"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<EnumC0750J> CREATOR = new C0760U(0);

    /* renamed from: a  reason: collision with root package name */
    public final String f5717a;

    EnumC0750J(String str) {
        this.f5717a = str;
    }

    public static EnumC0750J a(String str) {
        EnumC0750J[] values;
        for (EnumC0750J enumC0750J : values()) {
            if (str.equals(enumC0750J.f5717a)) {
                return enumC0750J;
            }
        }
        throw new Exception(W0.z.l("TokenBindingStatus ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f5717a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f5717a);
    }
}
