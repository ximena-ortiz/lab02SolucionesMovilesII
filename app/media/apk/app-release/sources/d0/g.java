package d0;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p001authapi.zbb;
import com.google.android.gms.internal.p001authapi.zbc;
/* loaded from: classes.dex */
public final class g extends zbb implements k {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4621a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ h f4622b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, int i3) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
        this.f4621a = i3;
        this.f4622b = hVar;
    }

    @Override // d0.k
    public void d(Status status) {
        switch (this.f4621a) {
            case 1:
                this.f4622b.setResult((h) status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.internal.p001authapi.zbb
    public final boolean zba(int i3, Parcel parcel, Parcel parcel2, int i4) {
        switch (i3) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) zbc.zba(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                throw new UnsupportedOperationException();
            case 102:
                zbc.zbb(parcel);
                zbc((Status) zbc.zba(parcel, Status.CREATOR));
                break;
            case 103:
                zbc.zbb(parcel);
                d((Status) zbc.zba(parcel, Status.CREATOR));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // d0.k
    public void zbc(Status status) {
        switch (this.f4621a) {
            case 0:
                this.f4622b.setResult((h) status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
