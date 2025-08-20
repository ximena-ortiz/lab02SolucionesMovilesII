package y;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class K implements Parcelable {
    public static final Parcelable.Creator<K> CREATOR = new u0.i(21);

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f6013a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f6014b;

    /* renamed from: c  reason: collision with root package name */
    public C0839b[] f6015c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public String f6016e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f6017f;

    /* renamed from: i  reason: collision with root package name */
    public ArrayList f6018i;

    /* renamed from: j  reason: collision with root package name */
    public ArrayList f6019j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeStringList(this.f6013a);
        parcel.writeStringList(this.f6014b);
        parcel.writeTypedArray(this.f6015c, i3);
        parcel.writeInt(this.d);
        parcel.writeString(this.f6016e);
        parcel.writeStringList(this.f6017f);
        parcel.writeTypedList(this.f6018i);
        parcel.writeTypedList(this.f6019j);
    }
}
