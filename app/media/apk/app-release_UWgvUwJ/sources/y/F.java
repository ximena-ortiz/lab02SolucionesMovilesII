package y;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class F implements Parcelable {
    public static final Parcelable.Creator<F> CREATOR = new u0.i(20);

    /* renamed from: a  reason: collision with root package name */
    public String f5970a;

    /* renamed from: b  reason: collision with root package name */
    public int f5971b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f5970a);
        parcel.writeInt(this.f5971b);
    }
}
