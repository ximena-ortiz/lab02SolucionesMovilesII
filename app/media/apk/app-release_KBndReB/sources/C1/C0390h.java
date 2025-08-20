package c1;

import T0.G;
import W1.C0173z;
import d1.C0514f;
import java.util.Arrays;
import java.util.HashSet;
import n1.A0;
import n1.H0;
/* renamed from: c1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0390h {
    public static final HashSet d = new HashSet(Arrays.asList("date", "x-google-backends", "x-google-netmon-label", "x-google-service", "x-google-gfe-request-trace"));

    /* renamed from: a  reason: collision with root package name */
    public final C0173z f3723a;

    /* renamed from: b  reason: collision with root package name */
    public final C0514f f3724b;

    /* renamed from: c  reason: collision with root package name */
    public final C0396n f3725c;

    public C0390h(C0514f c0514f, C0173z c0173z, C0396n c0396n) {
        this.f3724b = c0514f;
        this.f3723a = c0173z;
        this.f3725c = c0396n;
    }

    public static boolean a(G g3) {
        switch (g3.ordinal()) {
            case 0:
                throw new IllegalArgumentException("Treated status OK as error");
            case 1:
            case 2:
            case 4:
            case 8:
            case 13:
            case 14:
            case 16:
                return false;
            case 3:
            case 5:
            case 6:
            case 7:
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
            case 11:
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
            case 15:
                return true;
            default:
                throw new IllegalArgumentException("Unknown gRPC status code: " + g3);
        }
    }
}
