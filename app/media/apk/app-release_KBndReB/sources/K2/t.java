package k2;

import C1.AbstractC0046i;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import y.V;
/* loaded from: classes.dex */
public final class t extends AbstractC0600c implements RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f5331a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5332b;

    /* renamed from: c  reason: collision with root package name */
    public int f5333c;
    public int d;

    public t(Object[] objArr, int i3) {
        this.f5331a = objArr;
        if (i3 >= 0) {
            if (i3 <= objArr.length) {
                this.f5332b = objArr.length;
                this.d = i3;
                return;
            }
            StringBuilder f3 = V.f("ring buffer filled size: ", i3, " cannot be larger than the buffer size: ");
            f3.append(objArr.length);
            throw new IllegalArgumentException(f3.toString().toString());
        }
        throw new IllegalArgumentException(V.d(i3, "ring buffer filled size should not be negative but it is ").toString());
    }

    @Override // k2.AbstractC0600c
    public final int f() {
        return this.d;
    }

    public final void g() {
        if (20 <= this.d) {
            int i3 = this.f5333c;
            int i4 = this.f5332b;
            int i5 = (i3 + 20) % i4;
            Object[] objArr = this.f5331a;
            if (i3 > i5) {
                AbstractC0603f.P(objArr, i3, i4);
                AbstractC0603f.P(objArr, 0, i5);
            } else {
                AbstractC0603f.P(objArr, i3, i5);
            }
            this.f5333c = i5;
            this.d -= 20;
            return;
        }
        throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 20, size = " + this.d).toString());
    }

    @Override // java.util.List
    public final Object get(int i3) {
        int f3 = f();
        if (i3 >= 0 && i3 < f3) {
            return this.f5331a[(this.f5333c + i3) % this.f5332b];
        }
        throw new IndexOutOfBoundsException(AbstractC0046i.d("index: ", i3, f3, ", size: "));
    }

    @Override // k2.AbstractC0600c, java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new s(this);
    }

    @Override // k2.AbstractC0600c, java.util.List, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[f()]);
    }

    @Override // k2.AbstractC0600c, java.util.List, java.util.Collection
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        kotlin.jvm.internal.i.e(array, "array");
        int length = array.length;
        int i3 = this.d;
        if (length < i3) {
            array = Arrays.copyOf(array, i3);
            kotlin.jvm.internal.i.d(array, "copyOf(...)");
        }
        int i4 = this.d;
        int i5 = this.f5333c;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            objArr = this.f5331a;
            if (i7 >= i4 || i5 >= this.f5332b) {
                break;
            }
            array[i7] = objArr[i5];
            i7++;
            i5++;
        }
        while (i7 < i4) {
            array[i7] = objArr[i6];
            i7++;
            i6++;
        }
        if (i4 < array.length) {
            array[i4] = null;
        }
        return array;
    }
}
