package Q1;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import y.V;
/* renamed from: Q1.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0099p extends M1.r {

    /* renamed from: e  reason: collision with root package name */
    public static final C0099p f1445e = new C0099p(0);

    /* renamed from: f  reason: collision with root package name */
    public static final C0099p f1446f = new C0099p(1);

    /* renamed from: g  reason: collision with root package name */
    public static final C0099p f1447g = new C0099p(2);

    /* renamed from: h  reason: collision with root package name */
    public static final C0099p f1448h = new C0099p(3);

    /* renamed from: i  reason: collision with root package name */
    public static final C0099p f1449i = new C0099p(4);
    public final /* synthetic */ int d;

    public /* synthetic */ C0099p(int i3) {
        this.d = i3;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [Q1.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, Q1.H] */
    /* JADX WARN: Type inference failed for: r3v5, types: [Q1.A, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object, Q1.H] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object, Q1.H] */
    @Override // M1.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        Object obj;
        Object obj2;
        switch (this.d) {
            case 0:
                switch (b3) {
                    case Byte.MIN_VALUE:
                        return C0096m.a((ArrayList) e(byteBuffer));
                    case -127:
                        return z.a((ArrayList) e(byteBuffer));
                    case -126:
                        ArrayList arrayList = (ArrayList) e(byteBuffer);
                        ?? obj3 = new Object();
                        obj3.f1323a = (String) arrayList.get(0);
                        obj3.f1324b = (String) arrayList.get(1);
                        obj = obj3;
                        break;
                    case -125:
                        return B.a((ArrayList) e(byteBuffer));
                    case -124:
                        return C.a((ArrayList) e(byteBuffer));
                    case -123:
                        return D.a((ArrayList) e(byteBuffer));
                    case -122:
                        return E.a((ArrayList) e(byteBuffer));
                    case -121:
                        return F.a((ArrayList) e(byteBuffer));
                    case -120:
                        return G.a((ArrayList) e(byteBuffer));
                    case -119:
                        ?? obj4 = new Object();
                        String str = (String) ((ArrayList) e(byteBuffer)).get(0);
                        if (str != null) {
                            obj4.f1353a = str;
                            obj = obj4;
                            break;
                        } else {
                            throw new IllegalStateException("Nonnull field \"id\" is null.");
                        }
                    case -118:
                        return I.a((ArrayList) e(byteBuffer));
                    case -117:
                        return J.a((ArrayList) e(byteBuffer));
                    case -116:
                        return K.a((ArrayList) e(byteBuffer));
                    case -115:
                        return L.a((ArrayList) e(byteBuffer));
                    case -114:
                        return M.a((ArrayList) e(byteBuffer));
                    case -113:
                        return N.a((ArrayList) e(byteBuffer));
                    case -112:
                        return O.a((ArrayList) e(byteBuffer));
                    case -111:
                        return P.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b3, byteBuffer);
                }
                return obj;
            case 1:
                switch (b3) {
                    case Byte.MIN_VALUE:
                        return C0096m.a((ArrayList) e(byteBuffer));
                    case -127:
                        return z.a((ArrayList) e(byteBuffer));
                    case -126:
                        ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                        ?? obj5 = new Object();
                        obj5.f1323a = (String) arrayList2.get(0);
                        obj5.f1324b = (String) arrayList2.get(1);
                        obj2 = obj5;
                        break;
                    case -125:
                        return B.a((ArrayList) e(byteBuffer));
                    case -124:
                        return C.a((ArrayList) e(byteBuffer));
                    case -123:
                        return D.a((ArrayList) e(byteBuffer));
                    case -122:
                        return E.a((ArrayList) e(byteBuffer));
                    case -121:
                        return F.a((ArrayList) e(byteBuffer));
                    case -120:
                        return G.a((ArrayList) e(byteBuffer));
                    case -119:
                        ?? obj6 = new Object();
                        String str2 = (String) ((ArrayList) e(byteBuffer)).get(0);
                        if (str2 != null) {
                            obj6.f1353a = str2;
                            obj2 = obj6;
                            break;
                        } else {
                            throw new IllegalStateException("Nonnull field \"id\" is null.");
                        }
                    case -118:
                        return I.a((ArrayList) e(byteBuffer));
                    case -117:
                        return J.a((ArrayList) e(byteBuffer));
                    case -116:
                        return K.a((ArrayList) e(byteBuffer));
                    case -115:
                        return L.a((ArrayList) e(byteBuffer));
                    case -114:
                        return M.a((ArrayList) e(byteBuffer));
                    case -113:
                        return N.a((ArrayList) e(byteBuffer));
                    case -112:
                        return O.a((ArrayList) e(byteBuffer));
                    case -111:
                        return P.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b3, byteBuffer);
                }
                return obj2;
            case 2:
                switch (b3) {
                    case Byte.MIN_VALUE:
                        return C.a((ArrayList) e(byteBuffer));
                    case -127:
                        return D.a((ArrayList) e(byteBuffer));
                    case -126:
                        return I.a((ArrayList) e(byteBuffer));
                    case -125:
                        return L.a((ArrayList) e(byteBuffer));
                    case -124:
                        return M.a((ArrayList) e(byteBuffer));
                    case -123:
                        return N.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b3, byteBuffer);
                }
            case 3:
                if (b3 != Byte.MIN_VALUE) {
                    return super.f(b3, byteBuffer);
                }
                return K.a((ArrayList) e(byteBuffer));
            default:
                switch (b3) {
                    case Byte.MIN_VALUE:
                        return C0096m.a((ArrayList) e(byteBuffer));
                    case -127:
                        return G.a((ArrayList) e(byteBuffer));
                    case -126:
                        ?? obj7 = new Object();
                        String str3 = (String) ((ArrayList) e(byteBuffer)).get(0);
                        if (str3 != null) {
                            obj7.f1353a = str3;
                            return obj7;
                        }
                        throw new IllegalStateException("Nonnull field \"id\" is null.");
                    case -125:
                        return I.a((ArrayList) e(byteBuffer));
                    default:
                        return super.f(b3, byteBuffer);
                }
        }
    }

    @Override // M1.r
    public final void k(M1.q qVar, Object obj) {
        Integer valueOf;
        Integer valueOf2;
        switch (this.d) {
            case 0:
                if (obj instanceof C0096m) {
                    qVar.write(128);
                    k(qVar, ((C0096m) obj).b());
                    return;
                } else if (obj instanceof z) {
                    qVar.write(129);
                    z zVar = (z) obj;
                    zVar.getClass();
                    ArrayList arrayList = new ArrayList(2);
                    int i3 = zVar.f1463a;
                    if (i3 == 0) {
                        valueOf = null;
                    } else {
                        valueOf = Integer.valueOf(V.g(i3));
                    }
                    arrayList.add(valueOf);
                    arrayList.add(zVar.f1464b);
                    k(qVar, arrayList);
                    return;
                } else if (obj instanceof A) {
                    qVar.write(130);
                    A a3 = (A) obj;
                    a3.getClass();
                    ArrayList arrayList2 = new ArrayList(2);
                    arrayList2.add(a3.f1323a);
                    arrayList2.add(a3.f1324b);
                    k(qVar, arrayList2);
                    return;
                } else if (obj instanceof B) {
                    qVar.write(131);
                    k(qVar, ((B) obj).b());
                    return;
                } else if (obj instanceof C) {
                    qVar.write(132);
                    k(qVar, ((C) obj).b());
                    return;
                } else if (obj instanceof D) {
                    qVar.write(133);
                    k(qVar, ((D) obj).b());
                    return;
                } else if (obj instanceof E) {
                    qVar.write(134);
                    k(qVar, ((E) obj).b());
                    return;
                } else if (obj instanceof F) {
                    qVar.write(135);
                    k(qVar, ((F) obj).b());
                    return;
                } else if (obj instanceof G) {
                    qVar.write(136);
                    k(qVar, ((G) obj).b());
                    return;
                } else if (obj instanceof H) {
                    qVar.write(137);
                    H h3 = (H) obj;
                    h3.getClass();
                    ArrayList arrayList3 = new ArrayList(1);
                    arrayList3.add(h3.f1353a);
                    k(qVar, arrayList3);
                    return;
                } else if (obj instanceof I) {
                    qVar.write(138);
                    k(qVar, ((I) obj).b());
                    return;
                } else if (obj instanceof J) {
                    qVar.write(139);
                    J j3 = (J) obj;
                    j3.getClass();
                    ArrayList arrayList4 = new ArrayList(3);
                    arrayList4.add(j3.f1356a);
                    arrayList4.add(j3.f1357b);
                    arrayList4.add(j3.f1358c);
                    k(qVar, arrayList4);
                    return;
                } else if (obj instanceof K) {
                    qVar.write(140);
                    k(qVar, ((K) obj).b());
                    return;
                } else if (obj instanceof L) {
                    qVar.write(141);
                    k(qVar, ((L) obj).b());
                    return;
                } else if (obj instanceof M) {
                    qVar.write(142);
                    k(qVar, ((M) obj).b());
                    return;
                } else if (obj instanceof N) {
                    qVar.write(143);
                    k(qVar, ((N) obj).b());
                    return;
                } else if (obj instanceof O) {
                    qVar.write(144);
                    O o3 = (O) obj;
                    o3.getClass();
                    ArrayList arrayList5 = new ArrayList(4);
                    arrayList5.add(o3.f1379a);
                    arrayList5.add(o3.f1380b);
                    arrayList5.add(o3.f1381c);
                    arrayList5.add(o3.d);
                    k(qVar, arrayList5);
                    return;
                } else if (obj instanceof P) {
                    qVar.write(145);
                    k(qVar, ((P) obj).b());
                    return;
                } else {
                    super.k(qVar, obj);
                    return;
                }
            case 1:
                if (obj instanceof C0096m) {
                    qVar.write(128);
                    k(qVar, ((C0096m) obj).b());
                    return;
                } else if (obj instanceof z) {
                    qVar.write(129);
                    z zVar2 = (z) obj;
                    zVar2.getClass();
                    ArrayList arrayList6 = new ArrayList(2);
                    int i4 = zVar2.f1463a;
                    if (i4 == 0) {
                        valueOf2 = null;
                    } else {
                        valueOf2 = Integer.valueOf(V.g(i4));
                    }
                    arrayList6.add(valueOf2);
                    arrayList6.add(zVar2.f1464b);
                    k(qVar, arrayList6);
                    return;
                } else if (obj instanceof A) {
                    qVar.write(130);
                    A a4 = (A) obj;
                    a4.getClass();
                    ArrayList arrayList7 = new ArrayList(2);
                    arrayList7.add(a4.f1323a);
                    arrayList7.add(a4.f1324b);
                    k(qVar, arrayList7);
                    return;
                } else if (obj instanceof B) {
                    qVar.write(131);
                    k(qVar, ((B) obj).b());
                    return;
                } else if (obj instanceof C) {
                    qVar.write(132);
                    k(qVar, ((C) obj).b());
                    return;
                } else if (obj instanceof D) {
                    qVar.write(133);
                    k(qVar, ((D) obj).b());
                    return;
                } else if (obj instanceof E) {
                    qVar.write(134);
                    k(qVar, ((E) obj).b());
                    return;
                } else if (obj instanceof F) {
                    qVar.write(135);
                    k(qVar, ((F) obj).b());
                    return;
                } else if (obj instanceof G) {
                    qVar.write(136);
                    k(qVar, ((G) obj).b());
                    return;
                } else if (obj instanceof H) {
                    qVar.write(137);
                    H h4 = (H) obj;
                    h4.getClass();
                    ArrayList arrayList8 = new ArrayList(1);
                    arrayList8.add(h4.f1353a);
                    k(qVar, arrayList8);
                    return;
                } else if (obj instanceof I) {
                    qVar.write(138);
                    k(qVar, ((I) obj).b());
                    return;
                } else if (obj instanceof J) {
                    qVar.write(139);
                    J j4 = (J) obj;
                    j4.getClass();
                    ArrayList arrayList9 = new ArrayList(3);
                    arrayList9.add(j4.f1356a);
                    arrayList9.add(j4.f1357b);
                    arrayList9.add(j4.f1358c);
                    k(qVar, arrayList9);
                    return;
                } else if (obj instanceof K) {
                    qVar.write(140);
                    k(qVar, ((K) obj).b());
                    return;
                } else if (obj instanceof L) {
                    qVar.write(141);
                    k(qVar, ((L) obj).b());
                    return;
                } else if (obj instanceof M) {
                    qVar.write(142);
                    k(qVar, ((M) obj).b());
                    return;
                } else if (obj instanceof N) {
                    qVar.write(143);
                    k(qVar, ((N) obj).b());
                    return;
                } else if (obj instanceof O) {
                    qVar.write(144);
                    O o4 = (O) obj;
                    o4.getClass();
                    ArrayList arrayList10 = new ArrayList(4);
                    arrayList10.add(o4.f1379a);
                    arrayList10.add(o4.f1380b);
                    arrayList10.add(o4.f1381c);
                    arrayList10.add(o4.d);
                    k(qVar, arrayList10);
                    return;
                } else if (obj instanceof P) {
                    qVar.write(145);
                    k(qVar, ((P) obj).b());
                    return;
                } else {
                    super.k(qVar, obj);
                    return;
                }
            case 2:
                if (obj instanceof C) {
                    qVar.write(128);
                    k(qVar, ((C) obj).b());
                    return;
                } else if (obj instanceof D) {
                    qVar.write(129);
                    k(qVar, ((D) obj).b());
                    return;
                } else if (obj instanceof I) {
                    qVar.write(130);
                    k(qVar, ((I) obj).b());
                    return;
                } else if (obj instanceof L) {
                    qVar.write(131);
                    k(qVar, ((L) obj).b());
                    return;
                } else if (obj instanceof M) {
                    qVar.write(132);
                    k(qVar, ((M) obj).b());
                    return;
                } else if (obj instanceof N) {
                    qVar.write(133);
                    k(qVar, ((N) obj).b());
                    return;
                } else {
                    super.k(qVar, obj);
                    return;
                }
            case 3:
                if (obj instanceof K) {
                    qVar.write(128);
                    k(qVar, ((K) obj).b());
                    return;
                }
                super.k(qVar, obj);
                return;
            default:
                if (obj instanceof C0096m) {
                    qVar.write(128);
                    k(qVar, ((C0096m) obj).b());
                    return;
                } else if (obj instanceof G) {
                    qVar.write(129);
                    k(qVar, ((G) obj).b());
                    return;
                } else if (obj instanceof H) {
                    qVar.write(130);
                    H h5 = (H) obj;
                    h5.getClass();
                    ArrayList arrayList11 = new ArrayList(1);
                    arrayList11.add(h5.f1353a);
                    k(qVar, arrayList11);
                    return;
                } else if (obj instanceof I) {
                    qVar.write(131);
                    k(qVar, ((I) obj).b());
                    return;
                } else {
                    super.k(qVar, obj);
                    return;
                }
        }
    }
}
