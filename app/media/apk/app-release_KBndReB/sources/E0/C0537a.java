package e0;

import W0.z;
import W1.C0173z;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import n1.H0;
import w0.AbstractC0822g;
/* renamed from: e0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0537a extends AbstractC0557a {

    /* renamed from: a  reason: collision with root package name */
    public final int f4740a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4741b;

    /* renamed from: c  reason: collision with root package name */
    public final PendingIntent f4742c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public static final C0537a f4739e = new C0537a(0);
    public static final Parcelable.Creator<C0537a> CREATOR = new d0.c(4);

    public C0537a(int i3, int i4, PendingIntent pendingIntent, String str) {
        this.f4740a = i3;
        this.f4741b = i4;
        this.f4742c = pendingIntent;
        this.d = str;
    }

    public static String h(int i3) {
        if (i3 != 99) {
            if (i3 != 1500) {
                switch (i3) {
                    case -1:
                        return "UNKNOWN";
                    case 0:
                        return "SUCCESS";
                    case 1:
                        return "SERVICE_MISSING";
                    case 2:
                        return "SERVICE_VERSION_UPDATE_REQUIRED";
                    case 3:
                        return "SERVICE_DISABLED";
                    case 4:
                        return "SIGN_IN_REQUIRED";
                    case 5:
                        return "INVALID_ACCOUNT";
                    case 6:
                        return "RESOLUTION_REQUIRED";
                    case 7:
                        return "NETWORK_ERROR";
                    case 8:
                        return "INTERNAL_ERROR";
                    case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                        return "SERVICE_INVALID";
                    case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                        return "DEVELOPER_ERROR";
                    case 11:
                        return "LICENSE_CHECK_FAILED";
                    default:
                        switch (i3) {
                            case 13:
                                return "CANCELED";
                            case 14:
                                return "TIMEOUT";
                            case 15:
                                return "INTERRUPTED";
                            case 16:
                                return "API_UNAVAILABLE";
                            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                                return "SIGN_IN_FAILED";
                            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                                return "SERVICE_UPDATING";
                            case 19:
                                return "SERVICE_MISSING_PERMISSION";
                            case 20:
                                return "RESTRICTED_PROFILE";
                            case 21:
                                return "API_VERSION_UPDATE_REQUIRED";
                            case 22:
                                return "RESOLUTION_ACTIVITY_NOT_FOUND";
                            case 23:
                                return "API_DISABLED";
                            case 24:
                                return "API_DISABLED_FOR_CONNECTION";
                            default:
                                return z.e("UNKNOWN_ERROR_CODE(", i3, ")");
                        }
                }
            }
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        return "UNFINISHED";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0537a)) {
            return false;
        }
        C0537a c0537a = (C0537a) obj;
        if (this.f4741b == c0537a.f4741b && F.k(this.f4742c, c0537a.f4742c) && F.k(this.d, c0537a.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4741b), this.f4742c, this.d});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(h(this.f4741b), "statusCode");
        c0173z.g(this.f4742c, "resolution");
        c0173z.g(this.d, "message");
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f4740a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f4741b);
        AbstractC0822g.B(parcel, 3, this.f4742c, i3, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }

    public C0537a(int i3) {
        this(1, i3, null, null);
    }

    public C0537a(int i3, PendingIntent pendingIntent) {
        this(1, i3, pendingIntent, null);
    }
}
