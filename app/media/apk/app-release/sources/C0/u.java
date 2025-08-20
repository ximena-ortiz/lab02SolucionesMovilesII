package C0;

import android.os.Bundle;
import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class u extends j implements v {
    @Override // C0.j
    public final boolean a(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 == 2) {
            k.b(parcel);
            b((Bundle) k.a(parcel, Bundle.CREATOR));
            return true;
        }
        return false;
    }
}
