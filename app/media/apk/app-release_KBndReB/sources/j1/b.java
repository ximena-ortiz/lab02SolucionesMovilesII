package j1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f5296a;

    /* renamed from: b  reason: collision with root package name */
    public final c f5297b;

    public b(Set set, c cVar) {
        this.f5296a = b(set);
        this.f5297b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C0593a c0593a = (C0593a) it.next();
            sb.append(c0593a.f5294a);
            sb.append('/');
            sb.append(c0593a.f5295b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        c cVar = this.f5297b;
        synchronized (((HashSet) cVar.f5300b)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) cVar.f5300b);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.f5296a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(cVar.m());
    }
}
