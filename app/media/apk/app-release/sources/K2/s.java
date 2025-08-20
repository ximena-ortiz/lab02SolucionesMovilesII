package k2;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes.dex */
public final class s implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public v f5327a = v.f5340b;

    /* renamed from: b  reason: collision with root package name */
    public Object f5328b;

    /* renamed from: c  reason: collision with root package name */
    public int f5329c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ t f5330e;

    public s(t tVar) {
        this.f5330e = tVar;
        this.f5329c = tVar.f();
        this.d = tVar.f5333c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        v vVar = this.f5327a;
        v vVar2 = v.d;
        if (vVar != vVar2) {
            int ordinal = vVar.ordinal();
            if (ordinal == 0) {
                return true;
            }
            if (ordinal != 2) {
                this.f5327a = vVar2;
                int i3 = this.f5329c;
                if (i3 == 0) {
                    this.f5327a = v.f5341c;
                } else {
                    t tVar = this.f5330e;
                    Object[] objArr = tVar.f5331a;
                    int i4 = this.d;
                    this.f5328b = objArr[i4];
                    this.f5327a = v.f5339a;
                    this.d = (i4 + 1) % tVar.f5332b;
                    this.f5329c = i3 - 1;
                }
                if (this.f5327a == v.f5339a) {
                    return true;
                }
            }
            return false;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.f5327a = v.f5340b;
            return this.f5328b;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
