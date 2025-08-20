package h2;

import Y1.AbstractC0200e;
import Y1.N;
import Y1.O;
import Y1.P;
import Y1.f0;
import Y1.m0;
import a2.AbstractC0323z0;
import a2.a2;
import a2.b2;
import java.util.List;
import java.util.Map;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class u extends O {
    public static f0 f(Map map) {
        Long l3;
        Long l4;
        Long l5;
        Integer num;
        n nVar;
        n nVar2;
        List list;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Integer num2;
        Integer num3;
        boolean z7;
        boolean z8;
        boolean z9;
        Long i3 = AbstractC0323z0.i(map, "interval");
        Long i4 = AbstractC0323z0.i(map, "baseEjectionTime");
        Long i5 = AbstractC0323z0.i(map, "maxEjectionTime");
        Integer f3 = AbstractC0323z0.f(map, "maxEjectionPercentage");
        if (i3 != null) {
            l3 = i3;
        } else {
            l3 = 10000000000L;
        }
        if (i4 != null) {
            l4 = i4;
        } else {
            l4 = 30000000000L;
        }
        if (i5 != null) {
            l5 = i5;
        } else {
            l5 = 300000000000L;
        }
        if (f3 != null) {
            num = f3;
        } else {
            num = 10;
        }
        Map g3 = AbstractC0323z0.g(map, "successRateEjection");
        if (g3 != null) {
            Integer num4 = 1900;
            Integer num5 = 100;
            Integer f4 = AbstractC0323z0.f(g3, "stdevFactor");
            Integer f5 = AbstractC0323z0.f(g3, "enforcementPercentage");
            Integer f6 = AbstractC0323z0.f(g3, "minimumHosts");
            Integer f7 = AbstractC0323z0.f(g3, "requestVolume");
            if (f4 != null) {
                num4 = f4;
            }
            if (f5 != null) {
                if (f5.intValue() >= 0 && f5.intValue() <= 100) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                AbstractC0832d.e(z9);
                num2 = f5;
            } else {
                num2 = num5;
            }
            if (f6 != null) {
                if (f6.intValue() >= 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                AbstractC0832d.e(z8);
                num3 = f6;
            } else {
                num3 = 5;
            }
            if (f7 != null) {
                if (f7.intValue() >= 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                AbstractC0832d.e(z7);
                num5 = f7;
            }
            nVar = new n(num4, num2, num3, num5);
        } else {
            nVar = null;
        }
        Map g4 = AbstractC0323z0.g(map, "failurePercentageEjection");
        if (g4 != null) {
            Integer num6 = 85;
            Integer num7 = 100;
            Integer num8 = 5;
            Integer num9 = 50;
            Integer f8 = AbstractC0323z0.f(g4, "threshold");
            Integer f9 = AbstractC0323z0.f(g4, "enforcementPercentage");
            Integer f10 = AbstractC0323z0.f(g4, "minimumHosts");
            Integer f11 = AbstractC0323z0.f(g4, "requestVolume");
            if (f8 != null) {
                if (f8.intValue() >= 0 && f8.intValue() <= 100) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                AbstractC0832d.e(z6);
                num6 = f8;
            }
            if (f9 != null) {
                if (f9.intValue() >= 0 && f9.intValue() <= 100) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                AbstractC0832d.e(z5);
                num7 = f9;
            }
            if (f10 != null) {
                if (f10.intValue() >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AbstractC0832d.e(z4);
                num8 = f10;
            }
            if (f11 != null) {
                if (f11.intValue() >= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0832d.e(z3);
                num9 = f11;
            }
            nVar2 = new n(num6, num7, num8, num9);
        } else {
            nVar2 = null;
        }
        List c3 = AbstractC0323z0.c(map, "childPolicy");
        if (c3 == null) {
            list = null;
        } else {
            AbstractC0323z0.a(c3);
            list = c3;
        }
        List u = b2.u(list);
        if (u != null && !u.isEmpty()) {
            f0 t2 = b2.t(u, P.b());
            if (t2.f2480a != null) {
                return t2;
            }
            a2 a2Var = (a2) t2.f2481b;
            if (a2Var != null) {
                if (a2Var != null) {
                    return new f0(new o(l3, l4, l5, num, nVar, nVar2, a2Var));
                }
                throw new IllegalStateException();
            }
            throw new IllegalStateException();
        }
        return new f0(m0.f2531m.g("No child policy in outlier_detection_experimental LB policy: " + map));
    }

    @Override // Y1.O
    public String a() {
        return "outlier_detection_experimental";
    }

    @Override // Y1.O
    public int b() {
        return 5;
    }

    @Override // Y1.O
    public boolean c() {
        return true;
    }

    @Override // Y1.O
    public final N d(AbstractC0200e abstractC0200e) {
        return new t(abstractC0200e);
    }

    @Override // Y1.O
    public f0 e(Map map) {
        try {
            return f(map);
        } catch (RuntimeException e3) {
            m0 f3 = m0.f2532n.f(e3);
            return new f0(f3.g("Failed parsing configuration for " + a()));
        }
    }
}
