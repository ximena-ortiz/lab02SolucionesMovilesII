package F0;

import java.util.Objects;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class i extends e {

    /* renamed from: e  reason: collision with root package name */
    public static final i f576e = new i(new Object[0], 0);

    /* renamed from: c  reason: collision with root package name */
    public final transient Object[] f577c;
    public final transient int d;

    public i(Object[] objArr, int i3) {
        this.f577c = objArr;
        this.d = i3;
    }

    @Override // F0.e, F0.a
    public final int g(int i3, Object[] objArr) {
        Object[] objArr2 = this.f577c;
        int i4 = this.d;
        System.arraycopy(objArr2, 0, objArr, i3, i4);
        return i3 + i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC0832d.g(i3, this.d);
        Object obj = this.f577c[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // F0.a
    public final Object[] h() {
        return this.f577c;
    }

    @Override // F0.a
    public final int i() {
        return this.d;
    }

    @Override // F0.a
    public final int j() {
        return 0;
    }

    @Override // F0.a
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }
}
