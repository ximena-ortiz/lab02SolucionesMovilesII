package a2;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import n0.AbstractC0644a;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class Y0 {

    /* renamed from: g  reason: collision with root package name */
    public static final D1.i f3040g = new D1.i("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo", 14);

    /* renamed from: a  reason: collision with root package name */
    public final Long f3041a;

    /* renamed from: b  reason: collision with root package name */
    public final Boolean f3042b;

    /* renamed from: c  reason: collision with root package name */
    public final Integer f3043c;
    public final Integer d;

    /* renamed from: e  reason: collision with root package name */
    public final R1 f3044e;

    /* renamed from: f  reason: collision with root package name */
    public final C0276j0 f3045f;

    public Y0(Map map, boolean z3, int i3, int i4) {
        Map map2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        R1 r12;
        Map map3;
        boolean z11;
        boolean z12;
        C0276j0 c0276j0;
        boolean z13;
        boolean z14;
        this.f3041a = AbstractC0323z0.i(map, "timeout");
        this.f3042b = AbstractC0323z0.b(map, "waitForReady");
        Integer f3 = AbstractC0323z0.f(map, "maxResponseMessageBytes");
        this.f3043c = f3;
        if (f3 != null) {
            if (f3.intValue() >= 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            AbstractC0832d.c(f3, "maxInboundMessageSize %s exceeds bounds", z14);
        }
        Integer f4 = AbstractC0323z0.f(map, "maxRequestMessageBytes");
        this.d = f4;
        if (f4 != null) {
            if (f4.intValue() >= 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            AbstractC0832d.c(f4, "maxOutboundMessageSize %s exceeds bounds", z13);
        }
        if (z3) {
            map2 = AbstractC0323z0.g(map, "retryPolicy");
        } else {
            map2 = null;
        }
        if (map2 == null) {
            r12 = null;
        } else {
            Integer f5 = AbstractC0323z0.f(map2, "maxAttempts");
            AbstractC0832d.h(f5, "maxAttempts cannot be empty");
            int intValue = f5.intValue();
            if (intValue >= 2) {
                z4 = true;
            } else {
                z4 = false;
            }
            AbstractC0832d.b(intValue, "maxAttempts must be greater than 1: %s", z4);
            int min = Math.min(intValue, i3);
            Long i5 = AbstractC0323z0.i(map2, "initialBackoff");
            AbstractC0832d.h(i5, "initialBackoff cannot be empty");
            long longValue = i5.longValue();
            if (longValue > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            AbstractC0832d.f(z5, "initialBackoffNanos must be greater than 0: %s", longValue);
            Long i6 = AbstractC0323z0.i(map2, "maxBackoff");
            AbstractC0832d.h(i6, "maxBackoff cannot be empty");
            long longValue2 = i6.longValue();
            if (longValue2 > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            AbstractC0832d.f(z6, "maxBackoff must be greater than 0: %s", longValue2);
            Double e3 = AbstractC0323z0.e(map2, "backoffMultiplier");
            AbstractC0832d.h(e3, "backoffMultiplier cannot be empty");
            double doubleValue = e3.doubleValue();
            if (doubleValue > 0.0d) {
                z7 = true;
            } else {
                z7 = false;
            }
            AbstractC0832d.c(e3, "backoffMultiplier must be greater than 0: %s", z7);
            Long i7 = AbstractC0323z0.i(map2, "perAttemptRecvTimeout");
            if (i7 != null && i7.longValue() < 0) {
                z8 = false;
            } else {
                z8 = true;
            }
            AbstractC0832d.c(i7, "perAttemptRecvTimeout cannot be negative: %s", z8);
            Set o3 = b2.o(map2, "retryableStatusCodes");
            if (o3 != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            AbstractC0644a.O("retryableStatusCodes", "%s is required in retry policy", z9);
            AbstractC0644a.O("retryableStatusCodes", "%s must not contain OK", !o3.contains(Y1.l0.OK));
            if (i7 == null && o3.isEmpty()) {
                z10 = false;
            } else {
                z10 = true;
            }
            AbstractC0832d.d("retryableStatusCodes cannot be empty without perAttemptRecvTimeout", z10);
            r12 = new R1(min, longValue, longValue2, doubleValue, i7, o3);
        }
        this.f3044e = r12;
        if (z3) {
            map3 = AbstractC0323z0.g(map, "hedgingPolicy");
        } else {
            map3 = null;
        }
        if (map3 == null) {
            c0276j0 = null;
        } else {
            Integer f6 = AbstractC0323z0.f(map3, "maxAttempts");
            AbstractC0832d.h(f6, "maxAttempts cannot be empty");
            int intValue2 = f6.intValue();
            if (intValue2 >= 2) {
                z11 = true;
            } else {
                z11 = false;
            }
            AbstractC0832d.b(intValue2, "maxAttempts must be greater than 1: %s", z11);
            int min2 = Math.min(intValue2, i4);
            Long i8 = AbstractC0323z0.i(map3, "hedgingDelay");
            AbstractC0832d.h(i8, "hedgingDelay cannot be empty");
            long longValue3 = i8.longValue();
            if (longValue3 >= 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            AbstractC0832d.f(z12, "hedgingDelay must not be negative: %s", longValue3);
            Set o4 = b2.o(map3, "nonFatalStatusCodes");
            if (o4 == null) {
                o4 = Collections.unmodifiableSet(EnumSet.noneOf(Y1.l0.class));
            } else {
                AbstractC0644a.O("nonFatalStatusCodes", "%s must not contain OK", !o4.contains(Y1.l0.OK));
            }
            c0276j0 = new C0276j0(min2, longValue3, o4);
        }
        this.f3045f = c0276j0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Y0)) {
            return false;
        }
        Y0 y02 = (Y0) obj;
        if (!AbstractC0822g.e(this.f3041a, y02.f3041a) || !AbstractC0822g.e(this.f3042b, y02.f3042b) || !AbstractC0822g.e(this.f3043c, y02.f3043c) || !AbstractC0822g.e(this.d, y02.d) || !AbstractC0822g.e(this.f3044e, y02.f3044e) || !AbstractC0822g.e(this.f3045f, y02.f3045f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3041a, this.f3042b, this.f3043c, this.d, this.f3044e, this.f3045f});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f3041a, "timeoutNanos");
        X2.a(this.f3042b, "waitForReady");
        X2.a(this.f3043c, "maxInboundMessageSize");
        X2.a(this.d, "maxOutboundMessageSize");
        X2.a(this.f3044e, "retryPolicy");
        X2.a(this.f3045f, "hedgingPolicy");
        return X2.toString();
    }
}
