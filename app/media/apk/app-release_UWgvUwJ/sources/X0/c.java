package X0;

import p0.AbstractC0708h;
import y.V;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final e f2240a;

    /* renamed from: b  reason: collision with root package name */
    public final b f2241b;

    /* renamed from: c  reason: collision with root package name */
    public final b f2242c;

    /* JADX WARN: Type inference failed for: r0v0, types: [X0.e, java.lang.Object] */
    public c() {
        ?? obj = new Object();
        obj.f2246b = 0;
        obj.f2245a = new byte[1024];
        this.f2240a = obj;
        this.f2241b = new b(this, 0);
        this.f2242c = new b(this, 1);
    }

    public final AbstractC0708h a(int i3) {
        if (V.c(i3, 2)) {
            return this.f2242c;
        }
        return this.f2241b;
    }
}
