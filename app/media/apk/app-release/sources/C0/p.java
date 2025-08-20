package C0;

import android.os.Bundle;
import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class p extends j implements q {
    @Override // C0.j
    public final boolean a(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 != 5) {
                        return false;
                    }
                    k.b(parcel);
                    b((Bundle) k.a(parcel, Bundle.CREATOR));
                    return true;
                }
                k.b(parcel);
                d((Bundle) k.a(parcel, Bundle.CREATOR));
                return true;
            }
            k.b(parcel);
            c((Bundle) k.a(parcel, Bundle.CREATOR));
            return true;
        }
        k.b(parcel);
        e((Bundle) k.a(parcel, Bundle.CREATOR));
        return true;
    }
}
