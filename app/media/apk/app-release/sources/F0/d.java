package F0;

import java.util.Iterator;
import java.util.ListIterator;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: c  reason: collision with root package name */
    public final transient int f566c;
    public final transient int d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ e f567e;

    public d(e eVar, int i3, int i4) {
        this.f567e = eVar;
        this.f566c = i3;
        this.d = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC0832d.g(i3, this.d);
        return this.f567e.get(i3 + this.f566c);
    }

    @Override // F0.a
    public final Object[] h() {
        return this.f567e.h();
    }

    @Override // F0.a
    public final int i() {
        return this.f567e.j() + this.f566c + this.d;
    }

    @Override // F0.e, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // F0.a
    public final int j() {
        return this.f567e.j() + this.f566c;
    }

    @Override // F0.a
    public final boolean k() {
        return true;
    }

    @Override // F0.e, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // F0.e, java.util.List
    /* renamed from: n */
    public final e subList(int i3, int i4) {
        AbstractC0832d.j(i3, i4, this.d);
        int i5 = this.f566c;
        return this.f567e.subList(i3 + i5, i4 + i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // F0.e, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i3) {
        return listIterator(i3);
    }
}
