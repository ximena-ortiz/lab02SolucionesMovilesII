package S1;

import T0.A;
import T0.AbstractC0126y;
import T0.C0109g;
import T0.C0111i;
import T0.C0116n;
import T0.C0118p;
import T0.C0120s;
import T0.C0121t;
import T0.C0122u;
import T0.C0124w;
import T0.EnumC0117o;
import T0.I;
import T0.J;
import T0.L;
import T0.Q;
import T0.U;
import T0.V;
import T0.Y;
import T0.Z;
import T0.b0;
import T0.e0;
import T0.i0;
import W0.C;
import W0.C0130c;
import W0.EnumC0137j;
import W0.z;
import android.util.Log;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.AbstractC0482m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
/* loaded from: classes.dex */
public class c extends M1.r {
    public static final c d = new Object();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (r4.equals(">") == false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static T0.B l(java.util.Map r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S1.c.l(java.util.Map):T0.B");
    }

    public static Object[] m(Object obj) {
        if (obj instanceof List) {
            return ((List) obj).toArray();
        }
        if (obj == null) {
            return new ArrayList().toArray();
        }
        throw new IllegalArgumentException(z.l("java.util.List was expected, unable to convert '", obj.getClass().getCanonicalName(), "' to an object array"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v38, types: [T0.T, T0.S, java.lang.Object] */
    @Override // M1.r
    public Object f(byte b3, ByteBuffer byteBuffer) {
        FirebaseFirestore j3;
        String str;
        Y b4;
        int i3;
        switch (b3) {
            case -76:
                return new Date(byteBuffer.getLong());
            case -75:
                M1.r.a(byteBuffer, 8);
                return new L(byteBuffer.getDouble(), byteBuffer.getDouble());
            case -74:
                return ((FirebaseFirestore) e(byteBuffer)).d((String) e(byteBuffer));
            case -73:
                int d3 = M1.r.d(byteBuffer);
                byte[] bArr = new byte[d3];
                byteBuffer.get(bArr);
                return new C0109g(AbstractC0482m.k(bArr, 0, d3));
            case -72:
                return new C0122u(Arrays.asList(m(e(byteBuffer))));
            case -71:
                return new C0121t(Arrays.asList(m(e(byteBuffer))));
            case -70:
                return AbstractC0126y.f1685a;
            case -69:
                return AbstractC0126y.f1686b;
            case -68:
                return new J0.q(byteBuffer.getInt(), byteBuffer.getLong());
            case -67:
                return new C0124w(Double.valueOf(((Number) e(byteBuffer)).doubleValue()));
            case -66:
                return new C0124w(Long.valueOf(((Number) e(byteBuffer)).intValue()));
            case -65:
                return C0120s.f1680c;
            case -64:
                int d4 = M1.r.d(byteBuffer);
                ArrayList arrayList = new ArrayList(d4);
                for (int i4 = 0; i4 < d4; i4++) {
                    arrayList.add(e(byteBuffer));
                }
                return C0120s.b((String[]) arrayList.toArray(new String[0]));
            case -63:
                return Double.valueOf(Double.NaN);
            case -62:
                return Double.valueOf(Double.POSITIVE_INFINITY);
            case -61:
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            case -60:
                String str2 = (String) e(byteBuffer);
                String str3 = (String) e(byteBuffer);
                J j4 = (J) e(byteBuffer);
                synchronized (g.f1520h) {
                    try {
                        j3 = g.j(str2, str3);
                        if (j3 == null) {
                            j3 = FirebaseFirestore.e(J0.h.e(str2), str3);
                            j3.h(j4);
                            g.o(j3, str3);
                        }
                    } finally {
                    }
                }
                return j3;
            case -59:
                try {
                    Map map = (Map) e(byteBuffer);
                    Object obj = map.get("firestore");
                    Objects.requireNonNull(obj);
                    FirebaseFirestore firebaseFirestore = (FirebaseFirestore) obj;
                    Object obj2 = map.get("path");
                    Objects.requireNonNull(obj2);
                    String str4 = (String) obj2;
                    boolean booleanValue = ((Boolean) map.get("isCollectionGroup")).booleanValue();
                    Map map2 = (Map) map.get("parameters");
                    if (booleanValue) {
                        b4 = firebaseFirestore.c(str4);
                    } else {
                        b4 = firebaseFirestore.b(str4);
                    }
                    if (map2 != null) {
                        if (map2.containsKey("filters")) {
                            Object obj3 = map2.get("filters");
                            Objects.requireNonNull(obj3);
                            b4 = b4.j(l((Map) obj3));
                        }
                        Object obj4 = map2.get("where");
                        Objects.requireNonNull(obj4);
                        for (List list : (List) obj4) {
                            C0120s c0120s = (C0120s) list.get(0);
                            String str5 = (String) list.get(1);
                            Object obj5 = list.get(2);
                            if ("==".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.EQUAL, obj5));
                            } else if ("!=".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.NOT_EQUAL, obj5));
                            } else if ("<".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.LESS_THAN, obj5));
                            } else if ("<=".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.LESS_THAN_OR_EQUAL, obj5));
                            } else if (">".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.GREATER_THAN, obj5));
                            } else if (">=".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.GREATER_THAN_OR_EQUAL, obj5));
                            } else if ("array-contains".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.ARRAY_CONTAINS, obj5));
                            } else if ("array-contains-any".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.ARRAY_CONTAINS_ANY, (List) obj5));
                            } else if ("in".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.IN, (List) obj5));
                            } else if ("not-in".equals(str5)) {
                                b4.getClass();
                                b4 = b4.j(new A(c0120s, EnumC0137j.NOT_IN, (List) obj5));
                            } else {
                                Log.w("FLTFirestoreMsgCodec", "An invalid query operator " + str5 + " was received but not handled.");
                            }
                        }
                        Number number = (Number) map2.get("limit");
                        if (number != null) {
                            b4 = b4.d(number.longValue());
                        }
                        Number number2 = (Number) map2.get("limitToLast");
                        if (number2 != null) {
                            b4 = b4.e(number2.longValue());
                        }
                        List<List> list2 = (List) map2.get("orderBy");
                        if (list2 != null) {
                            for (List list3 : list2) {
                                C0120s c0120s2 = (C0120s) list3.get(0);
                                if (((Boolean) list3.get(1)).booleanValue()) {
                                    i3 = 2;
                                } else {
                                    i3 = 1;
                                }
                                b4 = b4.f(c0120s2, i3);
                            }
                            List list4 = (List) map2.get("startAt");
                            if (list4 == null) {
                                str = "FLTFirestoreMsgCodec";
                            } else {
                                Object[] array = list4.toArray();
                                Objects.requireNonNull(array);
                                C0130c b5 = b4.b("startAt", true, array);
                                C c3 = b4.f1631a;
                                str = "FLTFirestoreMsgCodec";
                                try {
                                    b4 = new Y(new C(c3.f1776f, c3.f1777g, c3.f1775e, c3.f1772a, c3.f1778h, c3.f1779i, b5, c3.f1781k), b4.f1632b);
                                } catch (Exception e3) {
                                    e = e3;
                                    Log.e(str, "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e);
                                    return null;
                                }
                            }
                            List list5 = (List) map2.get("startAfter");
                            if (list5 != null) {
                                Object[] array2 = list5.toArray();
                                Objects.requireNonNull(array2);
                                C0130c b6 = b4.b("startAfter", false, array2);
                                C c4 = b4.f1631a;
                                b4 = new Y(new C(c4.f1776f, c4.f1777g, c4.f1775e, c4.f1772a, c4.f1778h, c4.f1779i, b6, c4.f1781k), b4.f1632b);
                            }
                            List list6 = (List) map2.get("endAt");
                            if (list6 != null) {
                                Object[] array3 = list6.toArray();
                                Objects.requireNonNull(array3);
                                C0130c b7 = b4.b("endAt", true, array3);
                                C c5 = b4.f1631a;
                                b4 = new Y(new C(c5.f1776f, c5.f1777g, c5.f1775e, c5.f1772a, c5.f1778h, c5.f1779i, c5.f1780j, b7), b4.f1632b);
                            }
                            List list7 = (List) map2.get("endBefore");
                            if (list7 != null) {
                                Object[] array4 = list7.toArray();
                                Objects.requireNonNull(array4);
                                C0130c b8 = b4.b("endBefore", false, array4);
                                C c6 = b4.f1631a;
                                return new Y(new C(c6.f1776f, c6.f1777g, c6.f1775e, c6.f1772a, c6.f1778h, c6.f1779i, c6.f1780j, b8), b4.f1632b);
                            }
                            return b4;
                        }
                        return b4;
                    }
                    return b4;
                } catch (Exception e4) {
                    e = e4;
                    str = "FLTFirestoreMsgCodec";
                }
            case -58:
                Map map3 = (Map) e(byteBuffer);
                I i5 = new I();
                if (map3.get("persistenceEnabled") != null) {
                    if (Boolean.TRUE.equals((Boolean) map3.get("persistenceEnabled"))) {
                        long j5 = 104857600;
                        if (map3.get("cacheSizeBytes") != null) {
                            Long l3 = 104857600L;
                            Object obj6 = map3.get("cacheSizeBytes");
                            if (obj6 instanceof Long) {
                                l3 = (Long) obj6;
                            } else if (obj6 instanceof Integer) {
                                l3 = Long.valueOf(((Integer) obj6).intValue());
                            }
                            if (l3.longValue() == -1) {
                                j5 = -1;
                            } else {
                                j5 = l3.longValue();
                            }
                        }
                        i5.b(new V(j5));
                    } else {
                        U u = new U(0);
                        ?? obj7 = new Object();
                        obj7.f1628a = u;
                        i5.b(obj7);
                    }
                }
                if (map3.get("host") != null) {
                    Object obj8 = map3.get("host");
                    Objects.requireNonNull(obj8);
                    i5.f1601a = (String) obj8;
                    if (map3.get("sslEnabled") != null) {
                        Object obj9 = map3.get("sslEnabled");
                        Objects.requireNonNull(obj9);
                        i5.f1602b = ((Boolean) obj9).booleanValue();
                    }
                }
                return i5.a();
            case -57:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                double[] dArr = new double[arrayList2.size()];
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    Double d5 = (Double) arrayList2.get(i6);
                    Objects.requireNonNull(d5, "Null value at index " + i6);
                    dArr[i6] = d5.doubleValue();
                }
                return new i0(dArr);
            default:
                return super.f(b3, byteBuffer);
        }
    }

    @Override // M1.r
    public void k(M1.q qVar, Object obj) {
        String str;
        Object obj2;
        if (obj instanceof Date) {
            qVar.write(-76);
            M1.r.i(qVar, ((Date) obj).getTime());
        } else if (obj instanceof J0.q) {
            qVar.write(-68);
            J0.q qVar2 = (J0.q) obj;
            M1.r.i(qVar, qVar2.f780a);
            M1.r.h(qVar, qVar2.f781b);
        } else if (obj instanceof L) {
            qVar.write(-75);
            M1.r.g(qVar, 8);
            L l3 = (L) obj;
            M1.r.i(qVar, Double.doubleToLongBits(l3.f1614a));
            M1.r.i(qVar, Double.doubleToLongBits(l3.f1615b));
        } else if (obj instanceof i0) {
            qVar.write(-57);
            k(qVar, (double[]) ((i0) obj).f1660a.clone());
        } else if (obj instanceof C0116n) {
            qVar.write(-74);
            C0116n c0116n = (C0116n) obj;
            FirebaseFirestore firebaseFirestore = c0116n.f1671b;
            J0.h hVar = firebaseFirestore.f4391g;
            hVar.a();
            k(qVar, hVar.f763b);
            k(qVar, c0116n.d());
            synchronized (g.f1520h) {
                obj2 = g.h(firebaseFirestore).f1505b;
            }
            k(qVar, obj2);
        } else {
            boolean z3 = false;
            String str2 = null;
            if (obj instanceof C0118p) {
                C0118p c0118p = (C0118p) obj;
                HashMap hashMap = new HashMap();
                Z0.h hVar2 = c0118p.f1677b;
                hVar2.getClass();
                hashMap.put("path", hVar2.f2648a.c());
                if (c0118p.f1678c != null) {
                    z3 = true;
                }
                if (z3) {
                    EnumC0117o enumC0117o = (EnumC0117o) g.f1521i.get(Integer.valueOf(c0118p.hashCode()));
                    if (enumC0117o != null) {
                        hashMap.put("data", c0118p.a(enumC0117o));
                    } else {
                        hashMap.put("data", c0118p.b());
                    }
                } else {
                    hashMap.put("data", null);
                }
                hashMap.put("metadata", c0118p.d);
                g.f1521i.remove(Integer.valueOf(c0118p.hashCode()));
                k(qVar, hashMap);
            } else if (obj instanceof b0) {
                b0 b0Var = (b0) obj;
                ArrayList arrayList = new ArrayList();
                HashMap hashMap2 = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                EnumC0117o enumC0117o2 = (EnumC0117o) g.f1521i.get(Integer.valueOf(b0Var.hashCode()));
                Iterator it = b0Var.g().iterator();
                while (it.hasNext()) {
                    C0118p c0118p2 = (C0118p) it.next();
                    Z0.h hVar3 = c0118p2.f1677b;
                    hVar3.getClass();
                    arrayList.add(hVar3.f2648a.c());
                    if (enumC0117o2 != null) {
                        arrayList2.add(c0118p2.a(enumC0117o2));
                    } else {
                        arrayList2.add(c0118p2.b());
                    }
                    arrayList3.add(c0118p2.d);
                }
                hashMap2.put("paths", arrayList);
                hashMap2.put("documents", arrayList2);
                hashMap2.put("metadatas", arrayList3);
                hashMap2.put("documentChanges", b0Var.f());
                hashMap2.put("metadata", b0Var.f1640f);
                g.f1521i.remove(Integer.valueOf(b0Var.hashCode()));
                k(qVar, hashMap2);
            } else if (obj instanceof C0111i) {
                C0111i c0111i = (C0111i) obj;
                HashMap hashMap3 = new HashMap();
                int g3 = y.V.g(c0111i.f1657a);
                if (g3 != 0) {
                    if (g3 != 1) {
                        if (g3 == 2) {
                            str2 = "DocumentChangeType.removed";
                        }
                    } else {
                        str2 = "DocumentChangeType.modified";
                    }
                } else {
                    str2 = "DocumentChangeType.added";
                }
                hashMap3.put("type", str2);
                Z z4 = c0111i.f1658b;
                hashMap3.put("data", z4.b());
                Z0.h hVar4 = z4.f1677b;
                hVar4.getClass();
                hashMap3.put("path", hVar4.f2648a.c());
                hashMap3.put("oldIndex", Integer.valueOf(c0111i.f1659c));
                hashMap3.put("newIndex", Integer.valueOf(c0111i.d));
                hashMap3.put("metadata", z4.d);
                k(qVar, hashMap3);
            } else if (obj instanceof Q) {
                Q q3 = (Q) obj;
                HashMap hashMap4 = new HashMap();
                hashMap4.put("bytesLoaded", Long.valueOf(q3.f1625c));
                hashMap4.put("documentsLoaded", Integer.valueOf(q3.f1623a));
                hashMap4.put("totalBytes", Long.valueOf(q3.d));
                hashMap4.put("totalDocuments", Integer.valueOf(q3.f1624b));
                int g4 = y.V.g(q3.f1626e);
                if (g4 != 0) {
                    str = "running";
                    if (g4 != 1 && g4 == 2) {
                        str = "success";
                    }
                } else {
                    str = "error";
                }
                hashMap4.put("taskState", str);
                k(qVar, hashMap4);
            } else if (obj instanceof e0) {
                e0 e0Var = (e0) obj;
                HashMap hashMap5 = new HashMap();
                hashMap5.put("hasPendingWrites", Boolean.valueOf(e0Var.f1649a));
                hashMap5.put("isFromCache", Boolean.valueOf(e0Var.f1650b));
                k(qVar, hashMap5);
            } else if (obj instanceof C0109g) {
                qVar.write(-73);
                byte[] u = ((C0109g) obj).f1653a.u();
                M1.r.j(qVar, u.length);
                qVar.write(u, 0, u.length);
            } else if (obj instanceof Double) {
                Double d3 = (Double) obj;
                if (Double.isNaN(d3.doubleValue())) {
                    qVar.write(-63);
                } else if (d3.equals(Double.valueOf(Double.NEGATIVE_INFINITY))) {
                    qVar.write(-61);
                } else if (d3.equals(Double.valueOf(Double.POSITIVE_INFINITY))) {
                    qVar.write(-62);
                } else {
                    super.k(qVar, obj);
                }
            } else {
                super.k(qVar, obj);
            }
        }
    }
}
