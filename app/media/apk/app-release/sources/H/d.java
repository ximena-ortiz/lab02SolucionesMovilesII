package h;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public c f4814a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4815b = true;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ f f4816c;

    public d(f fVar) {
        this.f4816c = fVar;
    }

    @Override // h.e
    public final void a(c cVar) {
        boolean z3;
        c cVar2 = this.f4814a;
        if (cVar == cVar2) {
            c cVar3 = cVar2.d;
            this.f4814a = cVar3;
            if (cVar3 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f4815b = z3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4815b) {
            if (this.f4816c.f4817a == null) {
                return false;
            }
            return true;
        }
        c cVar = this.f4814a;
        if (cVar == null || cVar.f4813c == null) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        if (this.f4815b) {
            this.f4815b = false;
            this.f4814a = this.f4816c.f4817a;
        } else {
            c cVar2 = this.f4814a;
            if (cVar2 != null) {
                cVar = cVar2.f4813c;
            } else {
                cVar = null;
            }
            this.f4814a = cVar;
        }
        return this.f4814a;
    }
}
