package com.google.protobuf;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class K0 implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public Iterator f4430a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4430a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f4430a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
