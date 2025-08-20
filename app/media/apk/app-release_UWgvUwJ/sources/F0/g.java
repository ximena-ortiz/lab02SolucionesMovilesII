package F0;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public abstract class g extends a implements Set {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f572c = 0;

    /* renamed from: b  reason: collision with root package name */
    public transient e f573b;

    public static int l(int i3) {
        int max = Math.max(i3, 2);
        boolean z3 = true;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        if (max >= 1073741824) {
            z3 = false;
        }
        AbstractC0832d.d("collection too large", z3);
        return 1073741824;
    }

    public static g m(int i3, Object... objArr) {
        if (i3 != 0) {
            if (i3 != 1) {
                int l3 = l(i3);
                Object[] objArr2 = new Object[l3];
                int i4 = l3 - 1;
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    Object obj = objArr[i7];
                    if (obj != null) {
                        int hashCode = obj.hashCode();
                        int V2 = AbstractC0708h.V(hashCode);
                        while (true) {
                            int i8 = V2 & i4;
                            Object obj2 = objArr2[i8];
                            if (obj2 == null) {
                                objArr[i6] = obj;
                                objArr2[i8] = obj;
                                i5 += hashCode;
                                i6++;
                                break;
                            } else if (obj2.equals(obj)) {
                                break;
                            } else {
                                V2++;
                            }
                        }
                    } else {
                        throw new NullPointerException(V.d(i7, "at index "));
                    }
                }
                Arrays.fill(objArr, i6, i3, (Object) null);
                if (i6 == 1) {
                    Object obj3 = objArr[0];
                    Objects.requireNonNull(obj3);
                    return new p(obj3);
                } else if (l(i6) < l3 / 2) {
                    return m(i6, objArr);
                } else {
                    int length = objArr.length;
                    if (i6 < (length >> 1) + (length >> 2)) {
                        objArr = Arrays.copyOf(objArr, i6);
                    }
                    return new o(objArr, i5, objArr2, i4, i6);
                }
            }
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new p(obj4);
        }
        return o.f591l;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof g) && (this instanceof o)) {
            g gVar = (g) obj;
            gVar.getClass();
            if ((gVar instanceof o) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // F0.a
    public e f() {
        e eVar = this.f573b;
        if (eVar == null) {
            e n3 = n();
            this.f573b = n3;
            return n3;
        }
        return eVar;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int i3;
        int i4 = 0;
        for (Object obj : this) {
            if (obj != null) {
                i3 = obj.hashCode();
            } else {
                i3 = 0;
            }
            i4 = ~(~(i4 + i3));
        }
        return i4;
    }

    public e n() {
        Object[] array = toArray(a.f559a);
        c cVar = e.f568b;
        return e.l(array.length, array);
    }
}
