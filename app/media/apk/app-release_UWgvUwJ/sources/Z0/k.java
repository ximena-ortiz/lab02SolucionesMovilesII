package Z0;

import y.V;
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final h f2653a;

    /* renamed from: b  reason: collision with root package name */
    public int f2654b;

    /* renamed from: c  reason: collision with root package name */
    public n f2655c;
    public n d;

    /* renamed from: e  reason: collision with root package name */
    public l f2656e;

    /* renamed from: f  reason: collision with root package name */
    public int f2657f;

    public k(h hVar) {
        this.f2653a = hVar;
        this.d = n.f2661b;
    }

    public static k g(h hVar) {
        n nVar = n.f2661b;
        return new k(hVar, 1, nVar, nVar, new l(), 3);
    }

    public static k h(h hVar, n nVar) {
        k kVar = new k(hVar);
        kVar.b(nVar);
        return kVar;
    }

    public final void a(n nVar, l lVar) {
        this.f2655c = nVar;
        this.f2654b = 2;
        this.f2656e = lVar;
        this.f2657f = 3;
    }

    public final void b(n nVar) {
        this.f2655c = nVar;
        this.f2654b = 3;
        this.f2656e = new l();
        this.f2657f = 3;
    }

    public final boolean c() {
        return V.c(this.f2657f, 1);
    }

    public final boolean d() {
        return V.c(this.f2654b, 2);
    }

    public final boolean e() {
        return V.c(this.f2654b, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (!this.f2653a.equals(kVar.f2653a) || !this.f2655c.equals(kVar.f2655c) || !V.c(this.f2654b, kVar.f2654b) || !V.c(this.f2657f, kVar.f2657f)) {
            return false;
        }
        return this.f2656e.equals(kVar.f2656e);
    }

    public final k f() {
        return new k(this.f2653a, this.f2654b, this.f2655c, this.d, new l(this.f2656e.b()), this.f2657f);
    }

    public final int hashCode() {
        return this.f2653a.f2648a.hashCode();
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Document{key=");
        sb.append(this.f2653a);
        sb.append(", version=");
        sb.append(this.f2655c);
        sb.append(", readTime=");
        sb.append(this.d);
        sb.append(", type=");
        int i3 = this.f2654b;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        str = "null";
                    } else {
                        str = "UNKNOWN_DOCUMENT";
                    }
                } else {
                    str = "NO_DOCUMENT";
                }
            } else {
                str = "FOUND_DOCUMENT";
            }
        } else {
            str = "INVALID";
        }
        sb.append(str);
        sb.append(", documentState=");
        int i4 = this.f2657f;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    str2 = "null";
                } else {
                    str2 = "SYNCED";
                }
            } else {
                str2 = "HAS_COMMITTED_MUTATIONS";
            }
        } else {
            str2 = "HAS_LOCAL_MUTATIONS";
        }
        sb.append(str2);
        sb.append(", value=");
        sb.append(this.f2656e);
        sb.append('}');
        return sb.toString();
    }

    public k(h hVar, int i3, n nVar, n nVar2, l lVar, int i4) {
        this.f2653a = hVar;
        this.f2655c = nVar;
        this.d = nVar2;
        this.f2654b = i3;
        this.f2657f = i4;
        this.f2656e = lVar;
    }
}
