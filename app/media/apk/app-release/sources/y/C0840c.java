package y;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
/* renamed from: y.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0840c implements Parcelable {
    public static final Parcelable.Creator<C0840c> CREATOR = new u0.i(19);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f6087a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f6088b;

    public C0840c(Parcel parcel) {
        this.f6087a = parcel.createStringArrayList();
        this.f6088b = parcel.createTypedArrayList(C0839b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeStringList(this.f6087a);
        parcel.writeTypedList(this.f6088b);
    }
}
