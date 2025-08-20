package S1;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import y.V;
/* loaded from: classes.dex */
public final class m extends c {

    /* renamed from: e  reason: collision with root package name */
    public static final m f1540e = new Object();

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, S1.i] */
    /* JADX WARN: Type inference failed for: r10v12, types: [S1.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15, types: [S1.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v16, types: [S1.v, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, S1.j] */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.lang.Object, S1.x] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, S1.k] */
    /* JADX WARN: Type inference failed for: r10v4, types: [S1.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [S1.p, java.lang.Object] */
    @Override // S1.c, M1.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        int i3;
        r a3;
        long longValue;
        Long valueOf;
        long longValue2;
        long longValue3;
        Long valueOf2;
        long longValue4;
        int i4 = 0;
        q qVar = null;
        q qVar2 = null;
        w wVar = null;
        Long l3 = null;
        Long l4 = null;
        s sVar = null;
        switch (b3) {
            case Byte.MIN_VALUE:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                ?? obj = new Object();
                int i5 = V.h(3)[((Integer) arrayList.get(0)).intValue()];
                if (i5 != 0) {
                    obj.f1529a = i5;
                    obj.f1530b = (String) arrayList.get(1);
                    return obj;
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -127:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                ?? obj2 = new Object();
                obj2.a(V.h(3)[((Integer) arrayList2.get(0)).intValue()]);
                obj2.f1532b = (String) arrayList2.get(1);
                obj2.f1533c = (Double) arrayList2.get(2);
                return obj2;
            case -126:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                ?? obj3 = new Object();
                String str = (String) arrayList3.get(0);
                if (str != null) {
                    obj3.f1534a = str;
                    obj3.f1535b = (Map) arrayList3.get(1);
                    Object obj4 = arrayList3.get(2);
                    if (obj4 != null) {
                        qVar = q.a((ArrayList) obj4);
                    }
                    obj3.f1536c = qVar;
                    Object obj5 = arrayList3.get(3);
                    if (obj5 == null) {
                        i3 = 0;
                    } else {
                        i3 = V.h(3)[((Integer) obj5).intValue()];
                    }
                    obj3.d = i3;
                    Object obj6 = arrayList3.get(4);
                    if (obj6 != null) {
                        i4 = V.h(3)[((Integer) obj6).intValue()];
                    }
                    obj3.f1537e = i4;
                    return obj3;
                }
                throw new IllegalStateException("Nonnull field \"path\" is null.");
            case -125:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                ?? obj7 = new Object();
                String str2 = (String) arrayList4.get(0);
                if (str2 != null) {
                    obj7.f1541a = str2;
                    Object obj8 = arrayList4.get(1);
                    if (obj8 != null) {
                        sVar = s.a((ArrayList) obj8);
                    }
                    if (sVar != null) {
                        obj7.f1542b = sVar;
                        String str3 = (String) arrayList4.get(2);
                        if (str3 != null) {
                            obj7.f1543c = str3;
                            return obj7;
                        }
                        throw new IllegalStateException("Nonnull field \"databaseURL\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"settings\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"appName\" is null.");
            case -124:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                ?? obj9 = new Object();
                int i6 = V.h(3)[((Integer) arrayList5.get(0)).intValue()];
                if (i6 != 0) {
                    obj9.f1546a = i6;
                    Object obj10 = arrayList5.get(1);
                    if (obj10 == null) {
                        a3 = null;
                    } else {
                        a3 = r.a((ArrayList) obj10);
                    }
                    if (a3 != null) {
                        obj9.f1547b = a3;
                        Object obj11 = arrayList5.get(2);
                        if (obj11 == null) {
                            valueOf = null;
                        } else {
                            if (obj11 instanceof Integer) {
                                longValue = ((Integer) obj11).intValue();
                            } else {
                                longValue = ((Long) obj11).longValue();
                            }
                            valueOf = Long.valueOf(longValue);
                        }
                        if (valueOf != null) {
                            obj9.f1548c = valueOf;
                            Object obj12 = arrayList5.get(3);
                            if (obj12 != null) {
                                if (obj12 instanceof Integer) {
                                    longValue2 = ((Integer) obj12).intValue();
                                } else {
                                    longValue2 = ((Long) obj12).longValue();
                                }
                                l4 = Long.valueOf(longValue2);
                            }
                            if (l4 != null) {
                                obj9.d = l4;
                                return obj9;
                            }
                            throw new IllegalStateException("Nonnull field \"newIndex\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"oldIndex\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"document\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -123:
                return q.a((ArrayList) e(byteBuffer));
            case -122:
                return r.a((ArrayList) e(byteBuffer));
            case -121:
                return s.a((ArrayList) e(byteBuffer));
            case -120:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                ?? obj13 = new Object();
                int i7 = V.h(3)[((Integer) arrayList6.get(0)).intValue()];
                if (i7 != 0) {
                    obj13.f1558a = i7;
                    int i8 = V.h(3)[((Integer) arrayList6.get(1)).intValue()];
                    if (i8 != 0) {
                        obj13.f1559b = i8;
                        return obj13;
                    }
                    throw new IllegalStateException("Nonnull field \"serverTimestampBehavior\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"source\" is null.");
            case -119:
                ArrayList arrayList7 = (ArrayList) e(byteBuffer);
                ?? obj14 = new Object();
                obj14.f1560a = (List) arrayList7.get(0);
                obj14.f1561b = (List) arrayList7.get(1);
                Object obj15 = arrayList7.get(2);
                if (obj15 == null) {
                    valueOf2 = null;
                } else {
                    if (obj15 instanceof Integer) {
                        longValue3 = ((Integer) obj15).intValue();
                    } else {
                        longValue3 = ((Long) obj15).longValue();
                    }
                    valueOf2 = Long.valueOf(longValue3);
                }
                obj14.f1562c = valueOf2;
                Object obj16 = arrayList7.get(3);
                if (obj16 != null) {
                    if (obj16 instanceof Integer) {
                        longValue4 = ((Integer) obj16).intValue();
                    } else {
                        longValue4 = ((Long) obj16).longValue();
                    }
                    l3 = Long.valueOf(longValue4);
                }
                obj14.d = l3;
                obj14.f1563e = (List) arrayList7.get(4);
                obj14.f1564f = (List) arrayList7.get(5);
                obj14.f1565g = (List) arrayList7.get(6);
                obj14.f1566h = (List) arrayList7.get(7);
                obj14.f1567i = (Map) arrayList7.get(8);
                return obj14;
            case -118:
                ArrayList arrayList8 = (ArrayList) e(byteBuffer);
                ?? obj17 = new Object();
                List list = (List) arrayList8.get(0);
                if (list != null) {
                    obj17.f1568a = list;
                    List list2 = (List) arrayList8.get(1);
                    if (list2 != null) {
                        obj17.f1569b = list2;
                        Object obj18 = arrayList8.get(2);
                        if (obj18 != null) {
                            wVar = w.a((ArrayList) obj18);
                        }
                        if (wVar != null) {
                            obj17.f1570c = wVar;
                            return obj17;
                        }
                        throw new IllegalStateException("Nonnull field \"metadata\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"documentChanges\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"documents\" is null.");
            case -117:
                return w.a((ArrayList) e(byteBuffer));
            case -116:
                ArrayList arrayList9 = (ArrayList) e(byteBuffer);
                ?? obj19 = new Object();
                int i9 = V.h(4)[((Integer) arrayList9.get(0)).intValue()];
                if (i9 != 0) {
                    obj19.f1573a = i9;
                    String str4 = (String) arrayList9.get(1);
                    if (str4 != null) {
                        obj19.f1574b = str4;
                        obj19.f1575c = (Map) arrayList9.get(2);
                        Object obj20 = arrayList9.get(3);
                        if (obj20 != null) {
                            qVar2 = q.a((ArrayList) obj20);
                        }
                        obj19.d = qVar2;
                        return obj19;
                    }
                    throw new IllegalStateException("Nonnull field \"path\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            default:
                return super.f(b3, byteBuffer);
        }
    }

    @Override // S1.c, M1.r
    public final void k(M1.q qVar, Object obj) {
        Integer valueOf;
        Integer valueOf2;
        ArrayList b3;
        Integer valueOf3;
        Object obj2 = null;
        if (obj instanceof i) {
            qVar.write(128);
            i iVar = (i) obj;
            iVar.getClass();
            ArrayList arrayList = new ArrayList(2);
            int i3 = iVar.f1529a;
            if (i3 != 0) {
                obj2 = Integer.valueOf(V.g(i3));
            }
            arrayList.add(obj2);
            arrayList.add(iVar.f1530b);
            k(qVar, arrayList);
        } else if (obj instanceof j) {
            qVar.write(129);
            j jVar = (j) obj;
            jVar.getClass();
            ArrayList arrayList2 = new ArrayList(3);
            int i4 = jVar.f1531a;
            if (i4 != 0) {
                obj2 = Integer.valueOf(V.g(i4));
            }
            arrayList2.add(obj2);
            arrayList2.add(jVar.f1532b);
            arrayList2.add(jVar.f1533c);
            k(qVar, arrayList2);
        } else if (obj instanceof k) {
            qVar.write(130);
            k kVar = (k) obj;
            kVar.getClass();
            ArrayList arrayList3 = new ArrayList(5);
            arrayList3.add(kVar.f1534a);
            arrayList3.add(kVar.f1535b);
            q qVar2 = kVar.f1536c;
            if (qVar2 == null) {
                b3 = null;
            } else {
                b3 = qVar2.b();
            }
            arrayList3.add(b3);
            int i5 = kVar.d;
            if (i5 == 0) {
                valueOf3 = null;
            } else {
                valueOf3 = Integer.valueOf(V.g(i5));
            }
            arrayList3.add(valueOf3);
            int i6 = kVar.f1537e;
            if (i6 != 0) {
                obj2 = Integer.valueOf(V.g(i6));
            }
            arrayList3.add(obj2);
            k(qVar, arrayList3);
        } else if (obj instanceof n) {
            qVar.write(131);
            n nVar = (n) obj;
            nVar.getClass();
            ArrayList arrayList4 = new ArrayList(3);
            arrayList4.add(nVar.f1541a);
            s sVar = nVar.f1542b;
            if (sVar != null) {
                obj2 = sVar.b();
            }
            arrayList4.add(obj2);
            arrayList4.add(nVar.f1543c);
            k(qVar, arrayList4);
        } else if (obj instanceof p) {
            qVar.write(132);
            k(qVar, ((p) obj).a());
        } else if (obj instanceof q) {
            qVar.write(133);
            k(qVar, ((q) obj).b());
        } else if (obj instanceof r) {
            qVar.write(134);
            k(qVar, ((r) obj).b());
        } else if (obj instanceof s) {
            qVar.write(135);
            k(qVar, ((s) obj).b());
        } else if (obj instanceof t) {
            qVar.write(136);
            t tVar = (t) obj;
            tVar.getClass();
            ArrayList arrayList5 = new ArrayList(2);
            int i7 = tVar.f1558a;
            if (i7 == 0) {
                valueOf2 = null;
            } else {
                valueOf2 = Integer.valueOf(V.g(i7));
            }
            arrayList5.add(valueOf2);
            int i8 = tVar.f1559b;
            if (i8 != 0) {
                obj2 = Integer.valueOf(V.g(i8));
            }
            arrayList5.add(obj2);
            k(qVar, arrayList5);
        } else if (obj instanceof u) {
            qVar.write(137);
            u uVar = (u) obj;
            uVar.getClass();
            ArrayList arrayList6 = new ArrayList(9);
            arrayList6.add(uVar.f1560a);
            arrayList6.add(uVar.f1561b);
            arrayList6.add(uVar.f1562c);
            arrayList6.add(uVar.d);
            arrayList6.add(uVar.f1563e);
            arrayList6.add(uVar.f1564f);
            arrayList6.add(uVar.f1565g);
            arrayList6.add(uVar.f1566h);
            arrayList6.add(uVar.f1567i);
            k(qVar, arrayList6);
        } else if (obj instanceof v) {
            qVar.write(138);
            v vVar = (v) obj;
            vVar.getClass();
            ArrayList arrayList7 = new ArrayList(3);
            arrayList7.add(vVar.f1568a);
            arrayList7.add(vVar.f1569b);
            w wVar = vVar.f1570c;
            if (wVar != null) {
                obj2 = wVar.b();
            }
            arrayList7.add(obj2);
            k(qVar, arrayList7);
        } else if (obj instanceof w) {
            qVar.write(139);
            k(qVar, ((w) obj).b());
        } else if (obj instanceof x) {
            qVar.write(140);
            x xVar = (x) obj;
            xVar.getClass();
            ArrayList arrayList8 = new ArrayList(4);
            int i9 = xVar.f1573a;
            if (i9 == 0) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(V.g(i9));
            }
            arrayList8.add(valueOf);
            arrayList8.add(xVar.f1574b);
            arrayList8.add(xVar.f1575c);
            q qVar3 = xVar.d;
            if (qVar3 != null) {
                obj2 = qVar3.b();
            }
            arrayList8.add(obj2);
            k(qVar, arrayList8);
        } else {
            super.k(qVar, obj);
        }
    }
}
