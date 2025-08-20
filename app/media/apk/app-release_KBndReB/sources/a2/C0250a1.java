package a2;

import a.AbstractC0221a;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* renamed from: a2.a1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0250a1 {

    /* renamed from: a  reason: collision with root package name */
    public final Y0 f3064a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f3065b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f3066c;
    public final Q1 d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f3067e;

    /* renamed from: f  reason: collision with root package name */
    public final Map f3068f;

    public C0250a1(Y0 y02, HashMap hashMap, HashMap hashMap2, Q1 q12, Object obj, Map map) {
        Map map2;
        this.f3064a = y02;
        this.f3065b = Collections.unmodifiableMap(new HashMap(hashMap));
        this.f3066c = Collections.unmodifiableMap(new HashMap(hashMap2));
        this.d = q12;
        this.f3067e = obj;
        if (map != null) {
            map2 = Collections.unmodifiableMap(new HashMap(map));
        } else {
            map2 = null;
        }
        this.f3068f = map2;
    }

    public static C0250a1 a(Map map, boolean z3, int i3, int i4, Object obj) {
        Q1 q12;
        Map g3;
        boolean z4;
        Map g4;
        boolean z5;
        boolean z6;
        Q1 q13;
        if (z3) {
            if (map == null || (g4 = AbstractC0323z0.g(map, "retryThrottling")) == null) {
                q13 = null;
            } else {
                float floatValue = AbstractC0323z0.e(g4, "maxTokens").floatValue();
                float floatValue2 = AbstractC0323z0.e(g4, "tokenRatio").floatValue();
                if (floatValue > 0.0f) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                AbstractC0832d.l("maxToken should be greater than zero", z5);
                if (floatValue2 > 0.0f) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                AbstractC0832d.l("tokenRatio should be greater than zero", z6);
                q13 = new Q1(floatValue, floatValue2);
            }
            q12 = q13;
        } else {
            q12 = null;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        if (map == null) {
            g3 = null;
        } else {
            g3 = AbstractC0323z0.g(map, "healthCheckConfig");
        }
        List<Map> c3 = AbstractC0323z0.c(map, "methodConfig");
        if (c3 == null) {
            c3 = null;
        } else {
            AbstractC0323z0.a(c3);
        }
        if (c3 == null) {
            return new C0250a1(null, hashMap, hashMap2, q12, obj, g3);
        }
        Y0 y02 = null;
        for (Map map2 : c3) {
            Y0 y03 = new Y0(map2, z3, i3, i4);
            List<Map> c4 = AbstractC0323z0.c(map2, "name");
            if (c4 == null) {
                c4 = null;
            } else {
                AbstractC0323z0.a(c4);
            }
            if (c4 != null && !c4.isEmpty()) {
                for (Map map3 : c4) {
                    String h3 = AbstractC0323z0.h(map3, "service");
                    String h4 = AbstractC0323z0.h(map3, "method");
                    if (AbstractC0221a.o(h3)) {
                        AbstractC0832d.c(h4, "missing service name for method %s", AbstractC0221a.o(h4));
                        if (y02 == null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        AbstractC0832d.c(map, "Duplicate default method config in service config %s", z4);
                        y02 = y03;
                    } else if (AbstractC0221a.o(h4)) {
                        AbstractC0832d.c(h3, "Duplicate service %s", !hashMap2.containsKey(h3));
                        hashMap2.put(h3, y03);
                    } else {
                        String b3 = Y1.d0.b(h3, h4);
                        AbstractC0832d.c(b3, "Duplicate method name %s", !hashMap.containsKey(b3));
                        hashMap.put(b3, y03);
                    }
                }
            }
        }
        return new C0250a1(y02, hashMap, hashMap2, q12, obj, g3);
    }

    public final Z0 b() {
        if (this.f3066c.isEmpty() && this.f3065b.isEmpty() && this.f3064a == null) {
            return null;
        }
        return new Z0(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0250a1.class != obj.getClass()) {
            return false;
        }
        C0250a1 c0250a1 = (C0250a1) obj;
        if (AbstractC0822g.e(this.f3064a, c0250a1.f3064a) && AbstractC0822g.e(this.f3065b, c0250a1.f3065b) && AbstractC0822g.e(this.f3066c, c0250a1.f3066c) && AbstractC0822g.e(this.d, c0250a1.d) && AbstractC0822g.e(this.f3067e, c0250a1.f3067e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3064a, this.f3065b, this.f3066c, this.d, this.f3067e});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f3064a, "defaultMethodConfig");
        X2.a(this.f3065b, "serviceMethodMap");
        X2.a(this.f3066c, "serviceMap");
        X2.a(this.d, "retryThrottling");
        X2.a(this.f3067e, "loadBalancingConfig");
        return X2.toString();
    }
}
