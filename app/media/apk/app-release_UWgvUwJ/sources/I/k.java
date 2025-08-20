package i;

import java.util.ConcurrentModificationException;
import java.util.Map;
/* loaded from: classes.dex */
public class k {
    public static Object[] d;

    /* renamed from: e  reason: collision with root package name */
    public static int f4929e;

    /* renamed from: f  reason: collision with root package name */
    public static Object[] f4930f;

    /* renamed from: i  reason: collision with root package name */
    public static int f4931i;

    /* renamed from: a  reason: collision with root package name */
    public int[] f4932a = d.f4914a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f4933b = d.f4915b;

    /* renamed from: c  reason: collision with root package name */
    public int f4934c = 0;

    public static void b(int[] iArr, Object[] objArr, int i3) {
        if (iArr.length == 8) {
            synchronized (k.class) {
                try {
                    if (f4931i < 10) {
                        objArr[0] = f4930f;
                        objArr[1] = iArr;
                        for (int i4 = (i3 << 1) - 1; i4 >= 2; i4--) {
                            objArr[i4] = null;
                        }
                        f4930f = objArr;
                        f4931i++;
                    }
                } finally {
                }
            }
        } else if (iArr.length == 4) {
            synchronized (k.class) {
                try {
                    if (f4929e < 10) {
                        objArr[0] = d;
                        objArr[1] = iArr;
                        for (int i5 = (i3 << 1) - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        d = objArr;
                        f4929e++;
                    }
                } finally {
                }
            }
        }
    }

    public final void a(int i3) {
        if (i3 == 8) {
            synchronized (k.class) {
                try {
                    Object[] objArr = f4930f;
                    if (objArr != null) {
                        this.f4933b = objArr;
                        f4930f = (Object[]) objArr[0];
                        this.f4932a = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f4931i--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i3 == 4) {
            synchronized (k.class) {
                try {
                    Object[] objArr2 = d;
                    if (objArr2 != null) {
                        this.f4933b = objArr2;
                        d = (Object[]) objArr2[0];
                        this.f4932a = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f4929e--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f4932a = new int[i3];
        this.f4933b = new Object[i3 << 1];
    }

    public final int c(int i3, Object obj) {
        int i4 = this.f4934c;
        if (i4 == 0) {
            return -1;
        }
        try {
            int a3 = d.a(this.f4932a, i4, i3);
            if (a3 < 0) {
                return a3;
            }
            if (obj.equals(this.f4933b[a3 << 1])) {
                return a3;
            }
            int i5 = a3 + 1;
            while (i5 < i4 && this.f4932a[i5] == i3) {
                if (obj.equals(this.f4933b[i5 << 1])) {
                    return i5;
                }
                i5++;
            }
            for (int i6 = a3 - 1; i6 >= 0 && this.f4932a[i6] == i3; i6--) {
                if (obj.equals(this.f4933b[i6 << 1])) {
                    return i6;
                }
            }
            return ~i5;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final void clear() {
        int i3 = this.f4934c;
        if (i3 > 0) {
            int[] iArr = this.f4932a;
            Object[] objArr = this.f4933b;
            this.f4932a = d.f4914a;
            this.f4933b = d.f4915b;
            this.f4934c = 0;
            b(iArr, objArr, i3);
        }
        if (this.f4934c <= 0) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public final boolean containsKey(Object obj) {
        if (d(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (f(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d(Object obj) {
        if (obj == null) {
            return e();
        }
        return c(obj.hashCode(), obj);
    }

    public final int e() {
        int i3 = this.f4934c;
        if (i3 == 0) {
            return -1;
        }
        try {
            int a3 = d.a(this.f4932a, i3, 0);
            if (a3 < 0) {
                return a3;
            }
            if (this.f4933b[a3 << 1] == null) {
                return a3;
            }
            int i4 = a3 + 1;
            while (i4 < i3 && this.f4932a[i4] == 0) {
                if (this.f4933b[i4 << 1] == null) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = a3 - 1; i5 >= 0 && this.f4932a[i5] == 0; i5--) {
                if (this.f4933b[i5 << 1] == null) {
                    return i5;
                }
            }
            return ~i4;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f4934c != kVar.f4934c) {
                return false;
            }
            for (int i3 = 0; i3 < this.f4934c; i3++) {
                try {
                    Object[] objArr = this.f4933b;
                    int i4 = i3 << 1;
                    Object obj2 = objArr[i4];
                    Object obj3 = objArr[i4 + 1];
                    Object orDefault = kVar.getOrDefault(obj2, null);
                    if (obj3 == null) {
                        if (orDefault != null || !kVar.containsKey(obj2)) {
                            return false;
                        }
                    } else if (!obj3.equals(orDefault)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this.f4934c != map.size()) {
                return false;
            }
            for (int i5 = 0; i5 < this.f4934c; i5++) {
                try {
                    Object[] objArr2 = this.f4933b;
                    int i6 = i5 << 1;
                    Object obj4 = objArr2[i6];
                    Object obj5 = objArr2[i6 + 1];
                    Object obj6 = map.get(obj4);
                    if (obj5 == null) {
                        if (obj6 != null || !map.containsKey(obj4)) {
                            return false;
                        }
                    } else if (!obj5.equals(obj6)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(Object obj) {
        int i3 = this.f4934c * 2;
        Object[] objArr = this.f4933b;
        if (obj == null) {
            for (int i4 = 1; i4 < i3; i4 += 2) {
                if (objArr[i4] == null) {
                    return i4 >> 1;
                }
            }
            return -1;
        }
        for (int i5 = 1; i5 < i3; i5 += 2) {
            if (obj.equals(objArr[i5])) {
                return i5 >> 1;
            }
        }
        return -1;
    }

    public final Object g(int i3) {
        Object[] objArr = this.f4933b;
        int i4 = i3 << 1;
        Object obj = objArr[i4 + 1];
        int i5 = this.f4934c;
        int i6 = 0;
        if (i5 <= 1) {
            b(this.f4932a, objArr, i5);
            this.f4932a = d.f4914a;
            this.f4933b = d.f4915b;
        } else {
            int i7 = i5 - 1;
            int[] iArr = this.f4932a;
            int i8 = 8;
            if (iArr.length > 8 && i5 < iArr.length / 3) {
                if (i5 > 8) {
                    i8 = i5 + (i5 >> 1);
                }
                a(i8);
                if (i5 == this.f4934c) {
                    if (i3 > 0) {
                        System.arraycopy(iArr, 0, this.f4932a, 0, i3);
                        System.arraycopy(objArr, 0, this.f4933b, 0, i4);
                    }
                    if (i3 < i7) {
                        int i9 = i3 + 1;
                        int i10 = i7 - i3;
                        System.arraycopy(iArr, i9, this.f4932a, i3, i10);
                        System.arraycopy(objArr, i9 << 1, this.f4933b, i4, i10 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i3 < i7) {
                    int i11 = i3 + 1;
                    int i12 = i7 - i3;
                    System.arraycopy(iArr, i11, iArr, i3, i12);
                    Object[] objArr2 = this.f4933b;
                    System.arraycopy(objArr2, i11 << 1, objArr2, i4, i12 << 1);
                }
                Object[] objArr3 = this.f4933b;
                int i13 = i7 << 1;
                objArr3[i13] = null;
                objArr3[i13 + 1] = null;
            }
            i6 = i7;
        }
        if (i5 == this.f4934c) {
            this.f4934c = i6;
            return obj;
        }
        throw new ConcurrentModificationException();
    }

    public final Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d3 = d(obj);
        if (d3 >= 0) {
            return this.f4933b[(d3 << 1) + 1];
        }
        return obj2;
    }

    public final int hashCode() {
        int hashCode;
        int[] iArr = this.f4932a;
        Object[] objArr = this.f4933b;
        int i3 = this.f4934c;
        int i4 = 1;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            int i7 = iArr[i5];
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            i6 += hashCode ^ i7;
            i5++;
            i4 += 2;
        }
        return i6;
    }

    public final boolean isEmpty() {
        if (this.f4934c <= 0) {
            return true;
        }
        return false;
    }

    public final Object put(Object obj, Object obj2) {
        int i3;
        int c3;
        int i4 = this.f4934c;
        if (obj == null) {
            c3 = e();
            i3 = 0;
        } else {
            int hashCode = obj.hashCode();
            i3 = hashCode;
            c3 = c(hashCode, obj);
        }
        if (c3 >= 0) {
            int i5 = (c3 << 1) + 1;
            Object[] objArr = this.f4933b;
            Object obj3 = objArr[i5];
            objArr[i5] = obj2;
            return obj3;
        }
        int i6 = ~c3;
        int[] iArr = this.f4932a;
        if (i4 >= iArr.length) {
            int i7 = 8;
            if (i4 >= 8) {
                i7 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i7 = 4;
            }
            Object[] objArr2 = this.f4933b;
            a(i7);
            if (i4 == this.f4934c) {
                int[] iArr2 = this.f4932a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f4933b, 0, objArr2.length);
                }
                b(iArr, objArr2, i4);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i6 < i4) {
            int[] iArr3 = this.f4932a;
            int i8 = i6 + 1;
            System.arraycopy(iArr3, i6, iArr3, i8, i4 - i6);
            Object[] objArr3 = this.f4933b;
            System.arraycopy(objArr3, i6 << 1, objArr3, i8 << 1, (this.f4934c - i6) << 1);
        }
        int i9 = this.f4934c;
        if (i4 == i9) {
            int[] iArr4 = this.f4932a;
            if (i6 < iArr4.length) {
                iArr4[i6] = i3;
                Object[] objArr4 = this.f4933b;
                int i10 = i6 << 1;
                objArr4[i10] = obj;
                objArr4[i10 + 1] = obj2;
                this.f4934c = i9 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object orDefault = getOrDefault(obj, null);
        if (orDefault == null) {
            return put(obj, obj2);
        }
        return orDefault;
    }

    public final Object remove(Object obj) {
        int d3 = d(obj);
        if (d3 >= 0) {
            return g(d3);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d3 = d(obj);
        if (d3 >= 0) {
            int i3 = (d3 << 1) + 1;
            Object[] objArr = this.f4933b;
            Object obj3 = objArr[i3];
            objArr[i3] = obj2;
            return obj3;
        }
        return null;
    }

    public final int size() {
        return this.f4934c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f4934c * 28);
        sb.append('{');
        for (int i3 = 0; i3 < this.f4934c; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i4 = i3 << 1;
            Object obj = this.f4933b[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object obj2 = this.f4933b[i4 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int d3 = d(obj);
        if (d3 >= 0) {
            Object obj3 = this.f4933b[(d3 << 1) + 1];
            if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                g(d3);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d3 = d(obj);
        if (d3 >= 0) {
            int i3 = (d3 << 1) + 1;
            Object obj4 = this.f4933b[i3];
            if (obj4 == obj2 || (obj2 != null && obj2.equals(obj4))) {
                Object[] objArr = this.f4933b;
                Object obj5 = objArr[i3];
                objArr[i3] = obj3;
                return true;
            }
            return false;
        }
        return false;
    }
}
