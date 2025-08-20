package Z0;

import a1.C0228f;
import com.google.protobuf.E;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import n1.G0;
import n1.H;
import n1.H0;
import n1.J;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class l implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public H0 f2658a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2659b;

    public l(H0 h02) {
        this.f2659b = new HashMap();
        AbstractC0708h.B("ObjectValues should be backed by a MapValue", h02.R() == 11, new Object[0]);
        AbstractC0708h.B("ServerTimestamps should not be used as an ObjectValue", !AbstractC0822g.n(h02), new Object[0]);
        this.f2658a = h02;
    }

    public static C0228f c(J j3) {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : j3.y().entrySet()) {
            e eVar = new e(Collections.singletonList((String) entry.getKey()));
            H0 h02 = (H0) entry.getValue();
            H0 h03 = o.f2663a;
            if (h02 != null && h02.R() == 11) {
                HashSet hashSet2 = c(((H0) entry.getValue()).N()).f2693a;
                if (hashSet2.isEmpty()) {
                    hashSet.add(eVar);
                } else {
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        hashSet.add((j) eVar.a((j) it.next()));
                    }
                }
            } else {
                hashSet.add(eVar);
            }
        }
        return new C0228f(hashSet);
    }

    public static H0 d(j jVar, H0 h02) {
        if (jVar.h()) {
            return h02;
        }
        for (int i3 = 0; i3 < jVar.f2642a.size() - 1; i3++) {
            h02 = h02.N().z(jVar.g(i3));
            H0 h03 = o.f2663a;
            if (h02 == null || h02.R() != 11) {
                return null;
            }
        }
        return h02.N().z(jVar.f());
    }

    public static l e(Map map) {
        G0 S = H0.S();
        H B3 = J.B();
        B3.d();
        J.v((J) B3.f4420b).putAll(map);
        S.i(B3);
        return new l((H0) S.b());
    }

    public final J a(j jVar, Map map) {
        H B3;
        boolean z3;
        H0 d = d(jVar, this.f2658a);
        H0 h02 = o.f2663a;
        if (d != null && d.R() == 11) {
            J N2 = d.N();
            E e3 = (E) N2.j(5);
            if (!e3.f4419a.equals(N2)) {
                e3.d();
                E.e(e3.f4420b, N2);
            }
            B3 = (H) e3;
        } else {
            B3 = J.B();
        }
        boolean z4 = false;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                J a3 = a((j) jVar.b(str), (Map) value);
                if (a3 != null) {
                    G0 S = H0.S();
                    S.j(a3);
                    B3.f(str, (H0) S.b());
                    z4 = true;
                }
            } else {
                if (value instanceof H0) {
                    B3.f(str, (H0) value);
                } else {
                    B3.getClass();
                    str.getClass();
                    if (((J) B3.f4420b).y().containsKey(str)) {
                        if (value == null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC0708h.B("Expected entry to be a Map, a Value or null", z3, new Object[0]);
                        B3.d();
                        J.v((J) B3.f4420b).remove(str);
                    }
                }
                z4 = true;
            }
        }
        if (z4) {
            return (J) B3.b();
        }
        return null;
    }

    public final H0 b() {
        synchronized (this.f2659b) {
            try {
                J a3 = a(j.f2652c, this.f2659b);
                if (a3 != null) {
                    G0 S = H0.S();
                    S.j(a3);
                    this.f2658a = (H0) S.b();
                    this.f2659b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f2658a;
    }

    public final Object clone() {
        return new l(b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return o.e(b(), ((l) obj).b());
        }
        return false;
    }

    public final H0 f(j jVar) {
        return d(jVar, b());
    }

    public final void g(j jVar, H0 h02) {
        AbstractC0708h.B("Cannot set field for empty path on ObjectValue", !jVar.h(), new Object[0]);
        i(jVar, h02);
    }

    public final void h(HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            j jVar = (j) entry.getKey();
            if (entry.getValue() == null) {
                AbstractC0708h.B("Cannot delete field for empty path on ObjectValue", !jVar.h(), new Object[0]);
                i(jVar, null);
            } else {
                g(jVar, (H0) entry.getValue());
            }
        }
    }

    public final int hashCode() {
        return b().hashCode();
    }

    public final void i(j jVar, H0 h02) {
        Map hashMap;
        Map map = this.f2659b;
        for (int i3 = 0; i3 < jVar.f2642a.size() - 1; i3++) {
            String g3 = jVar.g(i3);
            Object obj = map.get(g3);
            if (obj instanceof Map) {
                hashMap = (Map) obj;
            } else {
                if (obj instanceof H0) {
                    H0 h03 = (H0) obj;
                    if (h03.R() == 11) {
                        HashMap hashMap2 = new HashMap(h03.N().y());
                        map.put(g3, hashMap2);
                        map = hashMap2;
                    }
                }
                hashMap = new HashMap();
                map.put(g3, hashMap);
            }
            map = hashMap;
        }
        map.put(jVar.f(), h02);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObjectValue{internalValue=");
        H0 b3 = b();
        H0 h02 = o.f2663a;
        StringBuilder sb2 = new StringBuilder();
        o.a(sb2, b3);
        sb.append(sb2.toString());
        sb.append('}');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public l() {
        /*
            r2 = this;
            n1.G0 r0 = n1.H0.S()
            n1.J r1 = n1.J.w()
            r0.j(r1)
            com.google.protobuf.G r0 = r0.b()
            n1.H0 r0 = (n1.H0) r0
            r2.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.l.<init>():void");
    }
}
