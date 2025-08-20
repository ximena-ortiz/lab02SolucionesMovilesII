package j;

import n0.AbstractC0644a;
/* loaded from: classes.dex */
public final class f extends AbstractC0644a {
    @Override // n0.AbstractC0644a
    public final void F(g gVar, g gVar2) {
        gVar.f5262b = gVar2;
    }

    @Override // n0.AbstractC0644a
    public final void G(g gVar, Thread thread) {
        gVar.f5261a = thread;
    }

    @Override // n0.AbstractC0644a
    public final boolean f(h hVar, d dVar) {
        d dVar2 = d.f5254b;
        synchronized (hVar) {
            try {
                if (hVar.f5267b == dVar) {
                    hVar.f5267b = dVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // n0.AbstractC0644a
    public final boolean g(h hVar, Object obj, Object obj2) {
        synchronized (hVar) {
            try {
                if (hVar.f5266a == obj) {
                    hVar.f5266a = obj2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // n0.AbstractC0644a
    public final boolean h(h hVar, g gVar, g gVar2) {
        synchronized (hVar) {
            try {
                if (hVar.f5268c == gVar) {
                    hVar.f5268c = gVar2;
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
