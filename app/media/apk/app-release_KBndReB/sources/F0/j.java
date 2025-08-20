package F0;

import java.util.AbstractMap;
import java.util.Objects;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class j extends e {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f578c;

    public j(k kVar) {
        this.f578c = kVar;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        k kVar = this.f578c;
        AbstractC0832d.g(i3, kVar.f580f);
        int i4 = i3 * 2;
        Object[] objArr = kVar.f579e;
        Object obj = objArr[i4];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i4 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // F0.a
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f578c.f580f;
    }
}
