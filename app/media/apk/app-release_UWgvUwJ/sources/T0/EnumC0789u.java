package t0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
/* renamed from: t0.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0789u implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SUPPORTED_ERR(9),
    /* JADX INFO: Fake field, exist only in values array */
    INVALID_STATE_ERR(11),
    /* JADX INFO: Fake field, exist only in values array */
    SECURITY_ERR(18),
    /* JADX INFO: Fake field, exist only in values array */
    NETWORK_ERR(19),
    /* JADX INFO: Fake field, exist only in values array */
    ABORT_ERR(20),
    /* JADX INFO: Fake field, exist only in values array */
    TIMEOUT_ERR(23),
    /* JADX INFO: Fake field, exist only in values array */
    ENCODING_ERR(27),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN_ERR(28),
    /* JADX INFO: Fake field, exist only in values array */
    CONSTRAINT_ERR(29),
    /* JADX INFO: Fake field, exist only in values array */
    DATA_ERR(30),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_ALLOWED_ERR(35),
    /* JADX INFO: Fake field, exist only in values array */
    ATTESTATION_NOT_PRIVATE_ERR(36);
    
    public static final Parcelable.Creator<EnumC0789u> CREATOR = new C0760U(22);

    /* renamed from: a  reason: collision with root package name */
    public final int f5782a;

    EnumC0789u(int i3) {
        this.f5782a = i3;
    }

    public static EnumC0789u a(int i3) {
        EnumC0789u[] values;
        for (EnumC0789u enumC0789u : values()) {
            if (i3 == enumC0789u.f5782a) {
                return enumC0789u;
            }
        }
        Locale locale = Locale.US;
        throw new Exception(W0.z.e("Error code ", i3, " is not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f5782a);
    }
}
