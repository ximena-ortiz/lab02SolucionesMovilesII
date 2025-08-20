package e;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
/* renamed from: e.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0532a implements Parcelable {
    public static final Parcelable.Creator<C0532a> CREATOR = new d0.c(2);

    /* renamed from: a  reason: collision with root package name */
    public final int f4732a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f4733b;

    public C0532a(int i3, Intent intent) {
        this.f4732a = i3;
        this.f4733b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i3 = this.f4732a;
        if (i3 != -1) {
            if (i3 != 0) {
                str = String.valueOf(i3);
            } else {
                str = "RESULT_CANCELED";
            }
        } else {
            str = "RESULT_OK";
        }
        sb.append(str);
        sb.append(", data=");
        sb.append(this.f4733b);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4;
        parcel.writeInt(this.f4732a);
        Intent intent = this.f4733b;
        if (intent == null) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        parcel.writeInt(i4);
        if (intent != null) {
            intent.writeToParcel(parcel, i3);
        }
    }

    public C0532a(Parcel parcel) {
        this.f4732a = parcel.readInt();
        this.f4733b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
