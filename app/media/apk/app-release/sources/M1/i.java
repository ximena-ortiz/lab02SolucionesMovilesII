package M1;

import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final f f1049a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1050b;

    /* renamed from: c  reason: collision with root package name */
    public final n f1051c;

    public i(f fVar, String str) {
        this(fVar, str, s.f1059b);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, A1.b] */
    public final void a(h hVar) {
        d dVar;
        if (hVar == null) {
            dVar = null;
        } else {
            ?? obj = new Object();
            obj.f7c = this;
            obj.f6b = new AtomicReference(null);
            obj.f5a = hVar;
            dVar = obj;
        }
        this.f1049a.f(this.f1050b, dVar);
    }

    public i(f fVar, String str, n nVar) {
        this.f1049a = fVar;
        this.f1050b = str;
        this.f1051c = nVar;
    }
}
