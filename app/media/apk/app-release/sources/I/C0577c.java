package i;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
/* renamed from: i.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0577c implements Collection, Set {

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f4905e = new int[0];

    /* renamed from: f  reason: collision with root package name */
    public static final Object[] f4906f = new Object[0];

    /* renamed from: i  reason: collision with root package name */
    public static Object[] f4907i;

    /* renamed from: j  reason: collision with root package name */
    public static int f4908j;

    /* renamed from: k  reason: collision with root package name */
    public static Object[] f4909k;

    /* renamed from: l  reason: collision with root package name */
    public static int f4910l;

    /* renamed from: a  reason: collision with root package name */
    public int[] f4911a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f4912b;

    /* renamed from: c  reason: collision with root package name */
    public int f4913c;
    public C0575a d;

    public C0577c(int i3) {
        if (i3 == 0) {
            this.f4911a = f4905e;
            this.f4912b = f4906f;
        } else {
            f(i3);
        }
        this.f4913c = 0;
    }

    public static void g(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (C0577c.class) {
                try {
                    if (f4910l < 10) {
                        objArr[0] = f4909k;
                        objArr[1] = iArr;
                        for (int i4 = i3 - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f4909k = objArr;
                        f4910l++;
                    }
                } finally {
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0577c.class) {
                try {
                    if (f4908j < 10) {
                        objArr[0] = f4907i;
                        objArr[1] = iArr;
                        for (int i5 = i3 - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        f4907i = objArr;
                        f4908j++;
                    }
                } finally {
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i3;
        int h3;
        if (obj == null) {
            h3 = i();
            i3 = 0;
        } else {
            int hashCode = obj.hashCode();
            i3 = hashCode;
            h3 = h(hashCode, obj);
        }
        if (h3 >= 0) {
            return false;
        }
        int i4 = ~h3;
        int i5 = this.f4913c;
        int[] iArr = this.f4911a;
        if (i5 >= iArr.length) {
            int i6 = 8;
            if (i5 >= 8) {
                i6 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i6 = 4;
            }
            Object[] objArr = this.f4912b;
            f(i6);
            int[] iArr2 = this.f4911a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f4912b, 0, objArr.length);
            }
            g(iArr, objArr, this.f4913c);
        }
        int i7 = this.f4913c;
        if (i4 < i7) {
            int[] iArr3 = this.f4911a;
            int i8 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i8, i7 - i4);
            Object[] objArr2 = this.f4912b;
            System.arraycopy(objArr2, i4, objArr2, i8, this.f4913c - i4);
        }
        this.f4911a[i4] = i3;
        this.f4912b[i4] = obj;
        this.f4913c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.f4913c;
        int[] iArr = this.f4911a;
        boolean z3 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f4912b;
            f(size);
            int i3 = this.f4913c;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f4911a, 0, i3);
                System.arraycopy(objArr, 0, this.f4912b, 0, this.f4913c);
            }
            g(iArr, objArr, this.f4913c);
        }
        for (Object obj : collection) {
            z3 |= add(obj);
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i3 = this.f4913c;
        if (i3 != 0) {
            g(this.f4911a, this.f4912b, i3);
            this.f4911a = f4905e;
            this.f4912b = f4906f;
            this.f4913c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        for (Object obj : collection) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.f4913c != set.size()) {
                return false;
            }
            for (int i3 = 0; i3 < this.f4913c; i3++) {
                try {
                    if (!set.contains(this.f4912b[i3])) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(int i3) {
        if (i3 == 8) {
            synchronized (C0577c.class) {
                try {
                    Object[] objArr = f4909k;
                    if (objArr != null) {
                        this.f4912b = objArr;
                        f4909k = (Object[]) objArr[0];
                        this.f4911a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f4910l--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i3 == 4) {
            synchronized (C0577c.class) {
                try {
                    Object[] objArr2 = f4907i;
                    if (objArr2 != null) {
                        this.f4912b = objArr2;
                        f4907i = (Object[]) objArr2[0];
                        this.f4911a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f4908j--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f4911a = new int[i3];
        this.f4912b = new Object[i3];
    }

    public final int h(int i3, Object obj) {
        int i4 = this.f4913c;
        if (i4 == 0) {
            return -1;
        }
        int a3 = d.a(this.f4911a, i4, i3);
        if (a3 < 0) {
            return a3;
        }
        if (obj.equals(this.f4912b[a3])) {
            return a3;
        }
        int i5 = a3 + 1;
        while (i5 < i4 && this.f4911a[i5] == i3) {
            if (obj.equals(this.f4912b[i5])) {
                return i5;
            }
            i5++;
        }
        for (int i6 = a3 - 1; i6 >= 0 && this.f4911a[i6] == i3; i6--) {
            if (obj.equals(this.f4912b[i6])) {
                return i6;
            }
        }
        return ~i5;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f4911a;
        int i3 = this.f4913c;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 += iArr[i5];
        }
        return i4;
    }

    public final int i() {
        int i3 = this.f4913c;
        if (i3 == 0) {
            return -1;
        }
        int a3 = d.a(this.f4911a, i3, 0);
        if (a3 < 0) {
            return a3;
        }
        if (this.f4912b[a3] == null) {
            return a3;
        }
        int i4 = a3 + 1;
        while (i4 < i3 && this.f4911a[i4] == 0) {
            if (this.f4912b[i4] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = a3 - 1; i5 >= 0 && this.f4911a[i5] == 0; i5--) {
            if (this.f4912b[i5] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    public final int indexOf(Object obj) {
        if (obj == null) {
            return i();
        }
        return h(obj.hashCode(), obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.f4913c <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (this.d == null) {
            this.d = new C0575a(this, 1);
        }
        C0575a c0575a = this.d;
        if (c0575a.f4901b == null) {
            c0575a.f4901b = new h(c0575a, 1);
        }
        return c0575a.f4901b.iterator();
    }

    public final void j(int i3) {
        Object[] objArr = this.f4912b;
        Object obj = objArr[i3];
        int i4 = this.f4913c;
        if (i4 <= 1) {
            g(this.f4911a, objArr, i4);
            this.f4911a = f4905e;
            this.f4912b = f4906f;
            this.f4913c = 0;
            return;
        }
        int[] iArr = this.f4911a;
        int i5 = 8;
        if (iArr.length > 8 && i4 < iArr.length / 3) {
            if (i4 > 8) {
                i5 = i4 + (i4 >> 1);
            }
            f(i5);
            this.f4913c--;
            if (i3 > 0) {
                System.arraycopy(iArr, 0, this.f4911a, 0, i3);
                System.arraycopy(objArr, 0, this.f4912b, 0, i3);
            }
            int i6 = this.f4913c;
            if (i3 < i6) {
                int i7 = i3 + 1;
                System.arraycopy(iArr, i7, this.f4911a, i3, i6 - i3);
                System.arraycopy(objArr, i7, this.f4912b, i3, this.f4913c - i3);
                return;
            }
            return;
        }
        int i8 = i4 - 1;
        this.f4913c = i8;
        if (i3 < i8) {
            int i9 = i3 + 1;
            System.arraycopy(iArr, i9, iArr, i3, i8 - i3);
            Object[] objArr2 = this.f4912b;
            System.arraycopy(objArr2, i9, objArr2, i3, this.f4913c - i3);
        }
        this.f4912b[this.f4913c] = null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            j(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        boolean z3 = false;
        for (Object obj : collection) {
            z3 |= remove(obj);
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z3 = false;
        for (int i3 = this.f4913c - 1; i3 >= 0; i3--) {
            if (!collection.contains(this.f4912b[i3])) {
                j(i3);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f4913c;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        int i3 = this.f4913c;
        Object[] objArr = new Object[i3];
        System.arraycopy(this.f4912b, 0, objArr, 0, i3);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4913c * 14);
        sb.append('{');
        for (int i3 = 0; i3 < this.f4913c; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f4912b[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f4913c) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f4913c);
        }
        System.arraycopy(this.f4912b, 0, objArr, 0, this.f4913c);
        int length = objArr.length;
        int i3 = this.f4913c;
        if (length > i3) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
