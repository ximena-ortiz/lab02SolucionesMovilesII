package v0;

import com.google.android.gms.common.internal.F;
import e0.C0539c;
import n1.A0;
import n1.H0;
import y.V;
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a  reason: collision with root package name */
    public static final C0539c f5902a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0539c f5903b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0539c f5904c;
    public static final C0539c d;

    /* renamed from: e  reason: collision with root package name */
    public static final C0539c f5905e;

    /* renamed from: f  reason: collision with root package name */
    public static final C0539c f5906f;

    /* renamed from: g  reason: collision with root package name */
    public static final C0539c[] f5907g;

    static {
        C0539c c0539c = new C0539c("name_ulr_private", 1L);
        C0539c c0539c2 = new C0539c("name_sleep_segment_request", 1L);
        f5902a = c0539c2;
        C0539c c0539c3 = new C0539c("get_last_activity_feature_id", 1L);
        C0539c c0539c4 = new C0539c("support_context_feature_id", 1L);
        C0539c c0539c5 = new C0539c("get_current_location", 2L);
        f5903b = c0539c5;
        C0539c c0539c6 = new C0539c("get_last_location_with_request", 1L);
        f5904c = c0539c6;
        C0539c c0539c7 = new C0539c("set_mock_mode_with_callback", 1L);
        d = c0539c7;
        C0539c c0539c8 = new C0539c("set_mock_location_with_callback", 1L);
        f5905e = c0539c8;
        C0539c c0539c9 = new C0539c("inject_location_with_callback", 1L);
        C0539c c0539c10 = new C0539c("location_updates_with_callback", 1L);
        f5906f = c0539c10;
        f5907g = new C0539c[]{c0539c, c0539c2, c0539c3, c0539c4, c0539c5, c0539c6, c0539c7, c0539c8, c0539c9, c0539c10, new C0539c("use_safe_parcelable_in_intents", 1L)};
    }

    public static String a(int i3) {
        switch (i3) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            case 11:
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            default:
                return V.d(i3, "unknown status code: ");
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
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                return "API_NOT_CONNECTED";
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                return "DEAD_CLIENT";
            case 19:
                return "REMOTE_EXCEPTION";
            case 20:
                return "CONNECTION_SUSPENDED_DURING_CALL";
            case 21:
                return "RECONNECTION_TIMED_OUT_DURING_UPDATE";
            case 22:
                return "RECONNECTION_TIMED_OUT";
        }
    }

    public static void b(int i3) {
        boolean z3;
        if (i3 != 100 && i3 != 102 && i3 != 104) {
            if (i3 == 105) {
                i3 = 105;
            } else {
                z3 = false;
                F.b("priority %d must be a Priority.PRIORITY_* constant", z3, Integer.valueOf(i3));
            }
        }
        z3 = true;
        F.b("priority %d must be a Priority.PRIORITY_* constant", z3, Integer.valueOf(i3));
    }

    public static String c(int i3) {
        if (i3 != 100) {
            if (i3 != 102) {
                if (i3 != 104) {
                    if (i3 == 105) {
                        return "PASSIVE";
                    }
                    throw new IllegalArgumentException();
                }
                return "LOW_POWER";
            }
            return "BALANCED_POWER_ACCURACY";
        }
        return "HIGH_ACCURACY";
    }

    public static String d(int i3) {
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    return "GRANULARITY_FINE";
                }
                throw new IllegalArgumentException();
            }
            return "GRANULARITY_COARSE";
        }
        return "GRANULARITY_PERMISSION_LEVEL";
    }
}
