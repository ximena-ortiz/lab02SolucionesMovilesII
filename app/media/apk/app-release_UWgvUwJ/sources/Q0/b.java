package Q0;

import L1.m;
import Y0.C0176c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f1308a;

    /* renamed from: b  reason: collision with root package name */
    public final Object[] f1309b;

    /* renamed from: c  reason: collision with root package name */
    public final Comparator f1310c;

    public b() {
        C0176c c0176c = Z0.h.f2646b;
        this.f1308a = new Object[0];
        this.f1309b = new Object[0];
        this.f1310c = c0176c;
    }

    @Override // Q0.c
    public final boolean f(Object obj) {
        if (o(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // Q0.c
    public final Object g(Z0.h hVar) {
        int o3 = o(hVar);
        if (o3 != -1) {
            return this.f1309b[o3];
        }
        return null;
    }

    @Override // Q0.c
    public final Comparator h() {
        return this.f1310c;
    }

    @Override // Q0.c
    public final Object i() {
        Object[] objArr = this.f1308a;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // Q0.c
    public final boolean isEmpty() {
        if (this.f1308a.length == 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new a(this, 0);
    }

    @Override // Q0.c
    public final Object j() {
        Object[] objArr = this.f1308a;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // Q0.c
    public final int k(Z0.k kVar) {
        return o(kVar);
    }

    @Override // Q0.c
    public final c l(Object obj, Object obj2) {
        int length;
        int length2;
        int o3 = o(obj);
        Comparator comparator = this.f1310c;
        Object[] objArr = this.f1309b;
        Object[] objArr2 = this.f1308a;
        if (o3 != -1) {
            if (objArr2[o3] == obj && objArr[o3] == obj2) {
                return this;
            }
            int length3 = objArr2.length;
            Object[] objArr3 = new Object[length3];
            System.arraycopy(objArr2, 0, objArr3, 0, length3);
            objArr3[o3] = obj;
            int length4 = objArr.length;
            Object[] objArr4 = new Object[length4];
            System.arraycopy(objArr, 0, objArr4, 0, length4);
            objArr4[o3] = obj2;
            return new b(comparator, objArr3, objArr4);
        } else if (objArr2.length > 25) {
            HashMap hashMap = new HashMap(objArr2.length + 1);
            for (int i3 = 0; i3 < objArr2.length; i3++) {
                hashMap.put(objArr2[i3], objArr[i3]);
            }
            hashMap.put(obj, obj2);
            return m.c(new ArrayList(hashMap.keySet()), hashMap, comparator);
        } else {
            int i4 = 0;
            while (i4 < objArr2.length && comparator.compare(objArr2[i4], obj) < 0) {
                i4++;
            }
            Object[] objArr5 = new Object[objArr2.length + 1];
            System.arraycopy(objArr2, 0, objArr5, 0, i4);
            objArr5[i4] = obj;
            int i5 = i4 + 1;
            System.arraycopy(objArr2, i4, objArr5, i5, (length - i4) - 1);
            Object[] objArr6 = new Object[objArr.length + 1];
            System.arraycopy(objArr, 0, objArr6, 0, i4);
            objArr6[i4] = obj2;
            System.arraycopy(objArr, i4, objArr6, i5, (length2 - i4) - 1);
            return new b(comparator, objArr5, objArr6);
        }
    }

    @Override // Q0.c
    public final Iterator m(Object obj) {
        int i3 = 0;
        while (true) {
            Object[] objArr = this.f1308a;
            if (i3 >= objArr.length || this.f1310c.compare(objArr[i3], obj) >= 0) {
                break;
            }
            i3++;
        }
        return new a(this, i3);
    }

    @Override // Q0.c
    public final c n(Object obj) {
        int o3 = o(obj);
        if (o3 == -1) {
            return this;
        }
        Object[] objArr = this.f1308a;
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, o3);
        int i3 = o3 + 1;
        System.arraycopy(objArr, i3, objArr2, o3, length - o3);
        Object[] objArr3 = this.f1309b;
        int length2 = objArr3.length - 1;
        Object[] objArr4 = new Object[length2];
        System.arraycopy(objArr3, 0, objArr4, 0, o3);
        System.arraycopy(objArr3, i3, objArr4, o3, length2 - o3);
        return new b(this.f1310c, objArr2, objArr4);
    }

    public final int o(Object obj) {
        int i3 = 0;
        for (Object obj2 : this.f1308a) {
            if (this.f1310c.compare(obj, obj2) == 0) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    @Override // Q0.c
    public final int size() {
        return this.f1308a.length;
    }

    public b(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.f1308a = objArr;
        this.f1309b = objArr2;
        this.f1310c = comparator;
    }
}
