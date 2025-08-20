package B0;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.T;
import com.google.android.gms.common.api.internal.d0;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
import e0.C0537a;
import n1.H0;
/* loaded from: classes.dex */
public abstract class c extends zab {
    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i3, Parcel parcel, Parcel parcel2, int i4) {
        switch (i3) {
            case 3:
                C0537a c0537a = (C0537a) zac.zaa(parcel, C0537a.CREATOR);
                b bVar = (b) zac.zaa(parcel, b.CREATOR);
                zac.zab(parcel);
                break;
            case 4:
                Status status = (Status) zac.zaa(parcel, Status.CREATOR);
                zac.zab(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                Status status2 = (Status) zac.zaa(parcel, Status.CREATOR);
                zac.zab(parcel);
                break;
            case 7:
                Status status3 = (Status) zac.zaa(parcel, Status.CREATOR);
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) zac.zaa(parcel, GoogleSignInAccount.CREATOR);
                zac.zab(parcel);
                break;
            case 8:
                zac.zab(parcel);
                T t2 = (T) this;
                t2.f3986b.post(new d0(3, t2, (g) zac.zaa(parcel, g.CREATOR)));
                break;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                e eVar = (e) zac.zaa(parcel, e.CREATOR);
                zac.zab(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
