package t0;

import android.os.Parcel;
import android.os.Parcelable;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: t0.E  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0745E implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    EnumC0745E EF5;

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ EnumC0745E[] f5706a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<EnumC0745E> CREATOR = new d0.c(27);

    public static EnumC0745E a(String str) {
        EnumC0745E[] values;
        for (EnumC0745E enumC0745E : values()) {
            enumC0745E.getClass();
            if (str.equals("public-key")) {
                return enumC0745E;
            }
        }
        throw new Exception(W0.z.l("PublicKeyCredentialType ", str, " not supported"));
    }

    public static EnumC0745E valueOf(String str) {
        return (EnumC0745E) Enum.valueOf(EnumC0745E.class, str);
    }

    public static EnumC0745E[] values() {
        return (EnumC0745E[]) f5706a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "public-key";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString("public-key");
    }
}
