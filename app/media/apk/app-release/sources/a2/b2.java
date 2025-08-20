package a2;

import Y1.C0196a;
import Y1.InterfaceC0205j;
import b2.C0353i;
import b2.C0354j;
import f2.C0560a;
import i2.AbstractC0582b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public abstract class b2 implements g2 {

    /* renamed from: a  reason: collision with root package name */
    public static final C0196a f3089a = new C0196a("io.grpc.internal.GrpcAttributes.securityLevel");

    /* renamed from: b  reason: collision with root package name */
    public static final C0196a f3090b = new C0196a("io.grpc.internal.GrpcAttributes.clientEagAttrs");

    public static E0 n() {
        if (A1.f2714g == null) {
            return new A1();
        }
        return new d0.j(12);
    }

    public static Set o(Map map, String str) {
        Y1.l0 valueOf;
        boolean z3;
        List c3 = AbstractC0323z0.c(map, str);
        if (c3 == null) {
            return null;
        }
        EnumSet noneOf = EnumSet.noneOf(Y1.l0.class);
        for (Object obj : c3) {
            if (obj instanceof Double) {
                Double d = (Double) obj;
                int intValue = d.intValue();
                boolean z4 = false;
                if (intValue == d.doubleValue()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0644a.O(obj, "Status code %s is not integral", z3);
                valueOf = Y1.m0.c(intValue).f2535a;
                if (valueOf.f2519a == d.intValue()) {
                    z4 = true;
                }
                AbstractC0644a.O(obj, "Status code %s is not valid", z4);
            } else if (obj instanceof String) {
                try {
                    valueOf = Y1.l0.valueOf((String) obj);
                } catch (IllegalArgumentException e3) {
                    throw new RuntimeException("Status code " + obj + " is not valid", e3);
                }
            } else {
                throw new RuntimeException("Can not convert status code " + obj + " to Status.Code, because its type is " + obj.getClass());
            }
            noneOf.add(valueOf);
        }
        return Collections.unmodifiableSet(noneOf);
    }

    public static List p(Map map) {
        String h3;
        ArrayList arrayList = new ArrayList();
        if (map.containsKey("loadBalancingConfig")) {
            List c3 = AbstractC0323z0.c(map, "loadBalancingConfig");
            if (c3 == null) {
                c3 = null;
            } else {
                AbstractC0323z0.a(c3);
            }
            arrayList.addAll(c3);
        }
        if (arrayList.isEmpty() && (h3 = AbstractC0323z0.h(map, "loadBalancingPolicy")) != null) {
            arrayList.add(Collections.singletonMap(h3.toLowerCase(Locale.ROOT), Collections.emptyMap()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static Y1.f0 t(List list, Y1.P p3) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Z1 z12 = (Z1) it.next();
            String str = z12.f3055a;
            Y1.O c3 = p3.c(str);
            if (c3 == null) {
                arrayList.add(str);
            } else {
                if (!arrayList.isEmpty()) {
                    Logger.getLogger(b2.class.getName()).log(Level.FINEST, "{0} specified by Service Config are not available", arrayList);
                }
                Y1.f0 e3 = c3.e(z12.f3056b);
                if (e3.f2480a != null) {
                    return e3;
                }
                return new Y1.f0(new a2(c3, e3.f2481b));
            }
        }
        Y1.m0 m0Var = Y1.m0.f2525g;
        return new Y1.f0(m0Var.g("None of " + arrayList + " specified by Service Config are available."));
    }

    public static List u(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            if (map.size() == 1) {
                String str = (String) ((Map.Entry) map.entrySet().iterator().next()).getKey();
                arrayList.add(new Z1(AbstractC0323z0.g(map, str), str));
            } else {
                throw new RuntimeException("There are " + map.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + map);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // a2.g2
    public void b(InterfaceC0205j interfaceC0205j) {
        ((AbstractC0254c) this).d.b(interfaceC0205j);
    }

    @Override // a2.g2
    public void f(int i3) {
        C0353i c0353i = ((C0354j) this).f3525n;
        c0353i.getClass();
        AbstractC0582b.b();
        RunnableC0260e runnableC0260e = new RunnableC0260e(c0353i, i3, 0);
        synchronized (c0353i.f3516w) {
            runnableC0260e.run();
        }
    }

    @Override // a2.g2
    public void flush() {
        InterfaceC0261e0 interfaceC0261e0 = ((AbstractC0254c) this).d;
        if (!interfaceC0261e0.d()) {
            interfaceC0261e0.flush();
        }
    }

    @Override // a2.g2
    public void i() {
        C0353i c0353i = ((C0354j) this).f3525n;
        C0262e1 c0262e1 = c0353i.d;
        c0262e1.f3107a = c0353i;
        c0353i.f3071a = c0262e1;
    }

    @Override // a2.g2
    public void k(C0560a c0560a) {
        try {
            if (!((AbstractC0254c) this).d.d()) {
                ((AbstractC0254c) this).d.c(c0560a);
            }
        } finally {
            AbstractC0270h0.b(c0560a);
        }
    }

    public abstract int q();

    public abstract boolean r(Y1 y12);

    public abstract void s(Y1 y12);
}
