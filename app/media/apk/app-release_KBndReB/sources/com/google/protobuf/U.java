package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class U extends AbstractC0460b implements V, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public final List f4465b;

    static {
        new U();
    }

    public U(ArrayList arrayList) {
        super(true);
        this.f4465b = arrayList;
    }

    @Override // com.google.protobuf.V
    public final V a() {
        if (this.f4484a) {
            return new L0(this);
        }
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        f();
        this.f4465b.add(i3, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f4465b.size(), collection);
    }

    @Override // com.google.protobuf.V
    public final Object b(int i3) {
        return this.f4465b.get(i3);
    }

    @Override // com.google.protobuf.N
    public final N c(int i3) {
        List list = this.f4465b;
        if (i3 >= list.size()) {
            ArrayList arrayList = new ArrayList(i3);
            arrayList.addAll(list);
            return new U(arrayList);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        this.f4465b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.V
    public final void d(AbstractC0482m abstractC0482m) {
        f();
        this.f4465b.add(abstractC0482m);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.V
    public final List e() {
        return Collections.unmodifiableList(this.f4465b);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        String str;
        List list = this.f4465b;
        Object obj = list.get(i3);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0482m) {
            AbstractC0482m abstractC0482m = (AbstractC0482m) obj;
            abstractC0482m.getClass();
            Charset charset = O.f4433a;
            if (abstractC0482m.size() == 0) {
                str = "";
            } else {
                str = abstractC0482m.v(charset);
            }
            if (abstractC0482m.p()) {
                list.set(i3, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, O.f4433a);
            A0 a02 = T0.f4464a;
            if (T0.f4464a.U(0, bArr, 0, bArr.length) == 0) {
                list.set(i3, str);
            }
        }
        return str;
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        f();
        Object remove = this.f4465b.remove(i3);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof AbstractC0482m) {
            AbstractC0482m abstractC0482m = (AbstractC0482m) remove;
            abstractC0482m.getClass();
            Charset charset = O.f4433a;
            if (abstractC0482m.size() == 0) {
                return "";
            }
            return abstractC0482m.v(charset);
        }
        return new String((byte[]) remove, O.f4433a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        f();
        Object obj2 = this.f4465b.set(i3, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC0482m) {
            AbstractC0482m abstractC0482m = (AbstractC0482m) obj2;
            abstractC0482m.getClass();
            Charset charset = O.f4433a;
            if (abstractC0482m.size() == 0) {
                return "";
            }
            return abstractC0482m.v(charset);
        }
        return new String((byte[]) obj2, O.f4433a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4465b.size();
    }

    public U() {
        super(false);
        this.f4465b = Collections.emptyList();
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection collection) {
        f();
        if (collection instanceof V) {
            collection = ((V) collection).e();
        }
        boolean addAll = this.f4465b.addAll(i3, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    public U(int i3) {
        this(new ArrayList(i3));
    }
}
