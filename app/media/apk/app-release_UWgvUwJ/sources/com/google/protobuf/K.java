package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
/* loaded from: classes.dex */
public final class K extends AbstractC0460b implements M, RandomAccess, InterfaceC0489p0 {
    public static final K d = new K(new int[0], 0, false);

    /* renamed from: b  reason: collision with root package name */
    public int[] f4428b;

    /* renamed from: c  reason: collision with root package name */
    public int f4429c;

    public K(int[] iArr, int i3, boolean z3) {
        super(z3);
        this.f4428b = iArr;
        this.f4429c = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        int intValue = ((Integer) obj).intValue();
        f();
        if (i3 >= 0 && i3 <= (i4 = this.f4429c)) {
            int[] iArr = this.f4428b;
            if (i4 < iArr.length) {
                System.arraycopy(iArr, i3, iArr, i3 + 1, i4 - i3);
            } else {
                int[] iArr2 = new int[W0.z.d(i4, 3, 2, 1)];
                System.arraycopy(iArr, 0, iArr2, 0, i3);
                System.arraycopy(this.f4428b, i3, iArr2, i3 + 1, this.f4429c - i3);
                this.f4428b = iArr2;
            }
            this.f4428b[i3] = intValue;
            this.f4429c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder f3 = y.V.f("Index:", i3, ", Size:");
        f3.append(this.f4429c);
        throw new IndexOutOfBoundsException(f3.toString());
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = O.f4433a;
        collection.getClass();
        if (!(collection instanceof K)) {
            return super.addAll(collection);
        }
        K k3 = (K) collection;
        int i3 = k3.f4429c;
        if (i3 == 0) {
            return false;
        }
        int i4 = this.f4429c;
        if (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - i4 >= i3) {
            int i5 = i4 + i3;
            int[] iArr = this.f4428b;
            if (i5 > iArr.length) {
                this.f4428b = Arrays.copyOf(iArr, i5);
            }
            System.arraycopy(k3.f4428b, 0, this.f4428b, this.f4429c, k3.f4429c);
            this.f4429c = i5;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.protobuf.N
    public final N c(int i3) {
        if (i3 >= this.f4429c) {
            return new K(Arrays.copyOf(this.f4428b, i3), this.f4429c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return super.equals(obj);
        }
        K k3 = (K) obj;
        if (this.f4429c != k3.f4429c) {
            return false;
        }
        int[] iArr = k3.f4428b;
        for (int i3 = 0; i3 < this.f4429c; i3++) {
            if (this.f4428b[i3] != iArr[i3]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        i(i3);
        return Integer.valueOf(this.f4428b[i3]);
    }

    public final void h(int i3) {
        f();
        int i4 = this.f4429c;
        int[] iArr = this.f4428b;
        if (i4 == iArr.length) {
            int[] iArr2 = new int[W0.z.d(i4, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i4);
            this.f4428b = iArr2;
        }
        int[] iArr3 = this.f4428b;
        int i5 = this.f4429c;
        this.f4429c = i5 + 1;
        iArr3[i5] = i3;
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i3 = 1;
        for (int i4 = 0; i4 < this.f4429c; i4++) {
            i3 = (i3 * 31) + this.f4428b[i4];
        }
        return i3;
    }

    public final void i(int i3) {
        if (i3 >= 0 && i3 < this.f4429c) {
            return;
        }
        StringBuilder f3 = y.V.f("Index:", i3, ", Size:");
        f3.append(this.f4429c);
        throw new IndexOutOfBoundsException(f3.toString());
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i3 = this.f4429c;
        for (int i4 = 0; i4 < i3; i4++) {
            if (this.f4428b[i4] == intValue) {
                return i4;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        int i4;
        f();
        i(i3);
        int[] iArr = this.f4428b;
        int i5 = iArr[i3];
        if (i3 < this.f4429c - 1) {
            System.arraycopy(iArr, i3 + 1, iArr, i3, (i4 - i3) - 1);
        }
        this.f4429c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i3, int i4) {
        f();
        if (i4 >= i3) {
            int[] iArr = this.f4428b;
            System.arraycopy(iArr, i4, iArr, i3, this.f4429c - i4);
            this.f4429c -= i4 - i3;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        int intValue = ((Integer) obj).intValue();
        f();
        i(i3);
        int[] iArr = this.f4428b;
        int i4 = iArr[i3];
        iArr[i3] = intValue;
        return Integer.valueOf(i4);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4429c;
    }

    @Override // com.google.protobuf.AbstractC0460b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
