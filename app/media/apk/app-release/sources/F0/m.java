package F0;

import java.util.Objects;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class m extends e {

    /* renamed from: c  reason: collision with root package name */
    public final transient Object[] f582c;
    public final transient int d;

    /* renamed from: e  reason: collision with root package name */
    public final transient int f583e;

    public m(Object[] objArr, int i3, int i4) {
        this.f582c = objArr;
        this.d = i3;
        this.f583e = i4;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        AbstractC0832d.g(i3, this.f583e);
        Object obj = this.f582c[(i3 * 2) + this.d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // F0.a
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f583e;
    }
}
