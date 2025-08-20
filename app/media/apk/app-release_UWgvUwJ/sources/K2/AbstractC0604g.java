package k2;

import W0.z;
import a.AbstractC0221a;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import n0.AbstractC0644a;
/* renamed from: k2.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0604g extends m {
    public static String U(Iterable iterable, String separator, String prefix, String postfix, u2.l lVar, int i3) {
        if ((i3 & 1) != 0) {
            separator = ", ";
        }
        if ((i3 & 2) != 0) {
            prefix = "";
        }
        if ((i3 & 4) != 0) {
            postfix = "";
        }
        if ((i3 & 32) != 0) {
            lVar = null;
        }
        kotlin.jvm.internal.i.e(iterable, "<this>");
        kotlin.jvm.internal.i.e(separator, "separator");
        kotlin.jvm.internal.i.e(prefix, "prefix");
        kotlin.jvm.internal.i.e(postfix, "postfix");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) prefix);
        int i4 = 0;
        for (Object obj : iterable) {
            i4++;
            if (i4 > 1) {
                sb.append((CharSequence) separator);
            }
            AbstractC0221a.a(sb, obj, lVar);
        }
        sb.append((CharSequence) postfix);
        String sb2 = sb.toString();
        kotlin.jvm.internal.i.d(sb2, "toString(...)");
        return sb2;
    }

    public static List V(Iterable iterable, int i3) {
        Object next;
        kotlin.jvm.internal.i.e(iterable, "<this>");
        if (i3 >= 0) {
            o oVar = o.f5324a;
            if (i3 == 0) {
                return oVar;
            }
            if (iterable instanceof Collection) {
                if (i3 >= ((Collection) iterable).size()) {
                    return Z(iterable);
                }
                if (i3 == 1) {
                    if (iterable instanceof List) {
                        List list = (List) iterable;
                        if (!list.isEmpty()) {
                            next = list.get(0);
                        } else {
                            throw new NoSuchElementException("List is empty.");
                        }
                    } else {
                        Iterator it = iterable.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                        } else {
                            throw new NoSuchElementException("Collection is empty.");
                        }
                    }
                    return AbstractC0644a.D(next);
                }
            }
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            for (Object obj : iterable) {
                arrayList.add(obj);
                i4++;
                if (i4 == i3) {
                    break;
                }
            }
            int size = arrayList.size();
            if (size != 0) {
                if (size != 1) {
                    return arrayList;
                }
                return AbstractC0644a.D(arrayList.get(0));
            }
            return oVar;
        }
        throw new IllegalArgumentException(z.e("Requested element count ", i3, " is less than zero.").toString());
    }

    public static byte[] W(ArrayList arrayList) {
        byte[] bArr = new byte[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            bArr[i3] = ((Number) it.next()).byteValue();
            i3++;
        }
        return bArr;
    }

    public static final void X(Iterable iterable, AbstractCollection abstractCollection) {
        kotlin.jvm.internal.i.e(iterable, "<this>");
        for (Object obj : iterable) {
            abstractCollection.add(obj);
        }
    }

    public static int[] Y(ArrayList arrayList) {
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            iArr[i3] = ((Number) it.next()).intValue();
            i3++;
        }
        return iArr;
    }

    public static List Z(Iterable iterable) {
        ArrayList arrayList;
        Object next;
        kotlin.jvm.internal.i.e(iterable, "<this>");
        boolean z3 = iterable instanceof Collection;
        o oVar = o.f5324a;
        if (z3) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return b0(collection);
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = iterable.iterator().next();
                }
                return AbstractC0644a.D(next);
            }
            return oVar;
        }
        if (z3) {
            arrayList = b0((Collection) iterable);
        } else {
            ArrayList arrayList2 = new ArrayList();
            X(iterable, arrayList2);
            arrayList = arrayList2;
        }
        int size2 = arrayList.size();
        if (size2 != 0) {
            if (size2 != 1) {
                return arrayList;
            }
            return AbstractC0644a.D(arrayList.get(0));
        }
        return oVar;
    }

    public static long[] a0(Collection collection) {
        kotlin.jvm.internal.i.e(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            jArr[i3] = ((Number) it.next()).longValue();
            i3++;
        }
        return jArr;
    }

    public static ArrayList b0(Collection collection) {
        kotlin.jvm.internal.i.e(collection, "<this>");
        return new ArrayList(collection);
    }

    public static Set c0(Iterable iterable) {
        Object next;
        kotlin.jvm.internal.i.e(iterable, "<this>");
        boolean z3 = iterable instanceof Collection;
        q qVar = q.f5326a;
        if (z3) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(r.D(collection.size()));
                    X(iterable, linkedHashSet);
                    return linkedHashSet;
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = iterable.iterator().next();
                }
                Set singleton = Collections.singleton(next);
                kotlin.jvm.internal.i.d(singleton, "singleton(...)");
                return singleton;
            }
            return qVar;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        X(iterable, linkedHashSet2);
        int size2 = linkedHashSet2.size();
        if (size2 != 0) {
            if (size2 != 1) {
                return linkedHashSet2;
            }
            Set singleton2 = Collections.singleton(linkedHashSet2.iterator().next());
            kotlin.jvm.internal.i.d(singleton2, "singleton(...)");
            return singleton2;
        }
        return qVar;
    }
}
