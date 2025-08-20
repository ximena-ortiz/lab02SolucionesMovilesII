package F0;

import java.util.Iterator;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class o extends g {

    /* renamed from: k  reason: collision with root package name */
    public static final Object[] f590k;

    /* renamed from: l  reason: collision with root package name */
    public static final o f591l;
    public final transient Object[] d;

    /* renamed from: e  reason: collision with root package name */
    public final transient int f592e;

    /* renamed from: f  reason: collision with root package name */
    public final transient Object[] f593f;

    /* renamed from: i  reason: collision with root package name */
    public final transient int f594i;

    /* renamed from: j  reason: collision with root package name */
    public final transient int f595j;

    static {
        Object[] objArr = new Object[0];
        f590k = objArr;
        f591l = new o(objArr, 0, objArr, 0, 0);
    }

    public o(Object[] objArr, int i3, Object[] objArr2, int i4, int i5) {
        this.d = objArr;
        this.f592e = i3;
        this.f593f = objArr2;
        this.f594i = i4;
        this.f595j = i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f593f;
            if (objArr.length != 0) {
                int V2 = AbstractC0708h.V(obj.hashCode());
                while (true) {
                    int i3 = V2 & this.f594i;
                    Object obj2 = objArr[i3];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    V2 = i3 + 1;
                }
            }
        }
        return false;
    }

    @Override // F0.a
    public final int g(int i3, Object[] objArr) {
        Object[] objArr2 = this.d;
        int i4 = this.f595j;
        System.arraycopy(objArr2, 0, objArr, i3, i4);
        return i3 + i4;
    }

    @Override // F0.a
    public final Object[] h() {
        return this.d;
    }

    @Override // F0.g, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f592e;
    }

    @Override // F0.a
    public final int i() {
        return this.f595j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // F0.a
    public final int j() {
        return 0;
    }

    @Override // F0.a
    public final boolean k() {
        return false;
    }

    @Override // F0.g
    public final e n() {
        return e.l(this.f595j, this.d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f595j;
    }
}
