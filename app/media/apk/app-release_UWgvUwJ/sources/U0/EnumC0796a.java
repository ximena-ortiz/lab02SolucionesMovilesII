package u0;

import android.os.Parcel;
import android.os.Parcelable;
import t0.C0760U;
/* renamed from: u0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0796a implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    ABSENT(0),
    STRING(1),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT(2);
    
    public static final Parcelable.Creator<EnumC0796a> CREATOR = new C0760U(24);

    /* renamed from: a  reason: collision with root package name */
    public final int f5812a;

    EnumC0796a(int i3) {
        this.f5812a = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f5812a);
    }
}
