package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
/* renamed from: com.google.protobuf.r0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0492r0 extends AbstractC0460b implements RandomAccess {
    public static final C0492r0 d = new C0492r0(new Object[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public Object[] f4564b;

    /* renamed from: c  reason: collision with root package name */
    public int f4565c;

    public C0492r0(Object[] objArr, int i3, boolean z3) {
        super(z3);
        this.f4564b = objArr;
        this.f4565c = i3;
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i3 = this.f4565c;
        Object[] objArr = this.f4564b;
        if (i3 == objArr.length) {
            this.f4564b = Arrays.copyOf(objArr, ((i3 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f4564b;
        int i4 = this.f4565c;
        this.f4565c = i4 + 1;
        objArr2[i4] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.N
    public final N c(int i3) {
        if (i3 >= this.f4565c) {
            return new C0492r0(Arrays.copyOf(this.f4564b, i3), this.f4565c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        h(i3);
        return this.f4564b[i3];
    }

    public final void h(int i3) {
        if (i3 >= 0 && i3 < this.f4565c) {
            return;
        }
        StringBuilder f3 = y.V.f("Index:", i3, ", Size:");
        f3.append(this.f4565c);
        throw new IndexOutOfBoundsException(f3.toString());
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        int i4;
        f();
        h(i3);
        Object[] objArr = this.f4564b;
        Object obj = objArr[i3];
        if (i3 < this.f4565c - 1) {
            System.arraycopy(objArr, i3 + 1, objArr, i3, (i4 - i3) - 1);
        }
        this.f4565c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        f();
        h(i3);
        Object[] objArr = this.f4564b;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4565c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        f();
        if (i3 >= 0 && i3 <= (i4 = this.f4565c)) {
            Object[] objArr = this.f4564b;
            if (i4 < objArr.length) {
                System.arraycopy(objArr, i3, objArr, i3 + 1, i4 - i3);
            } else {
                Object[] objArr2 = new Object[W0.z.d(i4, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(this.f4564b, i3, objArr2, i3 + 1, this.f4565c - i3);
                this.f4564b = objArr2;
            }
            this.f4564b[i3] = obj;
            this.f4565c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder f3 = y.V.f("Index:", i3, ", Size:");
        f3.append(this.f4565c);
        throw new IndexOutOfBoundsException(f3.toString());
    }
}
