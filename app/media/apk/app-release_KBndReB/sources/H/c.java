package h;

import java.util.Map;
/* loaded from: classes.dex */
public final class c implements Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4811a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4812b;

    /* renamed from: c  reason: collision with root package name */
    public c f4813c;
    public c d;

    public c(Object obj, Object obj2) {
        this.f4811a = obj;
        this.f4812b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f4811a.equals(cVar.f4811a) && this.f4812b.equals(cVar.f4812b)) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4811a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4812b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f4811a.hashCode() ^ this.f4812b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f4811a + "=" + this.f4812b;
    }
}
