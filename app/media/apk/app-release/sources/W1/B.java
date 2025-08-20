package W1;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class B extends M1.r {
    public static final B d = new Object();

    /* JADX WARN: Type inference failed for: r2v102, types: [java.lang.Object, W1.g0] */
    /* JADX WARN: Type inference failed for: r2v105, types: [java.lang.Object, W1.h0] */
    /* JADX WARN: Type inference failed for: r2v108, types: [java.lang.Object, W1.Y] */
    /* JADX WARN: Type inference failed for: r2v11, types: [W1.L, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v111, types: [W1.c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v115, types: [java.lang.Object, W1.K] */
    /* JADX WARN: Type inference failed for: r2v116, types: [W1.l0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v127, types: [java.lang.Object, W1.j0] */
    /* JADX WARN: Type inference failed for: r2v128, types: [W1.p0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v129, types: [java.lang.Object, W1.u0] */
    /* JADX WARN: Type inference failed for: r2v13, types: [W1.M, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v130, types: [java.lang.Object, W1.w0] */
    /* JADX WARN: Type inference failed for: r2v131, types: [W1.C, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v133, types: [java.lang.Object, W1.I] */
    /* JADX WARN: Type inference failed for: r2v135, types: [W1.D, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v136, types: [W1.E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v138, types: [java.lang.Object, W1.F] */
    /* JADX WARN: Type inference failed for: r2v16, types: [W1.O, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20, types: [W1.Q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v23, types: [W1.T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25, types: [W1.S, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v27, types: [W1.U, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v43, types: [W1.d0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v45, types: [java.lang.Object, W1.Z] */
    /* JADX WARN: Type inference failed for: r2v47, types: [W1.a0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49, types: [W1.m0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v89, types: [W1.n0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v91, types: [W1.t0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v94, types: [java.lang.Object, W1.v0] */
    /* JADX WARN: Type inference failed for: r2v97, types: [W1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v211, types: [java.lang.Object, W1.G] */
    /* JADX WARN: Type inference failed for: r3v233, types: [java.lang.Object, W1.H] */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Object, W1.e0] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, W1.J] */
    /* JADX WARN: Type inference failed for: r3v4, types: [W1.N, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v67, types: [W1.r0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v69, types: [java.lang.Object, W1.V] */
    /* JADX WARN: Type inference failed for: r3v8, types: [W1.P, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [W1.q0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, W1.X] */
    @Override // M1.r
    public final Object f(byte b3, ByteBuffer byteBuffer) {
        switch (b3) {
            case -127:
                Object e3 = e(byteBuffer);
                if (e3 == null) {
                    return null;
                }
                return k0.values()[((Long) e3).intValue()];
            case -126:
                Object e4 = e(byteBuffer);
                if (e4 == null) {
                    return null;
                }
                return s0.values()[((Long) e4).intValue()];
            case -125:
                Object e5 = e(byteBuffer);
                if (e5 == null) {
                    return null;
                }
                return EnumC0154f0.values()[((Long) e5).intValue()];
            case -124:
                Object e6 = e(byteBuffer);
                if (e6 == null) {
                    return null;
                }
                return W.values()[((Long) e6).intValue()];
            case -123:
                Object e7 = e(byteBuffer);
                if (e7 == null) {
                    return null;
                }
                return o0.values()[((Long) e7).intValue()];
            case -122:
                Object e8 = e(byteBuffer);
                if (e8 == null) {
                    return null;
                }
                return i0.values()[((Long) e8).intValue()];
            case -121:
                ArrayList arrayList = (ArrayList) e(byteBuffer);
                ?? obj = new Object();
                Double d3 = (Double) arrayList.get(0);
                if (d3 != null) {
                    obj.f1948a = d3;
                    g0 g0Var = (g0) arrayList.get(1);
                    if (g0Var != null) {
                        obj.f1949b = g0Var;
                        Double d4 = (Double) arrayList.get(2);
                        if (d4 != null) {
                            obj.f1950c = d4;
                            Double d5 = (Double) arrayList.get(3);
                            if (d5 != null) {
                                obj.d = d5;
                                return obj;
                            }
                            throw new IllegalStateException("Nonnull field \"zoom\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"tilt\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"target\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"bearing\" is null.");
            case -120:
                ?? obj2 = new Object();
                Object obj3 = ((ArrayList) e(byteBuffer)).get(0);
                if (obj3 != null) {
                    obj2.f1952a = obj3;
                    return obj2;
                }
                throw new IllegalStateException("Nonnull field \"cameraUpdate\" is null.");
            case -119:
                ?? obj4 = new Object();
                J j3 = (J) ((ArrayList) e(byteBuffer)).get(0);
                if (j3 != null) {
                    obj4.f1953a = j3;
                    return obj4;
                }
                throw new IllegalStateException("Nonnull field \"cameraPosition\" is null.");
            case -118:
                ?? obj5 = new Object();
                g0 g0Var2 = (g0) ((ArrayList) e(byteBuffer)).get(0);
                if (g0Var2 != null) {
                    obj5.f1954a = g0Var2;
                    return obj5;
                }
                throw new IllegalStateException("Nonnull field \"latLng\" is null.");
            case -117:
                ArrayList arrayList2 = (ArrayList) e(byteBuffer);
                ?? obj6 = new Object();
                h0 h0Var = (h0) arrayList2.get(0);
                if (h0Var != null) {
                    obj6.f1955a = h0Var;
                    Double d6 = (Double) arrayList2.get(1);
                    if (d6 != null) {
                        obj6.f1956b = d6;
                        return obj6;
                    }
                    throw new IllegalStateException("Nonnull field \"padding\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"bounds\" is null.");
            case -116:
                ArrayList arrayList3 = (ArrayList) e(byteBuffer);
                ?? obj7 = new Object();
                g0 g0Var3 = (g0) arrayList3.get(0);
                if (g0Var3 != null) {
                    obj7.f1957a = g0Var3;
                    Double d7 = (Double) arrayList3.get(1);
                    if (d7 != null) {
                        obj7.f1958b = d7;
                        return obj7;
                    }
                    throw new IllegalStateException("Nonnull field \"zoom\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"latLng\" is null.");
            case -115:
                ArrayList arrayList4 = (ArrayList) e(byteBuffer);
                ?? obj8 = new Object();
                Double d8 = (Double) arrayList4.get(0);
                if (d8 != null) {
                    obj8.f1959a = d8;
                    Double d9 = (Double) arrayList4.get(1);
                    if (d9 != null) {
                        obj8.f1960b = d9;
                        return obj8;
                    }
                    throw new IllegalStateException("Nonnull field \"dy\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"dx\" is null.");
            case -114:
                ArrayList arrayList5 = (ArrayList) e(byteBuffer);
                ?? obj9 = new Object();
                Double d10 = (Double) arrayList5.get(0);
                if (d10 != null) {
                    obj9.f1962a = d10;
                    obj9.f1963b = (C0144a0) arrayList5.get(1);
                    return obj9;
                }
                throw new IllegalStateException("Nonnull field \"amount\" is null.");
            case -113:
                ?? obj10 = new Object();
                Boolean bool = (Boolean) ((ArrayList) e(byteBuffer)).get(0);
                if (bool != null) {
                    obj10.f1961a = bool;
                    return obj10;
                }
                throw new IllegalStateException("Nonnull field \"out\" is null.");
            case -112:
                ?? obj11 = new Object();
                Double d11 = (Double) ((ArrayList) e(byteBuffer)).get(0);
                if (d11 != null) {
                    obj11.f1964a = d11;
                    return obj11;
                }
                throw new IllegalStateException("Nonnull field \"zoom\" is null.");
            case -111:
                ArrayList arrayList6 = (ArrayList) e(byteBuffer);
                ?? obj12 = new Object();
                Boolean bool2 = (Boolean) arrayList6.get(0);
                if (bool2 != null) {
                    obj12.f1970a = bool2;
                    Long l3 = (Long) arrayList6.get(1);
                    if (l3 != null) {
                        obj12.f1971b = l3;
                        Long l4 = (Long) arrayList6.get(2);
                        if (l4 != null) {
                            obj12.f1972c = l4;
                            Boolean bool3 = (Boolean) arrayList6.get(3);
                            if (bool3 != null) {
                                obj12.d = bool3;
                                Long l5 = (Long) arrayList6.get(4);
                                if (l5 != null) {
                                    obj12.f1973e = l5;
                                    Double d12 = (Double) arrayList6.get(5);
                                    if (d12 != null) {
                                        obj12.f1974f = d12;
                                        g0 g0Var4 = (g0) arrayList6.get(6);
                                        if (g0Var4 != null) {
                                            obj12.f1975g = g0Var4;
                                            Double d13 = (Double) arrayList6.get(7);
                                            if (d13 != null) {
                                                obj12.f1976h = d13;
                                                String str = (String) arrayList6.get(8);
                                                if (str != null) {
                                                    obj12.f1977i = str;
                                                    return obj12;
                                                }
                                                throw new IllegalStateException("Nonnull field \"circleId\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"radius\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"center\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"strokeWidth\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"visible\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"strokeColor\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"fillColor\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"consumeTapEvents\" is null.");
            case -110:
                ?? obj13 = new Object();
                Map map = (Map) ((ArrayList) e(byteBuffer)).get(0);
                if (map != null) {
                    obj13.f2008a = map;
                    return obj13;
                }
                throw new IllegalStateException("Nonnull field \"json\" is null.");
            case -109:
                ?? obj14 = new Object();
                String str2 = (String) ((ArrayList) e(byteBuffer)).get(0);
                if (str2 != null) {
                    obj14.f1981a = str2;
                    return obj14;
                }
                throw new IllegalStateException("Nonnull field \"identifier\" is null.");
            case -108:
                ArrayList arrayList7 = (ArrayList) e(byteBuffer);
                ?? obj15 = new Object();
                Double d14 = (Double) arrayList7.get(0);
                if (d14 != null) {
                    obj15.f1985a = d14;
                    Double d15 = (Double) arrayList7.get(1);
                    if (d15 != null) {
                        obj15.f1986b = d15;
                        return obj15;
                    }
                    throw new IllegalStateException("Nonnull field \"y\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"x\" is null.");
            case -107:
                ArrayList arrayList8 = (ArrayList) e(byteBuffer);
                ?? obj16 = new Object();
                obj16.f2010a = (String) arrayList8.get(0);
                obj16.f2011b = (String) arrayList8.get(1);
                C0144a0 c0144a0 = (C0144a0) arrayList8.get(2);
                if (c0144a0 != null) {
                    obj16.f2012c = c0144a0;
                    return obj16;
                }
                throw new IllegalStateException("Nonnull field \"anchor\" is null.");
            case -106:
                ArrayList arrayList9 = (ArrayList) e(byteBuffer);
                ?? obj17 = new Object();
                Double d16 = (Double) arrayList9.get(0);
                if (d16 != null) {
                    obj17.f2119a = d16;
                    C0144a0 c0144a02 = (C0144a0) arrayList9.get(1);
                    if (c0144a02 != null) {
                        obj17.f2120b = c0144a02;
                        Boolean bool4 = (Boolean) arrayList9.get(2);
                        if (bool4 != null) {
                            obj17.f2121c = bool4;
                            Boolean bool5 = (Boolean) arrayList9.get(3);
                            if (bool5 != null) {
                                obj17.d = bool5;
                                Boolean bool6 = (Boolean) arrayList9.get(4);
                                if (bool6 != null) {
                                    obj17.f2122e = bool6;
                                    C c3 = (C) arrayList9.get(5);
                                    if (c3 != null) {
                                        obj17.f2123f = c3;
                                        C0152e0 c0152e0 = (C0152e0) arrayList9.get(6);
                                        if (c0152e0 != null) {
                                            obj17.f2124g = c0152e0;
                                            g0 g0Var5 = (g0) arrayList9.get(7);
                                            if (g0Var5 != null) {
                                                obj17.f2125h = g0Var5;
                                                Double d17 = (Double) arrayList9.get(8);
                                                if (d17 != null) {
                                                    obj17.f2126i = d17;
                                                    Boolean bool7 = (Boolean) arrayList9.get(9);
                                                    if (bool7 != null) {
                                                        obj17.f2127j = bool7;
                                                        Double d18 = (Double) arrayList9.get(10);
                                                        if (d18 != null) {
                                                            obj17.f2128k = d18;
                                                            String str3 = (String) arrayList9.get(11);
                                                            if (str3 != null) {
                                                                obj17.f2129l = str3;
                                                                obj17.f2130m = (String) arrayList9.get(12);
                                                                return obj17;
                                                            }
                                                            throw new IllegalStateException("Nonnull field \"markerId\" is null.");
                                                        }
                                                        throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"rotation\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"position\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"infoWindow\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"icon\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"flat\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"draggable\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"consumeTapEvents\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"anchor\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"alpha\" is null.");
            case -105:
                ArrayList arrayList10 = (ArrayList) e(byteBuffer);
                ?? obj18 = new Object();
                String str4 = (String) arrayList10.get(0);
                if (str4 != null) {
                    obj18.f2145a = str4;
                    Boolean bool8 = (Boolean) arrayList10.get(1);
                    if (bool8 != null) {
                        obj18.f2146b = bool8;
                        Long l6 = (Long) arrayList10.get(2);
                        if (l6 != null) {
                            obj18.f2147c = l6;
                            Boolean bool9 = (Boolean) arrayList10.get(3);
                            if (bool9 != null) {
                                obj18.d = bool9;
                                List list = (List) arrayList10.get(4);
                                if (list != null) {
                                    obj18.f2148e = list;
                                    List list2 = (List) arrayList10.get(5);
                                    if (list2 != null) {
                                        obj18.f2149f = list2;
                                        Boolean bool10 = (Boolean) arrayList10.get(6);
                                        if (bool10 != null) {
                                            obj18.f2150g = bool10;
                                            Long l7 = (Long) arrayList10.get(7);
                                            if (l7 != null) {
                                                obj18.f2151h = l7;
                                                Long l8 = (Long) arrayList10.get(8);
                                                if (l8 != null) {
                                                    obj18.f2152i = l8;
                                                    Long l9 = (Long) arrayList10.get(9);
                                                    if (l9 != null) {
                                                        obj18.f2153j = l9;
                                                        return obj18;
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"strokeWidth\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"strokeColor\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"holes\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"points\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"geodesic\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"fillColor\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"consumesTapEvents\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"polygonId\" is null.");
            case -104:
                ArrayList arrayList11 = (ArrayList) e(byteBuffer);
                ?? obj19 = new Object();
                String str5 = (String) arrayList11.get(0);
                if (str5 != null) {
                    obj19.f2156a = str5;
                    Boolean bool11 = (Boolean) arrayList11.get(1);
                    if (bool11 != null) {
                        obj19.f2157b = bool11;
                        Long l10 = (Long) arrayList11.get(2);
                        if (l10 != null) {
                            obj19.f2158c = l10;
                            Boolean bool12 = (Boolean) arrayList11.get(3);
                            if (bool12 != null) {
                                obj19.d = bool12;
                                EnumC0154f0 enumC0154f0 = (EnumC0154f0) arrayList11.get(4);
                                if (enumC0154f0 != null) {
                                    obj19.f2159e = enumC0154f0;
                                    List list3 = (List) arrayList11.get(5);
                                    if (list3 != null) {
                                        obj19.f2160f = list3;
                                        List list4 = (List) arrayList11.get(6);
                                        if (list4 != null) {
                                            obj19.f2161g = list4;
                                            V v3 = (V) arrayList11.get(7);
                                            if (v3 != null) {
                                                obj19.f2162h = v3;
                                                V v4 = (V) arrayList11.get(8);
                                                if (v4 != null) {
                                                    obj19.f2163i = v4;
                                                    Boolean bool13 = (Boolean) arrayList11.get(9);
                                                    if (bool13 != null) {
                                                        obj19.f2164j = bool13;
                                                        Long l11 = (Long) arrayList11.get(10);
                                                        if (l11 != null) {
                                                            obj19.f2165k = l11;
                                                            Long l12 = (Long) arrayList11.get(11);
                                                            if (l12 != null) {
                                                                obj19.f2166l = l12;
                                                                return obj19;
                                                            }
                                                            throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                                                        }
                                                        throw new IllegalStateException("Nonnull field \"width\" is null.");
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"endCap\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"startCap\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"points\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"patterns\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"jointType\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"geodesic\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"color\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"consumesTapEvents\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"polylineId\" is null.");
            case -103:
                ArrayList arrayList12 = (ArrayList) e(byteBuffer);
                ?? obj20 = new Object();
                W w3 = (W) arrayList12.get(0);
                if (w3 != null) {
                    obj20.f1965a = w3;
                    obj20.f1966b = (C) arrayList12.get(1);
                    obj20.f1967c = (Double) arrayList12.get(2);
                    return obj20;
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -102:
                ArrayList arrayList13 = (ArrayList) e(byteBuffer);
                ?? obj21 = new Object();
                o0 o0Var = (o0) arrayList13.get(0);
                if (o0Var != null) {
                    obj21.f2131a = o0Var;
                    obj21.f2132b = (Double) arrayList13.get(1);
                    return obj21;
                }
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            case -101:
                ArrayList arrayList14 = (ArrayList) e(byteBuffer);
                ?? obj22 = new Object();
                Long l13 = (Long) arrayList14.get(0);
                if (l13 != null) {
                    obj22.f2176a = l13;
                    Long l14 = (Long) arrayList14.get(1);
                    if (l14 != null) {
                        obj22.f2177b = l14;
                        obj22.f2178c = (byte[]) arrayList14.get(2);
                        return obj22;
                    }
                    throw new IllegalStateException("Nonnull field \"height\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"width\" is null.");
            case -100:
                ArrayList arrayList15 = (ArrayList) e(byteBuffer);
                ?? obj23 = new Object();
                String str6 = (String) arrayList15.get(0);
                if (str6 != null) {
                    obj23.f2190a = str6;
                    Boolean bool14 = (Boolean) arrayList15.get(1);
                    if (bool14 != null) {
                        obj23.f2191b = bool14;
                        Double d19 = (Double) arrayList15.get(2);
                        if (d19 != null) {
                            obj23.f2192c = d19;
                            Long l15 = (Long) arrayList15.get(3);
                            if (l15 != null) {
                                obj23.d = l15;
                                Boolean bool15 = (Boolean) arrayList15.get(4);
                                if (bool15 != null) {
                                    obj23.f2193e = bool15;
                                    Long l16 = (Long) arrayList15.get(5);
                                    if (l16 != null) {
                                        obj23.f2194f = l16;
                                        return obj23;
                                    }
                                    throw new IllegalStateException("Nonnull field \"tileSize\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"visible\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"transparency\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"fadeIn\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"tileOverlayId\" is null.");
            case -99:
                ArrayList arrayList16 = (ArrayList) e(byteBuffer);
                ?? obj24 = new Object();
                Double d20 = (Double) arrayList16.get(0);
                if (d20 != null) {
                    obj24.f1990a = d20;
                    Double d21 = (Double) arrayList16.get(1);
                    if (d21 != null) {
                        obj24.f1991b = d21;
                        Double d22 = (Double) arrayList16.get(2);
                        if (d22 != null) {
                            obj24.f1992c = d22;
                            Double d23 = (Double) arrayList16.get(3);
                            if (d23 != null) {
                                obj24.d = d23;
                                return obj24;
                            }
                            throw new IllegalStateException("Nonnull field \"right\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"left\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"bottom\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"top\" is null.");
            case -98:
                ArrayList arrayList17 = (ArrayList) e(byteBuffer);
                ?? obj25 = new Object();
                Double d24 = (Double) arrayList17.get(0);
                if (d24 != null) {
                    obj25.f2037a = d24;
                    Double d25 = (Double) arrayList17.get(1);
                    if (d25 != null) {
                        obj25.f2038b = d25;
                        return obj25;
                    }
                    throw new IllegalStateException("Nonnull field \"longitude\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"latitude\" is null.");
            case -97:
                ArrayList arrayList18 = (ArrayList) e(byteBuffer);
                ?? obj26 = new Object();
                g0 g0Var6 = (g0) arrayList18.get(0);
                if (g0Var6 != null) {
                    obj26.f2041a = g0Var6;
                    g0 g0Var7 = (g0) arrayList18.get(1);
                    if (g0Var7 != null) {
                        obj26.f2042b = g0Var7;
                        return obj26;
                    }
                    throw new IllegalStateException("Nonnull field \"southwest\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"northeast\" is null.");
            case -96:
                ArrayList arrayList19 = (ArrayList) e(byteBuffer);
                ?? obj27 = new Object();
                String str7 = (String) arrayList19.get(0);
                if (str7 != null) {
                    obj27.f1978a = str7;
                    g0 g0Var8 = (g0) arrayList19.get(1);
                    if (g0Var8 != null) {
                        obj27.f1979b = g0Var8;
                        h0 h0Var2 = (h0) arrayList19.get(2);
                        if (h0Var2 != null) {
                            obj27.f1980c = h0Var2;
                            List list5 = (List) arrayList19.get(3);
                            if (list5 != null) {
                                obj27.d = list5;
                                return obj27;
                            }
                            throw new IllegalStateException("Nonnull field \"markerIds\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"bounds\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"position\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"clusterManagerId\" is null.");
            case -95:
                ArrayList arrayList20 = (ArrayList) e(byteBuffer);
                ?? obj28 = new Object();
                String str8 = (String) arrayList20.get(0);
                if (str8 != null) {
                    obj28.f1993a = str8;
                    C c4 = (C) arrayList20.get(1);
                    if (c4 != null) {
                        obj28.f1994b = c4;
                        obj28.f1995c = (g0) arrayList20.get(2);
                        obj28.d = (h0) arrayList20.get(3);
                        obj28.f1996e = (Double) arrayList20.get(4);
                        obj28.f1997f = (Double) arrayList20.get(5);
                        obj28.f1998g = (C0144a0) arrayList20.get(6);
                        Double d26 = (Double) arrayList20.get(7);
                        if (d26 != null) {
                            obj28.f1999h = d26;
                            Double d27 = (Double) arrayList20.get(8);
                            if (d27 != null) {
                                obj28.f2000i = d27;
                                Long l17 = (Long) arrayList20.get(9);
                                if (l17 != null) {
                                    obj28.f2001j = l17;
                                    Boolean bool16 = (Boolean) arrayList20.get(10);
                                    if (bool16 != null) {
                                        obj28.f2002k = bool16;
                                        Boolean bool17 = (Boolean) arrayList20.get(11);
                                        if (bool17 != null) {
                                            obj28.f2003l = bool17;
                                            return obj28;
                                        }
                                        throw new IllegalStateException("Nonnull field \"clickable\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"visible\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"bearing\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"transparency\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"image\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"groundOverlayId\" is null.");
            case -94:
                ?? obj29 = new Object();
                obj29.f1951a = (h0) ((ArrayList) e(byteBuffer)).get(0);
                return obj29;
            case -93:
                ArrayList arrayList21 = (ArrayList) e(byteBuffer);
                ?? obj30 = new Object();
                J j4 = (J) arrayList21.get(0);
                if (j4 != null) {
                    obj30.f2107a = j4;
                    j0 j0Var = (j0) arrayList21.get(1);
                    if (j0Var != null) {
                        obj30.f2108b = j0Var;
                        List list6 = (List) arrayList21.get(2);
                        if (list6 != null) {
                            obj30.f2109c = list6;
                            List list7 = (List) arrayList21.get(3);
                            if (list7 != null) {
                                obj30.d = list7;
                                List list8 = (List) arrayList21.get(4);
                                if (list8 != null) {
                                    obj30.f2110e = list8;
                                    List list9 = (List) arrayList21.get(5);
                                    if (list9 != null) {
                                        obj30.f2111f = list9;
                                        List list10 = (List) arrayList21.get(6);
                                        if (list10 != null) {
                                            obj30.f2112g = list10;
                                            List list11 = (List) arrayList21.get(7);
                                            if (list11 != null) {
                                                obj30.f2113h = list11;
                                                List list12 = (List) arrayList21.get(8);
                                                if (list12 != null) {
                                                    obj30.f2114i = list12;
                                                    List list13 = (List) arrayList21.get(9);
                                                    if (list13 != null) {
                                                        obj30.f2115j = list13;
                                                        return obj30;
                                                    }
                                                    throw new IllegalStateException("Nonnull field \"initialGroundOverlays\" is null.");
                                                }
                                                throw new IllegalStateException("Nonnull field \"initialClusterManagers\" is null.");
                                            }
                                            throw new IllegalStateException("Nonnull field \"initialTileOverlays\" is null.");
                                        }
                                        throw new IllegalStateException("Nonnull field \"initialHeatmaps\" is null.");
                                    }
                                    throw new IllegalStateException("Nonnull field \"initialPolylines\" is null.");
                                }
                                throw new IllegalStateException("Nonnull field \"initialPolygons\" is null.");
                            }
                            throw new IllegalStateException("Nonnull field \"initialMarkers\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"initialCircles\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"mapConfiguration\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"initialCameraPosition\" is null.");
            case -92:
                ArrayList arrayList22 = (ArrayList) e(byteBuffer);
                ?? obj31 = new Object();
                obj31.f2085a = (Boolean) arrayList22.get(0);
                obj31.f2086b = (K) arrayList22.get(1);
                obj31.f2087c = (k0) arrayList22.get(2);
                obj31.d = (w0) arrayList22.get(3);
                obj31.f2088e = (Boolean) arrayList22.get(4);
                obj31.f2089f = (Boolean) arrayList22.get(5);
                obj31.f2090g = (Boolean) arrayList22.get(6);
                obj31.f2091h = (Boolean) arrayList22.get(7);
                obj31.f2092i = (Boolean) arrayList22.get(8);
                obj31.f2093j = (Boolean) arrayList22.get(9);
                obj31.f2094k = (Boolean) arrayList22.get(10);
                obj31.f2095l = (Boolean) arrayList22.get(11);
                obj31.f2096m = (Boolean) arrayList22.get(12);
                obj31.f2097n = (C0146b0) arrayList22.get(13);
                obj31.f2098o = (Boolean) arrayList22.get(14);
                obj31.f2099p = (Boolean) arrayList22.get(15);
                obj31.f2100q = (Boolean) arrayList22.get(16);
                obj31.f2101r = (Boolean) arrayList22.get(17);
                obj31.f2102s = (String) arrayList22.get(18);
                obj31.f2103t = (String) arrayList22.get(19);
                return obj31;
            case -91:
                ArrayList arrayList23 = (ArrayList) e(byteBuffer);
                ?? obj32 = new Object();
                Long l18 = (Long) arrayList23.get(0);
                if (l18 != null) {
                    obj32.f2143a = l18;
                    Long l19 = (Long) arrayList23.get(1);
                    if (l19 != null) {
                        obj32.f2144b = l19;
                        return obj32;
                    }
                    throw new IllegalStateException("Nonnull field \"y\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"x\" is null.");
            case -90:
                ArrayList arrayList24 = (ArrayList) e(byteBuffer);
                ?? obj33 = new Object();
                Boolean bool18 = (Boolean) arrayList24.get(0);
                if (bool18 != null) {
                    obj33.f2179a = bool18;
                    Boolean bool19 = (Boolean) arrayList24.get(1);
                    if (bool19 != null) {
                        obj33.f2180b = bool19;
                        Double d28 = (Double) arrayList24.get(2);
                        if (d28 != null) {
                            obj33.f2181c = d28;
                            Double d29 = (Double) arrayList24.get(3);
                            if (d29 != null) {
                                obj33.d = d29;
                                return obj33;
                            }
                            throw new IllegalStateException("Nonnull field \"zIndex\" is null.");
                        }
                        throw new IllegalStateException("Nonnull field \"transparency\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"fadeIn\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"visible\" is null.");
            case -89:
                ArrayList arrayList25 = (ArrayList) e(byteBuffer);
                ?? obj34 = new Object();
                obj34.f2197a = (Double) arrayList25.get(0);
                obj34.f2198b = (Double) arrayList25.get(1);
                return obj34;
            case -88:
                ?? obj35 = new Object();
                Object obj36 = ((ArrayList) e(byteBuffer)).get(0);
                if (obj36 != null) {
                    obj35.f1920a = obj36;
                    return obj35;
                }
                throw new IllegalStateException("Nonnull field \"bitmap\" is null.");
            case -87:
                ?? obj37 = new Object();
                obj37.f1947a = (Double) ((ArrayList) e(byteBuffer)).get(0);
                return obj37;
            case -86:
                ArrayList arrayList26 = (ArrayList) e(byteBuffer);
                ?? obj38 = new Object();
                byte[] bArr = (byte[]) arrayList26.get(0);
                if (bArr != null) {
                    obj38.f1941a = bArr;
                    obj38.f1942b = (C0144a0) arrayList26.get(1);
                    return obj38;
                }
                throw new IllegalStateException("Nonnull field \"byteData\" is null.");
            case -85:
                ArrayList arrayList27 = (ArrayList) e(byteBuffer);
                ?? obj39 = new Object();
                String str9 = (String) arrayList27.get(0);
                if (str9 != null) {
                    obj39.f1926a = str9;
                    obj39.f1927b = (String) arrayList27.get(1);
                    return obj39;
                }
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            case -84:
                ArrayList arrayList28 = (ArrayList) e(byteBuffer);
                ?? obj40 = new Object();
                String str10 = (String) arrayList28.get(0);
                if (str10 != null) {
                    obj40.f1929a = str10;
                    Double d30 = (Double) arrayList28.get(1);
                    if (d30 != null) {
                        obj40.f1930b = d30;
                        obj40.f1931c = (C0144a0) arrayList28.get(2);
                        return obj40;
                    }
                    throw new IllegalStateException("Nonnull field \"scale\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            case -83:
                ArrayList arrayList29 = (ArrayList) e(byteBuffer);
                ?? obj41 = new Object();
                String str11 = (String) arrayList29.get(0);
                if (str11 != null) {
                    obj41.f1932a = str11;
                    i0 i0Var = (i0) arrayList29.get(1);
                    if (i0Var != null) {
                        obj41.f1933b = i0Var;
                        Double d31 = (Double) arrayList29.get(2);
                        if (d31 != null) {
                            obj41.f1934c = d31;
                            obj41.d = (Double) arrayList29.get(3);
                            obj41.f1935e = (Double) arrayList29.get(4);
                            return obj41;
                        }
                        throw new IllegalStateException("Nonnull field \"imagePixelRatio\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"bitmapScaling\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"assetName\" is null.");
            case -82:
                ArrayList arrayList30 = (ArrayList) e(byteBuffer);
                ?? obj42 = new Object();
                byte[] bArr2 = (byte[]) arrayList30.get(0);
                if (bArr2 != null) {
                    obj42.f1943a = bArr2;
                    i0 i0Var2 = (i0) arrayList30.get(1);
                    if (i0Var2 != null) {
                        obj42.f1944b = i0Var2;
                        Double d32 = (Double) arrayList30.get(2);
                        if (d32 != null) {
                            obj42.f1945c = d32;
                            obj42.d = (Double) arrayList30.get(3);
                            obj42.f1946e = (Double) arrayList30.get(4);
                            return obj42;
                        }
                        throw new IllegalStateException("Nonnull field \"imagePixelRatio\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"bitmapScaling\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"byteData\" is null.");
            default:
                return super.f(b3, byteBuffer);
        }
    }

    @Override // M1.r
    public final void k(M1.q qVar, Object obj) {
        Object obj2 = null;
        if (obj instanceof k0) {
            qVar.write(129);
            if (obj != null) {
                obj2 = Integer.valueOf(((k0) obj).f2105a);
            }
            k(qVar, obj2);
        } else if (obj instanceof s0) {
            qVar.write(130);
            if (obj != null) {
                obj2 = Integer.valueOf(((s0) obj).f2172a);
            }
            k(qVar, obj2);
        } else if (obj instanceof EnumC0154f0) {
            qVar.write(131);
            if (obj != null) {
                obj2 = Integer.valueOf(((EnumC0154f0) obj).f2020a);
            }
            k(qVar, obj2);
        } else if (obj instanceof W) {
            qVar.write(132);
            if (obj != null) {
                obj2 = Integer.valueOf(((W) obj).f1969a);
            }
            k(qVar, obj2);
        } else if (obj instanceof o0) {
            qVar.write(133);
            if (obj != null) {
                obj2 = Integer.valueOf(((o0) obj).f2140a);
            }
            k(qVar, obj2);
        } else if (obj instanceof i0) {
            qVar.write(134);
            if (obj != null) {
                obj2 = Integer.valueOf(((i0) obj).f2081a);
            }
            k(qVar, obj2);
        } else if (obj instanceof J) {
            qVar.write(135);
            J j3 = (J) obj;
            j3.getClass();
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(j3.f1948a);
            arrayList.add(j3.f1949b);
            arrayList.add(j3.f1950c);
            arrayList.add(j3.d);
            k(qVar, arrayList);
        } else if (obj instanceof L) {
            qVar.write(136);
            L l3 = (L) obj;
            l3.getClass();
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(l3.f1952a);
            k(qVar, arrayList2);
        } else if (obj instanceof M) {
            qVar.write(137);
            M m3 = (M) obj;
            m3.getClass();
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(m3.f1953a);
            k(qVar, arrayList3);
        } else if (obj instanceof N) {
            qVar.write(138);
            N n3 = (N) obj;
            n3.getClass();
            ArrayList arrayList4 = new ArrayList(1);
            arrayList4.add(n3.f1954a);
            k(qVar, arrayList4);
        } else if (obj instanceof O) {
            qVar.write(139);
            O o3 = (O) obj;
            o3.getClass();
            ArrayList arrayList5 = new ArrayList(2);
            arrayList5.add(o3.f1955a);
            arrayList5.add(o3.f1956b);
            k(qVar, arrayList5);
        } else if (obj instanceof P) {
            qVar.write(140);
            P p3 = (P) obj;
            p3.getClass();
            ArrayList arrayList6 = new ArrayList(2);
            arrayList6.add(p3.f1957a);
            arrayList6.add(p3.f1958b);
            k(qVar, arrayList6);
        } else if (obj instanceof Q) {
            qVar.write(141);
            Q q3 = (Q) obj;
            q3.getClass();
            ArrayList arrayList7 = new ArrayList(2);
            arrayList7.add(q3.f1959a);
            arrayList7.add(q3.f1960b);
            k(qVar, arrayList7);
        } else if (obj instanceof T) {
            qVar.write(142);
            T t2 = (T) obj;
            t2.getClass();
            ArrayList arrayList8 = new ArrayList(2);
            arrayList8.add(t2.f1962a);
            arrayList8.add(t2.f1963b);
            k(qVar, arrayList8);
        } else if (obj instanceof S) {
            qVar.write(143);
            S s2 = (S) obj;
            s2.getClass();
            ArrayList arrayList9 = new ArrayList(1);
            arrayList9.add(s2.f1961a);
            k(qVar, arrayList9);
        } else if (obj instanceof U) {
            qVar.write(144);
            U u = (U) obj;
            u.getClass();
            ArrayList arrayList10 = new ArrayList(1);
            arrayList10.add(u.f1964a);
            k(qVar, arrayList10);
        } else if (obj instanceof X) {
            qVar.write(145);
            X x3 = (X) obj;
            x3.getClass();
            ArrayList arrayList11 = new ArrayList(9);
            arrayList11.add(x3.f1970a);
            arrayList11.add(x3.f1971b);
            arrayList11.add(x3.f1972c);
            arrayList11.add(x3.d);
            arrayList11.add(x3.f1973e);
            arrayList11.add(x3.f1974f);
            arrayList11.add(x3.f1975g);
            arrayList11.add(x3.f1976h);
            arrayList11.add(x3.f1977i);
            k(qVar, arrayList11);
        } else if (obj instanceof C0150d0) {
            qVar.write(146);
            C0150d0 c0150d0 = (C0150d0) obj;
            c0150d0.getClass();
            ArrayList arrayList12 = new ArrayList(1);
            arrayList12.add(c0150d0.f2008a);
            k(qVar, arrayList12);
        } else if (obj instanceof Z) {
            qVar.write(147);
            Z z3 = (Z) obj;
            z3.getClass();
            ArrayList arrayList13 = new ArrayList(1);
            arrayList13.add(z3.f1981a);
            k(qVar, arrayList13);
        } else if (obj instanceof C0144a0) {
            qVar.write(148);
            C0144a0 c0144a0 = (C0144a0) obj;
            c0144a0.getClass();
            ArrayList arrayList14 = new ArrayList(2);
            arrayList14.add(c0144a0.f1985a);
            arrayList14.add(c0144a0.f1986b);
            k(qVar, arrayList14);
        } else if (obj instanceof C0152e0) {
            qVar.write(149);
            C0152e0 c0152e0 = (C0152e0) obj;
            c0152e0.getClass();
            ArrayList arrayList15 = new ArrayList(3);
            arrayList15.add(c0152e0.f2010a);
            arrayList15.add(c0152e0.f2011b);
            arrayList15.add(c0152e0.f2012c);
            k(qVar, arrayList15);
        } else if (obj instanceof m0) {
            qVar.write(150);
            m0 m0Var = (m0) obj;
            m0Var.getClass();
            ArrayList arrayList16 = new ArrayList(13);
            arrayList16.add(m0Var.f2119a);
            arrayList16.add(m0Var.f2120b);
            arrayList16.add(m0Var.f2121c);
            arrayList16.add(m0Var.d);
            arrayList16.add(m0Var.f2122e);
            arrayList16.add(m0Var.f2123f);
            arrayList16.add(m0Var.f2124g);
            arrayList16.add(m0Var.f2125h);
            arrayList16.add(m0Var.f2126i);
            arrayList16.add(m0Var.f2127j);
            arrayList16.add(m0Var.f2128k);
            arrayList16.add(m0Var.f2129l);
            arrayList16.add(m0Var.f2130m);
            k(qVar, arrayList16);
        } else if (obj instanceof q0) {
            qVar.write(151);
            q0 q0Var = (q0) obj;
            q0Var.getClass();
            ArrayList arrayList17 = new ArrayList(10);
            arrayList17.add(q0Var.f2145a);
            arrayList17.add(q0Var.f2146b);
            arrayList17.add(q0Var.f2147c);
            arrayList17.add(q0Var.d);
            arrayList17.add(q0Var.f2148e);
            arrayList17.add(q0Var.f2149f);
            arrayList17.add(q0Var.f2150g);
            arrayList17.add(q0Var.f2151h);
            arrayList17.add(q0Var.f2152i);
            arrayList17.add(q0Var.f2153j);
            k(qVar, arrayList17);
        } else if (obj instanceof r0) {
            qVar.write(152);
            r0 r0Var = (r0) obj;
            r0Var.getClass();
            ArrayList arrayList18 = new ArrayList(12);
            arrayList18.add(r0Var.f2156a);
            arrayList18.add(r0Var.f2157b);
            arrayList18.add(r0Var.f2158c);
            arrayList18.add(r0Var.d);
            arrayList18.add(r0Var.f2159e);
            arrayList18.add(r0Var.f2160f);
            arrayList18.add(r0Var.f2161g);
            arrayList18.add(r0Var.f2162h);
            arrayList18.add(r0Var.f2163i);
            arrayList18.add(r0Var.f2164j);
            arrayList18.add(r0Var.f2165k);
            arrayList18.add(r0Var.f2166l);
            k(qVar, arrayList18);
        } else if (obj instanceof V) {
            qVar.write(153);
            V v3 = (V) obj;
            v3.getClass();
            ArrayList arrayList19 = new ArrayList(3);
            arrayList19.add(v3.f1965a);
            arrayList19.add(v3.f1966b);
            arrayList19.add(v3.f1967c);
            k(qVar, arrayList19);
        } else if (obj instanceof n0) {
            qVar.write(154);
            n0 n0Var = (n0) obj;
            n0Var.getClass();
            ArrayList arrayList20 = new ArrayList(2);
            arrayList20.add(n0Var.f2131a);
            arrayList20.add(n0Var.f2132b);
            k(qVar, arrayList20);
        } else if (obj instanceof t0) {
            qVar.write(155);
            t0 t0Var = (t0) obj;
            t0Var.getClass();
            ArrayList arrayList21 = new ArrayList(3);
            arrayList21.add(t0Var.f2176a);
            arrayList21.add(t0Var.f2177b);
            arrayList21.add(t0Var.f2178c);
            k(qVar, arrayList21);
        } else if (obj instanceof v0) {
            qVar.write(156);
            v0 v0Var = (v0) obj;
            v0Var.getClass();
            ArrayList arrayList22 = new ArrayList(6);
            arrayList22.add(v0Var.f2190a);
            arrayList22.add(v0Var.f2191b);
            arrayList22.add(v0Var.f2192c);
            arrayList22.add(v0Var.d);
            arrayList22.add(v0Var.f2193e);
            arrayList22.add(v0Var.f2194f);
            k(qVar, arrayList22);
        } else if (obj instanceof C0146b0) {
            qVar.write(157);
            C0146b0 c0146b0 = (C0146b0) obj;
            c0146b0.getClass();
            ArrayList arrayList23 = new ArrayList(4);
            arrayList23.add(c0146b0.f1990a);
            arrayList23.add(c0146b0.f1991b);
            arrayList23.add(c0146b0.f1992c);
            arrayList23.add(c0146b0.d);
            k(qVar, arrayList23);
        } else if (obj instanceof g0) {
            qVar.write(158);
            k(qVar, ((g0) obj).a());
        } else if (obj instanceof h0) {
            qVar.write(159);
            h0 h0Var = (h0) obj;
            h0Var.getClass();
            ArrayList arrayList24 = new ArrayList(2);
            arrayList24.add(h0Var.f2041a);
            arrayList24.add(h0Var.f2042b);
            k(qVar, arrayList24);
        } else if (obj instanceof Y) {
            qVar.write(160);
            Y y3 = (Y) obj;
            y3.getClass();
            ArrayList arrayList25 = new ArrayList(4);
            arrayList25.add(y3.f1978a);
            arrayList25.add(y3.f1979b);
            arrayList25.add(y3.f1980c);
            arrayList25.add(y3.d);
            k(qVar, arrayList25);
        } else if (obj instanceof C0148c0) {
            qVar.write(161);
            C0148c0 c0148c0 = (C0148c0) obj;
            c0148c0.getClass();
            ArrayList arrayList26 = new ArrayList(12);
            arrayList26.add(c0148c0.f1993a);
            arrayList26.add(c0148c0.f1994b);
            arrayList26.add(c0148c0.f1995c);
            arrayList26.add(c0148c0.d);
            arrayList26.add(c0148c0.f1996e);
            arrayList26.add(c0148c0.f1997f);
            arrayList26.add(c0148c0.f1998g);
            arrayList26.add(c0148c0.f1999h);
            arrayList26.add(c0148c0.f2000i);
            arrayList26.add(c0148c0.f2001j);
            arrayList26.add(c0148c0.f2002k);
            arrayList26.add(c0148c0.f2003l);
            k(qVar, arrayList26);
        } else if (obj instanceof K) {
            qVar.write(162);
            K k3 = (K) obj;
            k3.getClass();
            ArrayList arrayList27 = new ArrayList(1);
            arrayList27.add(k3.f1951a);
            k(qVar, arrayList27);
        } else if (obj instanceof l0) {
            qVar.write(163);
            l0 l0Var = (l0) obj;
            l0Var.getClass();
            ArrayList arrayList28 = new ArrayList(10);
            arrayList28.add(l0Var.f2107a);
            arrayList28.add(l0Var.f2108b);
            arrayList28.add(l0Var.f2109c);
            arrayList28.add(l0Var.d);
            arrayList28.add(l0Var.f2110e);
            arrayList28.add(l0Var.f2111f);
            arrayList28.add(l0Var.f2112g);
            arrayList28.add(l0Var.f2113h);
            arrayList28.add(l0Var.f2114i);
            arrayList28.add(l0Var.f2115j);
            k(qVar, arrayList28);
        } else if (obj instanceof j0) {
            qVar.write(164);
            j0 j0Var = (j0) obj;
            j0Var.getClass();
            ArrayList arrayList29 = new ArrayList(20);
            arrayList29.add(j0Var.f2085a);
            arrayList29.add(j0Var.f2086b);
            arrayList29.add(j0Var.f2087c);
            arrayList29.add(j0Var.d);
            arrayList29.add(j0Var.f2088e);
            arrayList29.add(j0Var.f2089f);
            arrayList29.add(j0Var.f2090g);
            arrayList29.add(j0Var.f2091h);
            arrayList29.add(j0Var.f2092i);
            arrayList29.add(j0Var.f2093j);
            arrayList29.add(j0Var.f2094k);
            arrayList29.add(j0Var.f2095l);
            arrayList29.add(j0Var.f2096m);
            arrayList29.add(j0Var.f2097n);
            arrayList29.add(j0Var.f2098o);
            arrayList29.add(j0Var.f2099p);
            arrayList29.add(j0Var.f2100q);
            arrayList29.add(j0Var.f2101r);
            arrayList29.add(j0Var.f2102s);
            arrayList29.add(j0Var.f2103t);
            k(qVar, arrayList29);
        } else if (obj instanceof p0) {
            qVar.write(165);
            p0 p0Var = (p0) obj;
            p0Var.getClass();
            ArrayList arrayList30 = new ArrayList(2);
            arrayList30.add(p0Var.f2143a);
            arrayList30.add(p0Var.f2144b);
            k(qVar, arrayList30);
        } else if (obj instanceof u0) {
            qVar.write(166);
            u0 u0Var = (u0) obj;
            u0Var.getClass();
            ArrayList arrayList31 = new ArrayList(4);
            arrayList31.add(u0Var.f2179a);
            arrayList31.add(u0Var.f2180b);
            arrayList31.add(u0Var.f2181c);
            arrayList31.add(u0Var.d);
            k(qVar, arrayList31);
        } else if (obj instanceof w0) {
            qVar.write(167);
            w0 w0Var = (w0) obj;
            w0Var.getClass();
            ArrayList arrayList32 = new ArrayList(2);
            arrayList32.add(w0Var.f2197a);
            arrayList32.add(w0Var.f2198b);
            k(qVar, arrayList32);
        } else if (obj instanceof C) {
            qVar.write(168);
            C c3 = (C) obj;
            c3.getClass();
            ArrayList arrayList33 = new ArrayList(1);
            arrayList33.add(c3.f1920a);
            k(qVar, arrayList33);
        } else if (obj instanceof I) {
            qVar.write(169);
            I i3 = (I) obj;
            i3.getClass();
            ArrayList arrayList34 = new ArrayList(1);
            arrayList34.add(i3.f1947a);
            k(qVar, arrayList34);
        } else if (obj instanceof G) {
            qVar.write(170);
            G g3 = (G) obj;
            g3.getClass();
            ArrayList arrayList35 = new ArrayList(2);
            arrayList35.add(g3.f1941a);
            arrayList35.add(g3.f1942b);
            k(qVar, arrayList35);
        } else if (obj instanceof D) {
            qVar.write(171);
            D d3 = (D) obj;
            d3.getClass();
            ArrayList arrayList36 = new ArrayList(2);
            arrayList36.add(d3.f1926a);
            arrayList36.add(d3.f1927b);
            k(qVar, arrayList36);
        } else if (obj instanceof E) {
            qVar.write(172);
            E e3 = (E) obj;
            e3.getClass();
            ArrayList arrayList37 = new ArrayList(3);
            arrayList37.add(e3.f1929a);
            arrayList37.add(e3.f1930b);
            arrayList37.add(e3.f1931c);
            k(qVar, arrayList37);
        } else if (obj instanceof F) {
            qVar.write(173);
            F f3 = (F) obj;
            f3.getClass();
            ArrayList arrayList38 = new ArrayList(5);
            arrayList38.add(f3.f1932a);
            arrayList38.add(f3.f1933b);
            arrayList38.add(f3.f1934c);
            arrayList38.add(f3.d);
            arrayList38.add(f3.f1935e);
            k(qVar, arrayList38);
        } else if (obj instanceof H) {
            qVar.write(174);
            H h3 = (H) obj;
            h3.getClass();
            ArrayList arrayList39 = new ArrayList(5);
            arrayList39.add(h3.f1943a);
            arrayList39.add(h3.f1944b);
            arrayList39.add(h3.f1945c);
            arrayList39.add(h3.d);
            arrayList39.add(h3.f1946e);
            k(qVar, arrayList39);
        } else {
            super.k(qVar, obj);
        }
    }
}
