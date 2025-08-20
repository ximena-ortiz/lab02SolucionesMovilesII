package h;

import java.util.HashMap;
/* renamed from: h.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0572a extends f {

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f4807e = new HashMap();

    @Override // h.f
    public final c f(Object obj) {
        return (c) this.f4807e.get(obj);
    }

    @Override // h.f
    public final Object g(Object obj) {
        Object g3 = super.g(obj);
        this.f4807e.remove(obj);
        return g3;
    }
}
