package com.softlabs.core.extensions;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigDecimal;
import kotlin.Metadata;
/* compiled from: Number.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0004*\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005\u001a\u0011\u0010\u0003\u001a\u00020\u0006*\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007\u001a\u0011\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\b\u001a\u0011\u0010\u0003\u001a\u00020\t*\u0004\u0018\u00010\t¢\u0006\u0002\u0010\n\u001a\n\u0010\u000b\u001a\u00020\f*\u00020\u0004¨\u0006\r"}, d2 = {"isPositive", "", "", "orZero", "", "(Ljava/lang/Double;)D", "", "(Ljava/lang/Float;)F", "(Ljava/lang/Integer;)I", "", "(Ljava/lang/Long;)J", "toBigDecimalOrZero", "Ljava/math/BigDecimal;", "core_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class NumberKt {
    public static final boolean isPositive(int i) {
        return i >= 0;
    }

    public static final int orZero(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final long orZero(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final float orZero(Float f) {
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public static final double orZero(Double d) {
        return d != null ? d.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static final BigDecimal toBigDecimalOrZero(double d) {
        try {
            return new BigDecimal(String.valueOf(d));
        } catch (Exception unused) {
            return new BigDecimal(String.valueOf(0.0f));
        }
    }
}
