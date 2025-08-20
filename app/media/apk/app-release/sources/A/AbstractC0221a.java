package a;

import A1.c;
import B2.AbstractC0002a;
import E0.g;
import L1.m;
import M0.AbstractC0054d;
import M0.C0051a;
import M0.C0052b;
import M0.C0055e;
import M0.C0056f;
import M0.C0066p;
import M0.C0067q;
import M0.D;
import M0.K;
import M0.z;
import N0.C0083o;
import N0.N;
import N0.O;
import Q1.B;
import Q1.C0087d;
import Q1.F;
import Q1.L;
import Q1.M;
import S1.r;
import S1.u;
import S1.v;
import S1.w;
import T0.A;
import T0.C0111i;
import T0.C0118p;
import T0.C0120s;
import T0.EnumC0117o;
import T0.Y;
import T0.b0;
import T0.e0;
import W0.AbstractC0139l;
import W0.C;
import W0.C0130c;
import W0.C0131d;
import W0.C0138k;
import W0.EnumC0137j;
import W0.t;
import Z0.h;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzagt;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import i.C0576b;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.i;
import n0.AbstractC0644a;
import n1.H0;
import o2.b;
import p0.AbstractC0708h;
import u2.l;
import u2.p;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
import y.U;
import y.V;
/* renamed from: a.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0221a {
    public AbstractC0221a(U operation) {
        i.e(operation, "operation");
    }

    public static Y A(FirebaseFirestore firebaseFirestore, String str, boolean z3, u uVar) {
        Y b3;
        int i3;
        try {
            if (z3) {
                b3 = firebaseFirestore.c(str);
            } else {
                b3 = firebaseFirestore.b(str);
            }
            if (uVar == null) {
                return b3;
            }
            Map map = uVar.f1567i;
            if (map != null) {
                b3 = b3.j(i(map));
            }
            List<List> list = uVar.f1560a;
            Objects.requireNonNull(list);
            for (List list2 : list) {
                C0120s c0120s = (C0120s) list2.get(0);
                String str2 = (String) list2.get(1);
                Object obj = list2.get(2);
                if ("==".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.EQUAL, obj));
                } else if ("!=".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.NOT_EQUAL, obj));
                } else if ("<".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.LESS_THAN, obj));
                } else if ("<=".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.LESS_THAN_OR_EQUAL, obj));
                } else if (">".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.GREATER_THAN, obj));
                } else if (">=".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.GREATER_THAN_OR_EQUAL, obj));
                } else if ("array-contains".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.ARRAY_CONTAINS, obj));
                } else if ("array-contains-any".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.ARRAY_CONTAINS_ANY, (List) obj));
                } else if ("in".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.IN, (List) obj));
                } else if ("not-in".equals(str2)) {
                    b3.getClass();
                    b3 = b3.j(new A(c0120s, EnumC0137j.NOT_IN, (List) obj));
                } else {
                    Log.w("FLTFirestoreMsgCodec", "An invalid query operator " + str2 + " was received but not handled.");
                }
            }
            Long l3 = uVar.f1562c;
            if (l3 != null) {
                b3 = b3.d(l3.longValue());
            }
            Long l4 = uVar.d;
            if (l4 != null) {
                b3 = b3.e(l4.longValue());
            }
            List<List> list3 = uVar.f1561b;
            if (list3 == null) {
                return b3;
            }
            for (List list4 : list3) {
                C0120s c0120s2 = (C0120s) list4.get(0);
                if (((Boolean) list4.get(1)).booleanValue()) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                b3 = b3.f(c0120s2, i3);
            }
            List list5 = uVar.f1563e;
            if (list5 != null) {
                Object[] array = list5.toArray();
                Objects.requireNonNull(array);
                C0130c b4 = b3.b("startAt", true, array);
                C c3 = b3.f1631a;
                b3 = new Y(new C(c3.f1776f, c3.f1777g, c3.f1775e, c3.f1772a, c3.f1778h, c3.f1779i, b4, c3.f1781k), b3.f1632b);
            }
            List list6 = uVar.f1564f;
            if (list6 != null) {
                Object[] array2 = list6.toArray();
                Objects.requireNonNull(array2);
                C0130c b5 = b3.b("startAfter", false, array2);
                C c4 = b3.f1631a;
                b3 = new Y(new C(c4.f1776f, c4.f1777g, c4.f1775e, c4.f1772a, c4.f1778h, c4.f1779i, b5, c4.f1781k), b3.f1632b);
            }
            List list7 = uVar.f1565g;
            if (list7 != null) {
                Object[] array3 = list7.toArray();
                Objects.requireNonNull(array3);
                C0130c b6 = b3.b("endAt", true, array3);
                C c5 = b3.f1631a;
                b3 = new Y(new C(c5.f1776f, c5.f1777g, c5.f1775e, c5.f1772a, c5.f1778h, c5.f1779i, c5.f1780j, b6), b3.f1632b);
            }
            List list8 = uVar.f1566h;
            if (list8 != null) {
                Object[] array4 = list8.toArray();
                Objects.requireNonNull(array4);
                C0130c b7 = b3.b("endBefore", false, array4);
                C c6 = b3.f1631a;
                return new Y(new C(c6.f1776f, c6.f1777g, c6.f1775e, c6.f1772a, c6.f1778h, c6.f1779i, c6.f1780j, b7), b3.f1632b);
            }
            return b3;
        } catch (Exception e3) {
            Log.e("FLTFirestoreMsgCodec", "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e3);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, Q1.F] */
    public static F B(C0066p c0066p) {
        String str;
        long longValue;
        long longValue2;
        String str2 = c0066p.f1021a;
        Map map = (Map) c0066p.f1022b.get("firebase");
        String str3 = null;
        if (map != null) {
            str = (String) map.get("sign_in_provider");
        } else {
            str = null;
        }
        Integer num = (Integer) c0066p.f1022b.get("auth_time");
        long j3 = 0;
        if (num == null) {
            longValue = 0;
        } else {
            longValue = num.longValue();
        }
        Long valueOf = Long.valueOf(longValue * 1000);
        Integer num2 = (Integer) c0066p.f1022b.get("exp");
        if (num2 == null) {
            longValue2 = 0;
        } else {
            longValue2 = num2.longValue();
        }
        Long valueOf2 = Long.valueOf(longValue2 * 1000);
        Integer num3 = (Integer) c0066p.f1022b.get("iat");
        if (num3 != null) {
            j3 = num3.longValue();
        }
        Long valueOf3 = Long.valueOf(j3 * 1000);
        Map map2 = c0066p.f1022b;
        Map map3 = (Map) map2.get("firebase");
        if (map3 != null) {
            str3 = (String) map3.get("sign_in_second_factor");
        }
        ?? obj = new Object();
        obj.f1343a = str2;
        obj.f1344b = valueOf2;
        obj.f1345c = valueOf;
        obj.d = valueOf3;
        obj.f1346e = str;
        obj.f1347f = map2;
        obj.f1348g = str3;
        return obj;
    }

    public static void E(p pVar, AbstractC0002a abstractC0002a, AbstractC0002a abstractC0002a2) {
        try {
            G2.a.h(AbstractC0832d.t(((n2.a) pVar).create(abstractC0002a, abstractC0002a2)), j2.i.f5311a, null);
        } catch (Throwable th) {
            abstractC0002a2.resumeWith(AbstractC0832d.n(th));
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [S1.p, java.lang.Object] */
    public static S1.p G(C0111i c0111i, EnumC0117o enumC0117o) {
        String str;
        int i3 = c0111i.f1657a;
        int g3 = V.g(i3);
        int i4 = 1;
        if (g3 != 0) {
            if (g3 != 1) {
                if (g3 == 2) {
                    i4 = 3;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                str = "null";
                            } else {
                                str = "REMOVED";
                            }
                        } else {
                            str = "MODIFIED";
                        }
                    } else {
                        str = "ADDED";
                    }
                    throw new IllegalArgumentException("Unknown change type: ".concat(str));
                }
            } else {
                i4 = 2;
            }
        }
        Long valueOf = Long.valueOf(c0111i.f1659c);
        Long valueOf2 = Long.valueOf(c0111i.d);
        r H2 = H(c0111i.f1658b, enumC0117o);
        ?? obj = new Object();
        if (i4 != 0) {
            obj.f1546a = i4;
            obj.f1547b = H2;
            obj.f1548c = valueOf;
            obj.d = valueOf2;
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"type\" is null.");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [S1.r, java.lang.Object] */
    public static r H(C0118p c0118p, EnumC0117o enumC0117o) {
        w J3 = J(c0118p.d);
        HashMap a3 = c0118p.a(enumC0117o);
        h hVar = c0118p.f1677b;
        hVar.getClass();
        String c3 = hVar.f2648a.c();
        ?? obj = new Object();
        if (c3 != null) {
            obj.f1551a = c3;
            obj.f1552b = a3;
            obj.f1553c = J3;
            return obj;
        }
        throw new IllegalStateException("Nonnull field \"path\" is null.");
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [S1.v, java.lang.Object] */
    public static v I(b0 b0Var, EnumC0117o enumC0117o) {
        w J3 = J(b0Var.f1640f);
        List<C0111i> f3 = b0Var.f();
        ArrayList arrayList = new ArrayList(f3.size());
        for (C0111i c0111i : f3) {
            arrayList.add(G(c0111i, enumC0117o));
        }
        ArrayList g3 = b0Var.g();
        ArrayList arrayList2 = new ArrayList(g3.size());
        Iterator it = g3.iterator();
        while (it.hasNext()) {
            arrayList2.add(H((C0118p) it.next(), enumC0117o));
        }
        ?? obj = new Object();
        obj.f1568a = arrayList2;
        obj.f1569b = arrayList;
        obj.f1570c = J3;
        return obj;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [S1.w, java.lang.Object] */
    public static w J(e0 e0Var) {
        Boolean valueOf = Boolean.valueOf(e0Var.f1649a);
        Boolean valueOf2 = Boolean.valueOf(e0Var.f1650b);
        ?? obj = new Object();
        obj.f1571a = valueOf;
        obj.f1572b = valueOf2;
        return obj;
    }

    public static void a(StringBuilder sb, Object obj, l lVar) {
        boolean z3;
        if (lVar != null) {
            sb.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null) {
            z3 = true;
        } else {
            z3 = obj instanceof CharSequence;
        }
        if (z3) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static AbstractC0139l b(AbstractC0139l abstractC0139l) {
        int i3;
        e(abstractC0139l);
        if (abstractC0139l instanceof C0138k) {
            return abstractC0139l;
        }
        C0131d c0131d = (C0131d) abstractC0139l;
        List<AbstractC0139l> unmodifiableList = Collections.unmodifiableList(c0131d.f1844a);
        if (unmodifiableList.size() == 1) {
            return b((AbstractC0139l) unmodifiableList.get(0));
        }
        Iterator it = c0131d.f1844a.iterator();
        while (it.hasNext()) {
            if (((AbstractC0139l) it.next()) instanceof C0131d) {
                ArrayList arrayList = new ArrayList();
                for (AbstractC0139l abstractC0139l2 : unmodifiableList) {
                    arrayList.add(b(abstractC0139l2));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    i3 = c0131d.f1845b;
                    if (!hasNext) {
                        break;
                    }
                    AbstractC0139l abstractC0139l3 = (AbstractC0139l) it2.next();
                    if (abstractC0139l3 instanceof C0138k) {
                        arrayList2.add(abstractC0139l3);
                    } else if (abstractC0139l3 instanceof C0131d) {
                        C0131d c0131d2 = (C0131d) abstractC0139l3;
                        if (V.c(c0131d2.f1845b, i3)) {
                            arrayList2.addAll(Collections.unmodifiableList(c0131d2.f1844a));
                        } else {
                            arrayList2.add(c0131d2);
                        }
                    }
                }
                if (arrayList2.size() == 1) {
                    return (AbstractC0139l) arrayList2.get(0);
                }
                return new C0131d(i3, arrayList2);
            }
        }
        return c0131d;
    }

    public static C0131d c(C0138k c0138k, C0131d c0131d) {
        boolean e3 = c0131d.e();
        ArrayList arrayList = c0131d.f1844a;
        if (e3) {
            List singletonList = Collections.singletonList(c0138k);
            ArrayList arrayList2 = new ArrayList(arrayList);
            arrayList2.addAll(singletonList);
            return new C0131d(c0131d.f1845b, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (AbstractC0139l abstractC0139l : Collections.unmodifiableList(arrayList)) {
            arrayList3.add(d(c0138k, abstractC0139l));
        }
        return new C0131d(2, arrayList3);
    }

    public static AbstractC0139l d(AbstractC0139l abstractC0139l, AbstractC0139l abstractC0139l2) {
        C0131d c0131d;
        C0131d c0131d2;
        C0131d c0131d3;
        e(abstractC0139l);
        e(abstractC0139l2);
        boolean z3 = abstractC0139l instanceof C0138k;
        boolean z4 = true;
        if (z3 && (abstractC0139l2 instanceof C0138k)) {
            c0131d3 = new C0131d(1, Arrays.asList((C0138k) abstractC0139l, (C0138k) abstractC0139l2));
        } else if (z3 && (abstractC0139l2 instanceof C0131d)) {
            c0131d3 = c((C0138k) abstractC0139l, (C0131d) abstractC0139l2);
        } else if ((abstractC0139l instanceof C0131d) && (abstractC0139l2 instanceof C0138k)) {
            c0131d3 = c((C0138k) abstractC0139l2, (C0131d) abstractC0139l);
        } else {
            C0131d c0131d4 = (C0131d) abstractC0139l;
            C0131d c0131d5 = (C0131d) abstractC0139l2;
            AbstractC0708h.B("Found an empty composite filter", (Collections.unmodifiableList(c0131d4.f1844a).isEmpty() || Collections.unmodifiableList(c0131d5.f1844a).isEmpty()) ? false : false, new Object[0]);
            boolean e3 = c0131d4.e();
            int i3 = c0131d4.f1845b;
            if (e3 && c0131d5.e()) {
                List unmodifiableList = Collections.unmodifiableList(c0131d5.f1844a);
                ArrayList arrayList = new ArrayList(c0131d4.f1844a);
                arrayList.addAll(unmodifiableList);
                c0131d2 = new C0131d(i3, arrayList);
            } else {
                if (i3 == 2) {
                    c0131d = c0131d4;
                } else {
                    c0131d = c0131d5;
                }
                if (i3 == 2) {
                    c0131d4 = c0131d5;
                }
                ArrayList arrayList2 = new ArrayList();
                for (AbstractC0139l abstractC0139l3 : Collections.unmodifiableList(c0131d.f1844a)) {
                    arrayList2.add(d(abstractC0139l3, c0131d4));
                }
                c0131d2 = new C0131d(2, arrayList2);
            }
            c0131d3 = c0131d2;
        }
        return b(c0131d3);
    }

    public static void e(AbstractC0139l abstractC0139l) {
        boolean z3;
        if (!(abstractC0139l instanceof C0138k) && !(abstractC0139l instanceof C0131d)) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("Only field filters and composite filters are accepted.", z3, new Object[0]);
    }

    public static AbstractC0139l f(AbstractC0139l abstractC0139l) {
        boolean z3;
        e(abstractC0139l);
        if (abstractC0139l instanceof C0138k) {
            return abstractC0139l;
        }
        C0131d c0131d = (C0131d) abstractC0139l;
        if (Collections.unmodifiableList(c0131d.f1844a).size() == 1) {
            return f((AbstractC0139l) abstractC0139l.b().get(0));
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC0139l abstractC0139l2 : Collections.unmodifiableList(c0131d.f1844a)) {
            arrayList.add(f(abstractC0139l2));
        }
        AbstractC0139l b3 = b(new C0131d(c0131d.f1845b, arrayList));
        if (m(b3)) {
            return b3;
        }
        AbstractC0708h.B("field filters are already in DNF form.", b3 instanceof C0131d, new Object[0]);
        C0131d c0131d2 = (C0131d) b3;
        AbstractC0708h.B("Disjunction of filters all of which are already in DNF form is itself in DNF form.", c0131d2.e(), new Object[0]);
        ArrayList arrayList2 = c0131d2.f1844a;
        if (Collections.unmodifiableList(arrayList2).size() > 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Single-filter composite filters are already in DNF form.", z3, new Object[0]);
        AbstractC0139l abstractC0139l3 = (AbstractC0139l) Collections.unmodifiableList(arrayList2).get(0);
        for (int i3 = 1; i3 < Collections.unmodifiableList(arrayList2).size(); i3++) {
            abstractC0139l3 = d(abstractC0139l3, (AbstractC0139l) Collections.unmodifiableList(arrayList2).get(i3));
        }
        return abstractC0139l3;
    }

    public static AbstractC0139l g(AbstractC0139l abstractC0139l) {
        e(abstractC0139l);
        ArrayList arrayList = new ArrayList();
        if (abstractC0139l instanceof C0138k) {
            if (abstractC0139l instanceof t) {
                t tVar = (t) abstractC0139l;
                for (H0 h02 : tVar.f1873b.G().a()) {
                    EnumC0137j enumC0137j = EnumC0137j.EQUAL;
                    arrayList.add(C0138k.e(tVar.f1874c, enumC0137j, h02));
                }
                return new C0131d(2, arrayList);
            }
            return abstractC0139l;
        }
        C0131d c0131d = (C0131d) abstractC0139l;
        for (AbstractC0139l abstractC0139l2 : Collections.unmodifiableList(c0131d.f1844a)) {
            arrayList.add(g(abstractC0139l2));
        }
        return new C0131d(c0131d.f1845b, arrayList);
    }

    public static final b h(Enum[] entries) {
        i.e(entries, "entries");
        return new b(entries);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (r4.equals(">") == false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static T0.B i(java.util.Map r8) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC0221a.i(java.util.Map):T0.B");
    }

    public static C0052b j(B b3) {
        C0051a c0051a = new C0051a();
        c0051a.f988a = b3.f1325a;
        String str = b3.f1326b;
        if (str != null) {
            c0051a.f993g = str;
        }
        String str2 = b3.f1331h;
        if (str2 != null) {
            c0051a.f994h = str2;
        }
        c0051a.f992f = b3.f1327c.booleanValue();
        String str3 = b3.f1328e;
        if (str3 != null) {
            boolean booleanValue = b3.f1329f.booleanValue();
            String str4 = b3.f1330g;
            c0051a.f990c = str3;
            c0051a.d = booleanValue;
            c0051a.f991e = str4;
        }
        String str5 = b3.d;
        if (str5 != null) {
            c0051a.f989b = str5;
        }
        if (c0051a.f988a != null) {
            return new C0052b(c0051a);
        }
        throw new IllegalArgumentException("Cannot build ActionCodeSettings with null URL. Call #setUrl(String) before calling build()");
    }

    public static AbstractC0054d k(Map map) {
        String str;
        String str2;
        if (map.get("token") != null) {
            Integer num = (Integer) map.get("token");
            num.getClass();
            AbstractC0054d abstractC0054d = (AbstractC0054d) C0087d.f1409i.get(num);
            if (abstractC0054d != null) {
                return abstractC0054d;
            }
            throw AbstractC0822g.l();
        }
        Object obj = map.get("signInMethod");
        Objects.requireNonNull(obj);
        String str3 = (String) obj;
        String str4 = (String) map.get("secret");
        String str5 = (String) map.get("idToken");
        String str6 = (String) map.get("accessToken");
        String str7 = (String) map.get("rawNonce");
        char c3 = 65535;
        switch (str3.hashCode()) {
            case -1830313082:
                if (str3.equals("twitter.com")) {
                    c3 = 0;
                    break;
                }
                break;
            case -1551433523:
                if (str3.equals("playgames.google.com")) {
                    c3 = 1;
                    break;
                }
                break;
            case -1536293812:
                if (str3.equals("google.com")) {
                    c3 = 2;
                    break;
                }
                break;
            case -364826023:
                if (str3.equals("facebook.com")) {
                    c3 = 3;
                    break;
                }
                break;
            case 105516695:
                if (str3.equals("oauth")) {
                    c3 = 4;
                    break;
                }
                break;
            case 106642798:
                if (str3.equals("phone")) {
                    c3 = 5;
                    break;
                }
                break;
            case 1216985755:
                if (str3.equals("password")) {
                    c3 = 6;
                    break;
                }
                break;
            case 1985010934:
                if (str3.equals("github.com")) {
                    c3 = 7;
                    break;
                }
                break;
            case 2120171958:
                if (str3.equals("emailLink")) {
                    c3 = '\b';
                    break;
                }
                break;
        }
        switch (c3) {
            case 0:
                Objects.requireNonNull(str6);
                Objects.requireNonNull(str4);
                return new D(str6, str4);
            case 1:
                Object obj2 = map.get("serverAuthCode");
                Objects.requireNonNull(obj2);
                return new M0.A((String) obj2);
            case 2:
                return new M0.r(str5, str6);
            case 3:
                Objects.requireNonNull(str6);
                return new C0056f(str6);
            case 4:
                Object obj3 = map.get("providerId");
                Objects.requireNonNull(obj3);
                String str8 = (String) obj3;
                com.google.android.gms.common.internal.F.e(str8);
                if (str6 != null) {
                    str = str6;
                } else {
                    str = null;
                }
                if (str7 == null) {
                    Objects.requireNonNull(str5);
                    str2 = null;
                } else {
                    Objects.requireNonNull(str5);
                    str2 = str7;
                }
                com.google.android.gms.common.internal.F.f(str8, "Must specify a non-empty providerId");
                if (TextUtils.isEmpty(str5) && TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
                }
                return new K(str8, str5, str, null, null, null, str2);
            case 5:
                Object obj4 = map.get("verificationId");
                Objects.requireNonNull(obj4);
                Object obj5 = map.get("smsCode");
                Objects.requireNonNull(obj5);
                return M0.u.k((String) obj4, (String) obj5);
            case 6:
                Object obj6 = map.get("email");
                Objects.requireNonNull(obj6);
                String str9 = (String) obj6;
                Objects.requireNonNull(str4);
                com.google.android.gms.common.internal.F.e(str9);
                com.google.android.gms.common.internal.F.e(str4);
                return new C0055e(str9, str4, null, null, false);
            case 7:
                Objects.requireNonNull(str6);
                return new C0067q(str6);
            case '\b':
                Object obj7 = map.get("email");
                Objects.requireNonNull(obj7);
                Object obj8 = map.get("emailLink");
                Objects.requireNonNull(obj8);
                return AbstractC0644a.p((String) obj7, (String) obj8);
            default:
                return null;
        }
    }

    public static String l(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return c.g(context).getPath();
        }
        return context.getApplicationInfo().dataDir;
    }

    public static boolean m(AbstractC0139l abstractC0139l) {
        if (!(abstractC0139l instanceof C0138k) && !n(abstractC0139l)) {
            if (abstractC0139l instanceof C0131d) {
                C0131d c0131d = (C0131d) abstractC0139l;
                if (c0131d.f1845b == 2) {
                    for (AbstractC0139l abstractC0139l2 : Collections.unmodifiableList(c0131d.f1844a)) {
                        if ((abstractC0139l2 instanceof C0138k) || n(abstractC0139l2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean n(AbstractC0139l abstractC0139l) {
        if (abstractC0139l instanceof C0131d) {
            C0131d c0131d = (C0131d) abstractC0139l;
            Iterator it = c0131d.f1844a.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((AbstractC0139l) it.next()) instanceof C0131d) {
                        break;
                    }
                } else if (c0131d.e()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o(String str) {
        int i3 = g.f494a;
        if (str != null && !str.isEmpty()) {
            return false;
        }
        return true;
    }

    public static String q(String str, Object... objArr) {
        int indexOf;
        String str2;
        String valueOf = String.valueOf(str);
        int i3 = 0;
        for (int i4 = 0; i4 < objArr.length; i4++) {
            Object obj = objArr[i4];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e3) {
                    String str3 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str3, (Throwable) e3);
                    str2 = "<" + str3 + " threw " + e3.getClass().getName() + ">";
                }
            }
            objArr[i4] = str2;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i5 = 0;
        while (i3 < objArr.length && (indexOf = valueOf.indexOf("%s", i5)) != -1) {
            sb.append((CharSequence) valueOf, i5, indexOf);
            sb.append(objArr[i3]);
            i5 = indexOf + 2;
            i3++;
        }
        sb.append((CharSequence) valueOf, i5, valueOf.length());
        if (i3 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i3]);
            for (int i6 = i3 + 1; i6 < objArr.length; i6++) {
                sb.append(", ");
                sb.append(objArr[i6]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static ArrayList r(M m3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m3.f1366a.b());
        arrayList.add(m3.f1367b);
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, Q1.G] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, Q1.G] */
    public static ArrayList s(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            M0.t tVar = (M0.t) it.next();
            if (tVar instanceof z) {
                String str = ((z) tVar).d;
                z zVar = (z) tVar;
                String str2 = zVar.f1042b;
                Double valueOf = Double.valueOf(zVar.f1043c);
                ?? obj = new Object();
                obj.f1349a = str2;
                obj.f1350b = valueOf;
                obj.f1351c = "phone";
                String str3 = zVar.f1041a;
                if (str3 != null) {
                    obj.d = str3;
                    obj.f1352e = str;
                    arrayList2.add(obj);
                } else {
                    throw new IllegalStateException("Nonnull field \"uid\" is null.");
                }
            } else {
                String e3 = tVar.e();
                Double valueOf2 = Double.valueOf(tVar.h());
                String c3 = tVar.c();
                String i3 = tVar.i();
                ?? obj2 = new Object();
                obj2.f1349a = e3;
                obj2.f1350b = valueOf2;
                obj2.f1351c = i3;
                if (c3 != null) {
                    obj2.d = c3;
                    obj2.f1352e = null;
                    arrayList2.add(obj2);
                } else {
                    throw new IllegalStateException("Nonnull field \"uid\" is null.");
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [Q1.D, java.lang.Object] */
    public static Q1.D t(AbstractC0054d abstractC0054d) {
        String str = null;
        if (abstractC0054d == null) {
            return null;
        }
        int hashCode = abstractC0054d.hashCode();
        C0087d.f1409i.put(Integer.valueOf(hashCode), abstractC0054d);
        String h3 = abstractC0054d.h();
        String i3 = abstractC0054d.i();
        Long valueOf = Long.valueOf(hashCode);
        if (abstractC0054d instanceof K) {
            str = ((K) abstractC0054d).f966c;
        }
        ?? obj = new Object();
        if (h3 != null) {
            obj.f1336a = h3;
            if (i3 != null) {
                obj.f1337b = i3;
                obj.f1338c = valueOf;
                obj.d = str;
                return obj;
            }
            throw new IllegalStateException("Nonnull field \"signInMethod\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"providerId\" is null.");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, Q1.L] */
    /* JADX WARN: Type inference failed for: r5v0, types: [Q1.C, java.lang.Object] */
    public static L u(O o3) {
        String str;
        N n3 = o3.f1131b;
        Q1.C c3 = null;
        if (n3 != null) {
            Boolean valueOf = Boolean.valueOf(n3.d);
            String str2 = n3.f1127a;
            boolean equals = "github.com".equals(str2);
            C0576b c0576b = n3.f1129c;
            if (equals) {
                str = (String) c0576b.getOrDefault("login", null);
            } else if ("twitter.com".equals(str2)) {
                str = (String) c0576b.getOrDefault("screen_name", null);
            } else {
                str = null;
            }
            ?? obj = new Object();
            obj.f1332a = valueOf;
            obj.f1333b = str2;
            obj.f1334c = str;
            obj.d = null;
            obj.f1335e = c0576b;
            c3 = obj;
        }
        Q1.D t2 = t(o3.f1132c);
        M w3 = w(o3.f1130a);
        ?? obj2 = new Object();
        obj2.f1363a = w3;
        obj2.f1364b = c3;
        obj2.f1365c = t2;
        return obj2;
    }

    public static ArrayList v(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C0120s.b((String[]) ((List) it.next()).toArray(new String[0])));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
        if ("".equals(r8) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00dc, code lost:
        if ("".equals(r4) != false) goto L26;
     */
    /* JADX WARN: Type inference failed for: r12v0, types: [Q1.N, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object, Q1.M] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Q1.M w(M0.AbstractC0065o r13) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a.AbstractC0221a.w(M0.o):Q1.M");
    }

    public static int x(int i3) {
        String str;
        int g3 = V.g(i3);
        if (g3 == 0) {
            return 1;
        }
        if (g3 == 1) {
            return 2;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                str = "null";
            } else {
                str = "CACHE";
            }
        } else {
            str = "DEFAULT_SOURCE";
        }
        throw new IllegalArgumentException("Unknown ListenSource value: ".concat(str));
    }

    public static EnumC0117o y(int i3) {
        String str;
        EnumC0117o enumC0117o = EnumC0117o.f1672a;
        if (i3 == 0) {
            return enumC0117o;
        }
        int g3 = V.g(i3);
        if (g3 != 0) {
            if (g3 != 1) {
                if (g3 == 2) {
                    return EnumC0117o.f1674c;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            str = "null";
                        } else {
                            str = "PREVIOUS";
                        }
                    } else {
                        str = "ESTIMATE";
                    }
                } else {
                    str = "NONE";
                }
                throw new IllegalArgumentException("Unknown server timestamp behavior: ".concat(str));
            }
            return EnumC0117o.f1673b;
        }
        return enumC0117o;
    }

    public static int z(int i3) {
        String str;
        int g3 = V.g(i3);
        if (g3 == 0) {
            return 1;
        }
        if (g3 == 1) {
            return 2;
        }
        if (g3 == 2) {
            return 3;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    str = "null";
                } else {
                    str = "CACHE";
                }
            } else {
                str = "SERVER";
            }
        } else {
            str = "SERVER_AND_CACHE";
        }
        throw new IllegalArgumentException("Unknown source: ".concat(str));
    }

    public abstract void D(boolean z3);

    public void F() {
        if (!Thread.currentThread().isInterrupted()) {
            return;
        }
        throw new InterruptedIOException("interrupted");
    }

    public Task K(FirebaseAuth firebaseAuth, String str, RecaptchaAction recaptchaAction) {
        boolean z3;
        C0083o c0083o = new C0083o(4);
        c0083o.f1177b = this;
        N0.w n3 = firebaseAuth.n();
        if (n3 != null) {
            synchronized (n3.f1191a) {
                try {
                    zzagt zzagtVar = (zzagt) n3.f1193c;
                    if (zzagtVar != null && zzagtVar.zzc("EMAIL_PASSWORD_PROVIDER")) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z3) {
                Task o3 = n3.o(str, Boolean.FALSE, recaptchaAction);
                return o3.continueWithTask(c0083o).continueWithTask(new m(str, n3, recaptchaAction, c0083o, 2));
            }
        }
        Task L3 = L(null);
        m mVar = new m(1, false);
        mVar.f882c = recaptchaAction;
        mVar.d = firebaseAuth;
        mVar.f881b = str;
        mVar.f883g = c0083o;
        return L3.continueWithTask(mVar);
    }

    public abstract Task L(String str);

    public boolean p() {
        throw null;
    }

    public void C(boolean z3) {
    }
}
