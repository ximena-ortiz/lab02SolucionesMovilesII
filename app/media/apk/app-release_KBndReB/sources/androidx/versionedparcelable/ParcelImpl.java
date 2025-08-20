package androidx.versionedparcelable;

import I.b;
import I.c;
import android.os.Parcel;
import android.os.Parcelable;
import y0.C0867G;
/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new C0867G(5);

    /* renamed from: a  reason: collision with root package name */
    public final c f3431a;

    public ParcelImpl(Parcel parcel) {
        this.f3431a = new b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        new b(parcel).i(this.f3431a);
    }
}
