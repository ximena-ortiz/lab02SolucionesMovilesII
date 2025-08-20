package h;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class f implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    public c f4817a;

    /* renamed from: b  reason: collision with root package name */
    public c f4818b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakHashMap f4819c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
        if (r3.hasNext() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (((h.b) r7).hasNext() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof h.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            h.f r7 = (h.f) r7
            int r1 = r6.d
            int r3 = r7.d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            h.b r3 = (h.b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            h.b r4 = (h.b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            h.b r7 = (h.b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h.f.equals(java.lang.Object):boolean");
    }

    public c f(Object obj) {
        c cVar = this.f4817a;
        while (cVar != null && !cVar.f4811a.equals(obj)) {
            cVar = cVar.f4813c;
        }
        return cVar;
    }

    public Object g(Object obj) {
        c f3 = f(obj);
        if (f3 == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.f4819c;
        if (!weakHashMap.isEmpty()) {
            for (e eVar : weakHashMap.keySet()) {
                eVar.a(f3);
            }
        }
        c cVar = f3.d;
        if (cVar != null) {
            cVar.f4813c = f3.f4813c;
        } else {
            this.f4817a = f3.f4813c;
        }
        c cVar2 = f3.f4813c;
        if (cVar2 != null) {
            cVar2.d = cVar;
        } else {
            this.f4818b = cVar;
        }
        f3.f4813c = null;
        f3.d = null;
        return f3.f4812b;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i3 = 0;
        while (true) {
            b bVar = (b) it;
            if (bVar.hasNext()) {
                i3 += ((Map.Entry) bVar.next()).hashCode();
            } else {
                return i3;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        b bVar = new b(this.f4817a, this.f4818b, 0);
        this.f4819c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (bVar.hasNext()) {
                sb.append(((Map.Entry) bVar.next()).toString());
                if (bVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
