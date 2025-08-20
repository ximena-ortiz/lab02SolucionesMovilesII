package i;

import java.lang.reflect.Array;
import java.util.Map;
import java.util.Set;
/* renamed from: i.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0575a {

    /* renamed from: a  reason: collision with root package name */
    public h f4900a;

    /* renamed from: b  reason: collision with root package name */
    public h f4901b;

    /* renamed from: c  reason: collision with root package name */
    public j f4902c;
    public final /* synthetic */ int d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f4903e;

    public /* synthetic */ C0575a(Object obj, int i3) {
        this.d = i3;
        this.f4903e = obj;
    }

    public static boolean h(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final void a() {
        switch (this.d) {
            case 0:
                ((C0576b) this.f4903e).clear();
                return;
            default:
                ((C0577c) this.f4903e).clear();
                return;
        }
    }

    public final Object b(int i3, int i4) {
        switch (this.d) {
            case 0:
                return ((C0576b) this.f4903e).f4933b[(i3 << 1) + i4];
            default:
                return ((C0577c) this.f4903e).f4912b[i3];
        }
    }

    public final Map c() {
        switch (this.d) {
            case 0:
                return (C0576b) this.f4903e;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    public final int d() {
        switch (this.d) {
            case 0:
                return ((C0576b) this.f4903e).f4934c;
            default:
                return ((C0577c) this.f4903e).f4913c;
        }
    }

    public final int e(Object obj) {
        switch (this.d) {
            case 0:
                return ((C0576b) this.f4903e).d(obj);
            default:
                return ((C0577c) this.f4903e).indexOf(obj);
        }
    }

    public final int f(Object obj) {
        switch (this.d) {
            case 0:
                return ((C0576b) this.f4903e).f(obj);
            default:
                return ((C0577c) this.f4903e).indexOf(obj);
        }
    }

    public final void g(int i3) {
        switch (this.d) {
            case 0:
                ((C0576b) this.f4903e).g(i3);
                return;
            default:
                ((C0577c) this.f4903e).j(i3);
                return;
        }
    }

    public final Object[] i(int i3, Object[] objArr) {
        int d = d();
        if (objArr.length < d) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), d);
        }
        for (int i4 = 0; i4 < d; i4++) {
            objArr[i4] = b(i4, i3);
        }
        if (objArr.length > d) {
            objArr[d] = null;
        }
        return objArr;
    }
}
