package Q0;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class d implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1311a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1312b;

    public d(h hVar, Object obj, Comparator comparator) {
        this.f1311a = 0;
        this.f1312b = new ArrayDeque();
        while (!hVar.isEmpty()) {
            int compare = obj != null ? comparator.compare(hVar.getKey(), obj) : 1;
            if (compare < 0) {
                hVar = hVar.a();
            } else if (compare == 0) {
                ((ArrayDeque) this.f1312b).push((j) hVar);
                return;
            } else {
                ((ArrayDeque) this.f1312b).push((j) hVar);
                hVar = hVar.b();
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1311a) {
            case 0:
                if (((ArrayDeque) this.f1312b).size() > 0) {
                    return true;
                }
                return false;
            default:
                return ((Iterator) this.f1312b).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1311a) {
            case 0:
                ArrayDeque arrayDeque = (ArrayDeque) this.f1312b;
                try {
                    j jVar = (j) arrayDeque.pop();
                    AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(jVar.f1316a, jVar.f1317b);
                    for (h hVar = jVar.d; !hVar.isEmpty(); hVar = hVar.b()) {
                        arrayDeque.push((j) hVar);
                    }
                    return simpleEntry;
                } catch (EmptyStackException unused) {
                    throw new NoSuchElementException();
                }
            default:
                return ((Map.Entry) ((Iterator) this.f1312b).next()).getKey();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1311a) {
            case 0:
                throw new UnsupportedOperationException("remove called on immutable collection");
            default:
                ((Iterator) this.f1312b).remove();
                return;
        }
    }

    public d(Iterator it) {
        this.f1311a = 1;
        this.f1312b = it;
    }
}
