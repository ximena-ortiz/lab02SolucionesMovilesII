package a1;

import java.util.Collections;
import java.util.List;
import n1.H0;
/* renamed from: a1.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0225c implements InterfaceC0238p {

    /* renamed from: a  reason: collision with root package name */
    public final List f2689a;

    public AbstractC0225c(List list) {
        this.f2689a = Collections.unmodifiableList(list);
    }

    @Override // a1.InterfaceC0238p
    public final H0 a(H0 h02, J0.q qVar) {
        return d(h02);
    }

    @Override // a1.InterfaceC0238p
    public final H0 b(H0 h02, H0 h03) {
        return d(h02);
    }

    @Override // a1.InterfaceC0238p
    public final H0 c(H0 h02) {
        return null;
    }

    public abstract H0 d(H0 h02);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.f2689a.equals(((AbstractC0225c) obj).f2689a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2689a.hashCode() + (getClass().hashCode() * 31);
    }
}
