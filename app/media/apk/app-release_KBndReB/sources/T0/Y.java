package T0;

import W0.AbstractC0139l;
import W0.C0129b;
import W0.C0130c;
import W0.C0131d;
import W0.C0134g;
import W0.C0138k;
import W0.CallableC0141n;
import W0.EnumC0137j;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import n0.AbstractC0644a;
import n1.C0651c;
import n1.C0653d;
import n1.G0;
import n1.H0;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public class Y {

    /* renamed from: a  reason: collision with root package name */
    public final W0.C f1631a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f1632b;

    public Y(W0.C c3, FirebaseFirestore firebaseFirestore) {
        this.f1631a = c3;
        firebaseFirestore.getClass();
        this.f1632b = firebaseFirestore;
    }

    public static void i(Object obj, EnumC0137j enumC0137j) {
        if ((obj instanceof List) && ((List) obj).size() != 0) {
            return;
        }
        throw new IllegalArgumentException(W0.z.h(new StringBuilder("Invalid Query. A non-empty array is required for '"), enumC0137j.f1871a, "' filters."));
    }

    public final C0115m a(Executor executor, C0134g c0134g, InterfaceC0119q interfaceC0119q) {
        C0115m c0115m;
        W0.C c3 = this.f1631a;
        if (y.V.c(c3.f1779i, 2) && c3.f1772a.isEmpty()) {
            throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
        }
        C0129b c0129b = new C0129b(executor, new C0113k(1, this, interfaceC0119q));
        A1.b bVar = this.f1632b.f4395k;
        synchronized (bVar) {
            bVar.M();
            W0.s sVar = (W0.s) bVar.f6b;
            c0115m = new C0115m(c0129b, sVar, sVar.b(this.f1631a, c0134g, c0129b), 1);
        }
        return c0115m;
    }

    public final C0130c b(String str, boolean z3, Object[] objArr) {
        W0.C c3 = this.f1631a;
        int length = objArr.length;
        List list = c3.f1772a;
        if (length <= list.size()) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < objArr.length; i3++) {
                Object obj = objArr[i3];
                boolean equals = ((W0.A) list.get(i3)).f1767b.equals(Z0.j.f2651b);
                FirebaseFirestore firebaseFirestore = this.f1632b;
                if (equals) {
                    if (obj instanceof String) {
                        String str2 = (String) obj;
                        if (c3.f1777g != null || !str2.contains("/")) {
                            Z0.m mVar = (Z0.m) c3.f1776f.a(Z0.m.l(str2));
                            if (Z0.h.e(mVar)) {
                                arrayList.add(Z0.o.k(firebaseFirestore.f4388c, new Z0.h(mVar)));
                            } else {
                                throw new IllegalArgumentException("Invalid query. When querying a collection group and ordering by FieldPath.documentId(), the value passed to " + str + "() must result in a valid document path, but '" + mVar + "' is not because it contains an odd number of segments.");
                            }
                        } else {
                            throw new IllegalArgumentException("Invalid query. When querying a collection and ordering by FieldPath.documentId(), the value passed to " + str + "() must be a plain document ID, but '" + str2 + "' contains a slash.");
                        }
                    } else {
                        throw new IllegalArgumentException("Invalid query. Expected a string for document ID in " + str + "(), but got " + obj + ".");
                    }
                } else {
                    arrayList.add(firebaseFirestore.f4392h.u(obj, false));
                }
            }
            return new C0130c(arrayList, z3);
        }
        throw new IllegalArgumentException(W0.z.l("Too many arguments provided to ", str, "(). The number of arguments must be less than or equal to the number of orderBy() clauses."));
    }

    public final Task c(int i3) {
        Task a3;
        W0.C c3 = this.f1631a;
        if (y.V.c(c3.f1779i, 2) && c3.f1772a.isEmpty()) {
            throw new IllegalStateException("limitToLast() queries require specifying at least one orderBy() clause");
        }
        if (i3 == 3) {
            A1.b bVar = this.f1632b.f4395k;
            synchronized (bVar) {
                bVar.M();
                W0.s sVar = (W0.s) bVar.f6b;
                sVar.e();
                a3 = sVar.d.f4647a.a(new CallableC0141n(sVar, this.f1631a, 1));
            }
            return a3.continueWith(d1.m.f4666b, new R1.d(this, 2));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        C0134g c0134g = new C0134g();
        c0134g.f1853a = true;
        c0134g.f1854b = true;
        c0134g.f1855c = true;
        taskCompletionSource2.setResult(a(d1.m.f4666b, c0134g, new C0114l(taskCompletionSource, taskCompletionSource2, i3, 1)));
        return taskCompletionSource.getTask();
    }

    public final Y d(long j3) {
        if (j3 > 0) {
            return new Y(this.f1631a.f(j3), this.f1632b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limit (" + j3 + ") is invalid. Limit must be positive.");
    }

    public final Y e(long j3) {
        if (j3 > 0) {
            W0.C c3 = this.f1631a;
            return new Y(new W0.C(c3.f1776f, c3.f1777g, c3.f1775e, c3.f1772a, j3, 2, c3.f1780j, c3.f1781k), this.f1632b);
        }
        throw new IllegalArgumentException("Invalid Query. Query limitToLast (" + j3 + ") is invalid. Limit must be positive.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y3 = (Y) obj;
        if (this.f1631a.equals(y3.f1631a) && this.f1632b.equals(y3.f1632b)) {
            return true;
        }
        return false;
    }

    public final Y f(C0120s c0120s, int i3) {
        int i4;
        AbstractC0644a.j(c0120s, "Provided field path must not be null.");
        W0.z.j(i3, "Provided direction must not be null.");
        W0.C c3 = this.f1631a;
        if (c3.f1780j == null) {
            if (c3.f1781k == null) {
                if (i3 == 1) {
                    i4 = 1;
                } else {
                    i4 = 2;
                }
                W0.A a3 = new W0.A(i4, c0120s.f1681a);
                AbstractC0708h.B("No ordering is allowed for document query", !c3.e(), new Object[0]);
                ArrayList arrayList = new ArrayList(c3.f1772a);
                arrayList.add(a3);
                return new Y(new W0.C(c3.f1776f, c3.f1777g, c3.f1775e, arrayList, c3.f1778h, c3.f1779i, c3.f1780j, c3.f1781k), this.f1632b);
            }
            throw new IllegalArgumentException("Invalid query. You must not call Query.endAt() or Query.endBefore() before calling Query.orderBy().");
        }
        throw new IllegalArgumentException("Invalid query. You must not call Query.startAt() or Query.startAfter() before calling Query.orderBy().");
    }

    public final H0 g(Object obj) {
        String name;
        boolean z3 = obj instanceof String;
        FirebaseFirestore firebaseFirestore = this.f1632b;
        if (z3) {
            String str = (String) obj;
            if (!str.isEmpty()) {
                W0.C c3 = this.f1631a;
                if (c3.f1777g != null || !str.contains("/")) {
                    Z0.m mVar = (Z0.m) c3.f1776f.a(Z0.m.l(str));
                    if (Z0.h.e(mVar)) {
                        return Z0.o.k(firebaseFirestore.f4388c, new Z0.h(mVar));
                    }
                    throw new IllegalArgumentException("Invalid query. When querying a collection group by FieldPath.documentId(), the value provided must result in a valid document path, but '" + mVar + "' is not because it has an odd number of segments (" + mVar.f2642a.size() + ").");
                }
                throw new IllegalArgumentException(W0.z.l("Invalid query. When querying a collection by FieldPath.documentId() you must provide a plain document ID, but '", str, "' contains a '/' character."));
            }
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid document ID, but it was an empty string.");
        } else if (obj instanceof C0116n) {
            return Z0.o.k(firebaseFirestore.f4388c, ((C0116n) obj).f1670a);
        } else {
            X1.b bVar = d1.r.f4677a;
            if (obj == null) {
                name = "null";
            } else {
                name = obj.getClass().getName();
            }
            throw new IllegalArgumentException("Invalid query. When querying with FieldPath.documentId() you must provide a valid String or DocumentReference, but it was of type: ".concat(name));
        }
    }

    public final AbstractC0139l h(B b3) {
        boolean z3;
        H0 u;
        boolean z4 = b3 instanceof A;
        boolean z5 = true;
        if (!z4 && !(b3 instanceof C0127z)) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("Parsing is only supported for Filter.UnaryFilter and Filter.CompositeFilter.", z3, new Object[0]);
        if (z4) {
            A a3 = (A) b3;
            C0120s c0120s = a3.f1577a;
            AbstractC0644a.j(c0120s, "Provided field path must not be null.");
            EnumC0137j enumC0137j = a3.f1578b;
            Z0.j jVar = Z0.j.f2651b;
            Z0.j jVar2 = c0120s.f1681a;
            boolean equals = jVar2.equals(jVar);
            EnumC0137j enumC0137j2 = EnumC0137j.IN;
            EnumC0137j enumC0137j3 = EnumC0137j.ARRAY_CONTAINS_ANY;
            EnumC0137j enumC0137j4 = EnumC0137j.NOT_IN;
            Object obj = a3.f1579c;
            if (equals) {
                if (enumC0137j != EnumC0137j.ARRAY_CONTAINS && enumC0137j != enumC0137j3) {
                    if (enumC0137j != enumC0137j2 && enumC0137j != enumC0137j4) {
                        u = g(obj);
                    } else {
                        i(obj, enumC0137j);
                        C0651c B3 = C0653d.B();
                        for (Object obj2 : (List) obj) {
                            H0 g3 = g(obj2);
                            B3.d();
                            C0653d.v((C0653d) B3.f4420b, g3);
                        }
                        G0 S = H0.S();
                        S.f(B3);
                        u = (H0) S.b();
                    }
                } else {
                    throw new IllegalArgumentException(W0.z.h(new StringBuilder("Invalid query. You can't perform '"), enumC0137j.f1871a, "' queries on FieldPath.documentId()."));
                }
            } else {
                if (enumC0137j == enumC0137j2 || enumC0137j == enumC0137j4 || enumC0137j == enumC0137j3) {
                    i(obj, enumC0137j);
                }
                d0.j jVar3 = this.f1632b.f4392h;
                if (enumC0137j != enumC0137j2 && enumC0137j != enumC0137j4) {
                    z5 = false;
                }
                u = jVar3.u(obj, z5);
            }
            return C0138k.e(jVar2, enumC0137j, u);
        }
        C0127z c0127z = (C0127z) b3;
        ArrayList arrayList = new ArrayList();
        for (B b4 : c0127z.f1687a) {
            AbstractC0139l h3 = h(b4);
            if (!h3.b().isEmpty()) {
                arrayList.add(h3);
            }
        }
        if (arrayList.size() == 1) {
            return (AbstractC0139l) arrayList.get(0);
        }
        return new C0131d(c0127z.f1688b, arrayList);
    }

    public final int hashCode() {
        return this.f1632b.hashCode() + (this.f1631a.hashCode() * 31);
    }

    public final Y j(B b3) {
        List asList;
        EnumC0137j enumC0137j;
        AbstractC0139l h3 = h(b3);
        if (h3.b().isEmpty()) {
            return this;
        }
        W0.C c3 = this.f1631a;
        W0.C c4 = c3;
        for (C0138k c0138k : h3.c()) {
            EnumC0137j enumC0137j2 = c0138k.f1872a;
            int ordinal = enumC0137j2.ordinal();
            EnumC0137j enumC0137j3 = EnumC0137j.NOT_EQUAL;
            EnumC0137j enumC0137j4 = EnumC0137j.NOT_IN;
            if (ordinal != 3) {
                if (ordinal != 7 && ordinal != 8) {
                    if (ordinal != 9) {
                        asList = new ArrayList();
                    } else {
                        asList = Arrays.asList(EnumC0137j.ARRAY_CONTAINS_ANY, EnumC0137j.IN, enumC0137j4, enumC0137j3);
                    }
                } else {
                    asList = Arrays.asList(enumC0137j4);
                }
            } else {
                asList = Arrays.asList(enumC0137j3, enumC0137j4);
            }
            Iterator it = c4.f1775e.iterator();
            while (true) {
                if (it.hasNext()) {
                    for (C0138k c0138k2 : ((AbstractC0139l) it.next()).c()) {
                        if (asList.contains(c0138k2.f1872a)) {
                            enumC0137j = c0138k2.f1872a;
                            break;
                        }
                    }
                } else {
                    enumC0137j = null;
                    break;
                }
            }
            if (enumC0137j != null) {
                String str = enumC0137j2.f1871a;
                if (enumC0137j == enumC0137j2) {
                    throw new IllegalArgumentException(W0.z.l("Invalid Query. You cannot use more than one '", str, "' filter."));
                }
                StringBuilder sb = new StringBuilder("Invalid Query. You cannot use '");
                sb.append(str);
                sb.append("' filters with '");
                throw new IllegalArgumentException(W0.z.h(sb, enumC0137j.f1871a, "' filters."));
            }
            c4 = c4.b(c0138k);
        }
        return new Y(c3.b(h3), this.f1632b);
    }
}
