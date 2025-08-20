package h;

import java.util.Iterator;
/* loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public c f4808a;

    /* renamed from: b  reason: collision with root package name */
    public c f4809b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4810c;

    public b(c cVar, c cVar2, int i3) {
        this.f4810c = i3;
        this.f4808a = cVar2;
        this.f4809b = cVar;
    }

    @Override // h.e
    public final void a(c cVar) {
        c cVar2;
        c cVar3 = null;
        if (this.f4808a == cVar && cVar == this.f4809b) {
            this.f4809b = null;
            this.f4808a = null;
        }
        c cVar4 = this.f4808a;
        if (cVar4 == cVar) {
            switch (this.f4810c) {
                case 0:
                    cVar2 = cVar4.d;
                    break;
                default:
                    cVar2 = cVar4.f4813c;
                    break;
            }
            this.f4808a = cVar2;
        }
        c cVar5 = this.f4809b;
        if (cVar5 == cVar) {
            c cVar6 = this.f4808a;
            if (cVar5 != cVar6 && cVar6 != null) {
                cVar3 = b(cVar5);
            }
            this.f4809b = cVar3;
        }
    }

    public final c b(c cVar) {
        switch (this.f4810c) {
            case 0:
                return cVar.f4813c;
            default:
                return cVar.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4809b != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        c cVar2 = this.f4809b;
        c cVar3 = this.f4808a;
        if (cVar2 != cVar3 && cVar3 != null) {
            cVar = b(cVar2);
        } else {
            cVar = null;
        }
        this.f4809b = cVar;
        return cVar2;
    }
}
