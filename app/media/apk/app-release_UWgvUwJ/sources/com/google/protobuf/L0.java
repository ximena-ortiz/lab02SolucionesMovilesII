package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class L0 extends AbstractList implements V, RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final U f4431a;

    public L0(U u) {
        this.f4431a = u;
    }

    @Override // com.google.protobuf.V
    public final V a() {
        return this;
    }

    @Override // com.google.protobuf.V
    public final Object b(int i3) {
        return this.f4431a.f4465b.get(i3);
    }

    @Override // com.google.protobuf.V
    public final void d(AbstractC0482m abstractC0482m) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.V
    public final List e() {
        return Collections.unmodifiableList(this.f4431a.f4465b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        return (String) this.f4431a.get(i3);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.K0, java.util.Iterator, java.lang.Object] */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        ?? obj = new Object();
        obj.f4430a = this.f4431a.iterator();
        return obj;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.J0, java.util.ListIterator, java.lang.Object] */
    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i3) {
        ?? obj = new Object();
        obj.f4427a = this.f4431a.listIterator(i3);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4431a.f4465b.size();
    }
}
