package J0;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        kotlin.jvm.internal.i.e(source, "source");
        return new q(source.readInt(), source.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        return new q[i3];
    }
}
