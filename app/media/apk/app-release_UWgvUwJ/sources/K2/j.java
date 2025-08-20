package K2;

import G2.u;
import java.util.concurrent.atomic.AtomicReferenceArray;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class j extends u {

    /* renamed from: e  reason: collision with root package name */
    public final AtomicReferenceArray f823e;

    public j(long j3, j jVar, int i3) {
        super(j3, jVar, i3);
        this.f823e = new AtomicReferenceArray(i.f822f);
    }

    @Override // G2.u
    public final int f() {
        return i.f822f;
    }

    @Override // G2.u
    public final void g(int i3, InterfaceC0630i interfaceC0630i) {
        this.f823e.set(i3, i.f821e);
        h();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f672c + ", hashCode=" + hashCode() + ']';
    }
}
