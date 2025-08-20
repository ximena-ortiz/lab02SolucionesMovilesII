package T0;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import com.google.protobuf.C0498u0;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class a0 implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1633a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1634b;

    /* renamed from: c  reason: collision with root package name */
    public Iterable f1635c;

    public a0(b0 b0Var, Q0.d dVar) {
        this.f1635c = b0Var;
        this.f1634b = dVar;
    }

    public C0480l a() {
        C0480l c0480l;
        C0480l c0480l2 = (C0480l) this.f1635c;
        if (c0480l2 != null) {
            do {
                ArrayDeque arrayDeque = (ArrayDeque) this.f1634b;
                if (arrayDeque != null && !arrayDeque.isEmpty()) {
                    AbstractC0482m abstractC0482m = ((C0498u0) arrayDeque.pop()).f4579f;
                    while (abstractC0482m instanceof C0498u0) {
                        C0498u0 c0498u0 = (C0498u0) abstractC0482m;
                        arrayDeque.push(c0498u0);
                        abstractC0482m = c0498u0.f4578e;
                    }
                    c0480l = (C0480l) abstractC0482m;
                } else {
                    c0480l = null;
                    break;
                }
            } while (c0480l.isEmpty());
            this.f1635c = c0480l;
            return c0480l2;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1633a) {
            case 0:
                return ((Iterator) ((Q0.d) this.f1634b).f1312b).hasNext();
            default:
                if (((C0480l) this.f1635c) != null) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f1633a) {
            case 0:
                Z0.k kVar = (Z0.k) ((Q0.d) this.f1634b).next();
                b0 b0Var = (b0) this.f1635c;
                W0.O o3 = b0Var.f1637b;
                return new C0118p(b0Var.f1638c, kVar.f2653a, kVar, o3.f1834e, o3.f1835f.f1313a.f(kVar.f2653a));
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f1633a) {
            case 0:
                throw new UnsupportedOperationException("QuerySnapshot does not support remove().");
            default:
                throw new UnsupportedOperationException();
        }
    }

    public a0(AbstractC0482m abstractC0482m) {
        if (abstractC0482m instanceof C0498u0) {
            C0498u0 c0498u0 = (C0498u0) abstractC0482m;
            ArrayDeque arrayDeque = new ArrayDeque(c0498u0.f4581j);
            this.f1634b = arrayDeque;
            arrayDeque.push(c0498u0);
            AbstractC0482m abstractC0482m2 = c0498u0.f4578e;
            while (abstractC0482m2 instanceof C0498u0) {
                C0498u0 c0498u02 = (C0498u0) abstractC0482m2;
                ((ArrayDeque) this.f1634b).push(c0498u02);
                abstractC0482m2 = c0498u02.f4578e;
            }
            this.f1635c = (C0480l) abstractC0482m2;
            return;
        }
        this.f1634b = null;
        this.f1635c = (C0480l) abstractC0482m;
    }
}
