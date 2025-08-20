package k2;

import C1.AbstractC0046i;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
/* renamed from: k2.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0602e extends AbstractList implements List {
    public static final Object[] d = new Object[0];

    /* renamed from: a  reason: collision with root package name */
    public int f5320a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f5321b = d;

    /* renamed from: c  reason: collision with root package name */
    public int f5322c;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i3, Object obj) {
        int i4;
        int i5 = this.f5322c;
        if (i3 < 0 || i3 > i5) {
            throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, i5, ", size: "));
        }
        if (i3 == i5) {
            addLast(obj);
        } else if (i3 == 0) {
            addFirst(obj);
        } else {
            g(i5 + 1);
            int i6 = i(this.f5320a + i3);
            int i7 = this.f5322c;
            if (i3 < ((i7 + 1) >> 1)) {
                if (i6 == 0) {
                    Object[] objArr = this.f5321b;
                    kotlin.jvm.internal.i.e(objArr, "<this>");
                    i6 = objArr.length;
                }
                int i8 = i6 - 1;
                int i9 = this.f5320a;
                if (i9 == 0) {
                    Object[] objArr2 = this.f5321b;
                    kotlin.jvm.internal.i.e(objArr2, "<this>");
                    i4 = objArr2.length - 1;
                } else {
                    i4 = i9 - 1;
                }
                int i10 = this.f5320a;
                if (i8 >= i10) {
                    Object[] objArr3 = this.f5321b;
                    objArr3[i4] = objArr3[i10];
                    AbstractC0603f.O(objArr3, i10, objArr3, i10 + 1, i8 + 1);
                } else {
                    Object[] objArr4 = this.f5321b;
                    AbstractC0603f.O(objArr4, i10 - 1, objArr4, i10, objArr4.length);
                    Object[] objArr5 = this.f5321b;
                    objArr5[objArr5.length - 1] = objArr5[0];
                    AbstractC0603f.O(objArr5, 0, objArr5, 1, i8 + 1);
                }
                this.f5321b[i8] = obj;
                this.f5320a = i4;
            } else {
                int i11 = i(this.f5320a + i7);
                if (i6 < i11) {
                    Object[] objArr6 = this.f5321b;
                    AbstractC0603f.O(objArr6, i6 + 1, objArr6, i6, i11);
                } else {
                    Object[] objArr7 = this.f5321b;
                    AbstractC0603f.O(objArr7, 1, objArr7, 0, i11);
                    Object[] objArr8 = this.f5321b;
                    objArr8[0] = objArr8[objArr8.length - 1];
                    AbstractC0603f.O(objArr8, i6 + 1, objArr8, i6, objArr8.length - 1);
                }
                this.f5321b[i6] = obj;
            }
            this.f5322c++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i3, Collection elements) {
        kotlin.jvm.internal.i.e(elements, "elements");
        int i4 = this.f5322c;
        if (i3 >= 0 && i3 <= i4) {
            if (elements.isEmpty()) {
                return false;
            }
            int i5 = this.f5322c;
            if (i3 == i5) {
                return addAll(elements);
            }
            g(elements.size() + i5);
            int i6 = i(this.f5320a + this.f5322c);
            int i7 = i(this.f5320a + i3);
            int size = elements.size();
            if (i3 < ((this.f5322c + 1) >> 1)) {
                int i8 = this.f5320a;
                int i9 = i8 - size;
                if (i7 < i8) {
                    Object[] objArr = this.f5321b;
                    AbstractC0603f.O(objArr, i9, objArr, i8, objArr.length);
                    if (size >= i7) {
                        Object[] objArr2 = this.f5321b;
                        AbstractC0603f.O(objArr2, objArr2.length - size, objArr2, 0, i7);
                    } else {
                        Object[] objArr3 = this.f5321b;
                        AbstractC0603f.O(objArr3, objArr3.length - size, objArr3, 0, size);
                        Object[] objArr4 = this.f5321b;
                        AbstractC0603f.O(objArr4, 0, objArr4, size, i7);
                    }
                } else if (i9 >= 0) {
                    Object[] objArr5 = this.f5321b;
                    AbstractC0603f.O(objArr5, i9, objArr5, i8, i7);
                } else {
                    Object[] objArr6 = this.f5321b;
                    i9 += objArr6.length;
                    int i10 = i7 - i8;
                    int length = objArr6.length - i9;
                    if (length >= i10) {
                        AbstractC0603f.O(objArr6, i9, objArr6, i8, i7);
                    } else {
                        AbstractC0603f.O(objArr6, i9, objArr6, i8, i8 + length);
                        Object[] objArr7 = this.f5321b;
                        AbstractC0603f.O(objArr7, 0, objArr7, this.f5320a + length, i7);
                    }
                }
                this.f5320a = i9;
                int i11 = i7 - size;
                if (i11 < 0) {
                    i11 += this.f5321b.length;
                }
                f(i11, elements);
            } else {
                int i12 = i7 + size;
                if (i7 < i6) {
                    int i13 = size + i6;
                    Object[] objArr8 = this.f5321b;
                    if (i13 <= objArr8.length) {
                        AbstractC0603f.O(objArr8, i12, objArr8, i7, i6);
                    } else if (i12 >= objArr8.length) {
                        AbstractC0603f.O(objArr8, i12 - objArr8.length, objArr8, i7, i6);
                    } else {
                        int length2 = i6 - (i13 - objArr8.length);
                        AbstractC0603f.O(objArr8, 0, objArr8, length2, i6);
                        Object[] objArr9 = this.f5321b;
                        AbstractC0603f.O(objArr9, i12, objArr9, i7, length2);
                    }
                } else {
                    Object[] objArr10 = this.f5321b;
                    AbstractC0603f.O(objArr10, size, objArr10, 0, i6);
                    Object[] objArr11 = this.f5321b;
                    if (i12 >= objArr11.length) {
                        AbstractC0603f.O(objArr11, i12 - objArr11.length, objArr11, i7, objArr11.length);
                    } else {
                        AbstractC0603f.O(objArr11, 0, objArr11, objArr11.length - size, objArr11.length);
                        Object[] objArr12 = this.f5321b;
                        AbstractC0603f.O(objArr12, i12, objArr12, i7, objArr12.length - size);
                    }
                }
                f(i7, elements);
            }
            return true;
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, i4, ", size: "));
    }

    public final void addFirst(Object obj) {
        g(this.f5322c + 1);
        int i3 = this.f5320a;
        if (i3 == 0) {
            Object[] objArr = this.f5321b;
            kotlin.jvm.internal.i.e(objArr, "<this>");
            i3 = objArr.length;
        }
        int i4 = i3 - 1;
        this.f5320a = i4;
        this.f5321b[i4] = obj;
        this.f5322c++;
    }

    public final void addLast(Object obj) {
        g(this.f5322c + 1);
        this.f5321b[i(this.f5320a + this.f5322c)] = obj;
        this.f5322c++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int i3 = i(this.f5320a + this.f5322c);
        int i4 = this.f5320a;
        if (i4 < i3) {
            AbstractC0603f.P(this.f5321b, i4, i3);
        } else if (!isEmpty()) {
            Object[] objArr = this.f5321b;
            AbstractC0603f.P(objArr, this.f5320a, objArr.length);
            AbstractC0603f.P(this.f5321b, 0, i3);
        }
        this.f5320a = 0;
        this.f5322c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final void f(int i3, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f5321b.length;
        while (i3 < length && it.hasNext()) {
            this.f5321b[i3] = it.next();
            i3++;
        }
        int i4 = this.f5320a;
        for (int i5 = 0; i5 < i4 && it.hasNext(); i5++) {
            this.f5321b[i5] = it.next();
        }
        this.f5322c = collection.size() + this.f5322c;
    }

    public final void g(int i3) {
        if (i3 >= 0) {
            Object[] objArr = this.f5321b;
            if (i3 <= objArr.length) {
                return;
            }
            if (objArr == d) {
                if (i3 < 10) {
                    i3 = 10;
                }
                this.f5321b = new Object[i3];
                return;
            }
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                if (i3 > 2147483639) {
                    i4 = Integer.MAX_VALUE;
                } else {
                    i4 = 2147483639;
                }
            }
            Object[] objArr2 = new Object[i4];
            AbstractC0603f.O(objArr, 0, objArr2, this.f5320a, objArr.length);
            Object[] objArr3 = this.f5321b;
            int length2 = objArr3.length;
            int i5 = this.f5320a;
            AbstractC0603f.O(objArr3, length2 - i5, objArr2, 0, i5);
            this.f5320a = 0;
            this.f5321b = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i3) {
        int i4 = this.f5322c;
        if (i3 >= 0 && i3 < i4) {
            return this.f5321b[i(this.f5320a + i3)];
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, i4, ", size: "));
    }

    public final int h(int i3) {
        Object[] objArr = this.f5321b;
        kotlin.jvm.internal.i.e(objArr, "<this>");
        if (i3 == objArr.length - 1) {
            return 0;
        }
        return i3 + 1;
    }

    public final int i(int i3) {
        Object[] objArr = this.f5321b;
        if (i3 >= objArr.length) {
            return i3 - objArr.length;
        }
        return i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i3;
        int i4 = i(this.f5320a + this.f5322c);
        int i5 = this.f5320a;
        if (i5 < i4) {
            while (i5 < i4) {
                if (kotlin.jvm.internal.i.a(obj, this.f5321b[i5])) {
                    i3 = this.f5320a;
                } else {
                    i5++;
                }
            }
            return -1;
        } else if (i5 >= i4) {
            int length = this.f5321b.length;
            while (true) {
                if (i5 < length) {
                    if (kotlin.jvm.internal.i.a(obj, this.f5321b[i5])) {
                        i3 = this.f5320a;
                        break;
                    }
                    i5++;
                } else {
                    for (int i6 = 0; i6 < i4; i6++) {
                        if (kotlin.jvm.internal.i.a(obj, this.f5321b[i6])) {
                            i5 = i6 + this.f5321b.length;
                            i3 = this.f5320a;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i5 - i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (this.f5322c == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i3;
        int i4 = i(this.f5320a + this.f5322c);
        int i5 = this.f5320a;
        if (i5 < i4) {
            length = i4 - 1;
            if (i5 <= length) {
                while (!kotlin.jvm.internal.i.a(obj, this.f5321b[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i3 = this.f5320a;
                return length - i3;
            }
            return -1;
        }
        if (i5 > i4) {
            int i6 = i4 - 1;
            while (true) {
                if (-1 < i6) {
                    if (kotlin.jvm.internal.i.a(obj, this.f5321b[i6])) {
                        length = i6 + this.f5321b.length;
                        i3 = this.f5320a;
                        break;
                    }
                    i6--;
                } else {
                    Object[] objArr = this.f5321b;
                    kotlin.jvm.internal.i.e(objArr, "<this>");
                    length = objArr.length - 1;
                    int i7 = this.f5320a;
                    if (i7 <= length) {
                        while (!kotlin.jvm.internal.i.a(obj, this.f5321b[length])) {
                            if (length != i7) {
                                length--;
                            }
                        }
                        i3 = this.f5320a;
                    }
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i3) {
        int i4 = this.f5322c;
        if (i3 >= 0 && i3 < i4) {
            if (i3 == size() - 1) {
                return removeLast();
            }
            if (i3 == 0) {
                return removeFirst();
            }
            int i5 = i(this.f5320a + i3);
            Object[] objArr = this.f5321b;
            Object obj = objArr[i5];
            if (i3 < (this.f5322c >> 1)) {
                int i6 = this.f5320a;
                if (i5 >= i6) {
                    AbstractC0603f.O(objArr, i6 + 1, objArr, i6, i5);
                } else {
                    AbstractC0603f.O(objArr, 1, objArr, 0, i5);
                    Object[] objArr2 = this.f5321b;
                    objArr2[0] = objArr2[objArr2.length - 1];
                    int i7 = this.f5320a;
                    AbstractC0603f.O(objArr2, i7 + 1, objArr2, i7, objArr2.length - 1);
                }
                Object[] objArr3 = this.f5321b;
                int i8 = this.f5320a;
                objArr3[i8] = null;
                this.f5320a = h(i8);
            } else {
                int i9 = i((size() - 1) + this.f5320a);
                if (i5 <= i9) {
                    Object[] objArr4 = this.f5321b;
                    AbstractC0603f.O(objArr4, i5, objArr4, i5 + 1, i9 + 1);
                } else {
                    Object[] objArr5 = this.f5321b;
                    AbstractC0603f.O(objArr5, i5, objArr5, i5 + 1, objArr5.length);
                    Object[] objArr6 = this.f5321b;
                    objArr6[objArr6.length - 1] = objArr6[0];
                    AbstractC0603f.O(objArr6, 0, objArr6, 1, i9 + 1);
                }
                this.f5321b[i9] = null;
            }
            this.f5322c--;
            return obj;
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, i4, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int i3;
        kotlin.jvm.internal.i.e(elements, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f5321b.length != 0) {
            int i4 = i(this.f5320a + this.f5322c);
            int i5 = this.f5320a;
            if (i5 < i4) {
                i3 = i5;
                while (i5 < i4) {
                    Object obj = this.f5321b[i5];
                    if (!elements.contains(obj)) {
                        this.f5321b[i3] = obj;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i5++;
                }
                AbstractC0603f.P(this.f5321b, i3, i4);
            } else {
                int length = this.f5321b.length;
                boolean z4 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr = this.f5321b;
                    Object obj2 = objArr[i5];
                    objArr[i5] = null;
                    if (!elements.contains(obj2)) {
                        this.f5321b[i6] = obj2;
                        i6++;
                    } else {
                        z4 = true;
                    }
                    i5++;
                }
                i3 = i(i6);
                for (int i7 = 0; i7 < i4; i7++) {
                    Object[] objArr2 = this.f5321b;
                    Object obj3 = objArr2[i7];
                    objArr2[i7] = null;
                    if (!elements.contains(obj3)) {
                        this.f5321b[i3] = obj3;
                        i3 = h(i3);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int i8 = i3 - this.f5320a;
                if (i8 < 0) {
                    i8 += this.f5321b.length;
                }
                this.f5322c = i8;
            }
        }
        return z3;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            Object[] objArr = this.f5321b;
            int i3 = this.f5320a;
            Object obj = objArr[i3];
            objArr[i3] = null;
            this.f5320a = h(i3);
            this.f5322c--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            int i3 = i((size() - 1) + this.f5320a);
            Object[] objArr = this.f5321b;
            Object obj = objArr[i3];
            objArr[i3] = null;
            this.f5322c--;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int i3;
        kotlin.jvm.internal.i.e(elements, "elements");
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.f5321b.length != 0) {
            int i4 = i(this.f5320a + this.f5322c);
            int i5 = this.f5320a;
            if (i5 < i4) {
                i3 = i5;
                while (i5 < i4) {
                    Object obj = this.f5321b[i5];
                    if (elements.contains(obj)) {
                        this.f5321b[i3] = obj;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i5++;
                }
                AbstractC0603f.P(this.f5321b, i3, i4);
            } else {
                int length = this.f5321b.length;
                boolean z4 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr = this.f5321b;
                    Object obj2 = objArr[i5];
                    objArr[i5] = null;
                    if (elements.contains(obj2)) {
                        this.f5321b[i6] = obj2;
                        i6++;
                    } else {
                        z4 = true;
                    }
                    i5++;
                }
                i3 = i(i6);
                for (int i7 = 0; i7 < i4; i7++) {
                    Object[] objArr2 = this.f5321b;
                    Object obj3 = objArr2[i7];
                    objArr2[i7] = null;
                    if (elements.contains(obj3)) {
                        this.f5321b[i3] = obj3;
                        i3 = h(i3);
                    } else {
                        z4 = true;
                    }
                }
                z3 = z4;
            }
            if (z3) {
                int i8 = i3 - this.f5320a;
                if (i8 < 0) {
                    i8 += this.f5321b.length;
                }
                this.f5322c = i8;
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i3, Object obj) {
        int i4 = this.f5322c;
        if (i3 >= 0 && i3 < i4) {
            int i5 = i(this.f5320a + i3);
            Object[] objArr = this.f5321b;
            Object obj2 = objArr[i5];
            objArr[i5] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, i4, ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5322c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f5322c]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.i.e(array, "array");
        int length = array.length;
        int i3 = this.f5322c;
        if (length < i3) {
            Object newInstance = Array.newInstance(array.getClass().getComponentType(), i3);
            kotlin.jvm.internal.i.c(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) newInstance;
        }
        int i4 = i(this.f5320a + this.f5322c);
        int i5 = this.f5320a;
        if (i5 < i4) {
            AbstractC0603f.O(this.f5321b, 0, array, i5, i4);
        } else if (!isEmpty()) {
            Object[] objArr = this.f5321b;
            AbstractC0603f.O(objArr, 0, array, this.f5320a, objArr.length);
            Object[] objArr2 = this.f5321b;
            AbstractC0603f.O(objArr2, objArr2.length - this.f5320a, array, 0, i4);
        }
        int i6 = this.f5322c;
        if (i6 < array.length) {
            array[i6] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.i.e(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        g(elements.size() + this.f5322c);
        f(i(this.f5320a + this.f5322c), elements);
        return true;
    }
}
